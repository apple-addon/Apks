.class public final Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bd\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0004\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002*\u0001d\u0008\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001hB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00102\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\'\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\'\u0010(\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008)\u0010*J!\u0010-\u001a\u00020\u00052\u0008\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010,\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00101\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u00081\u00102J\u000f\u00104\u001a\u000203H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u00086\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u00087\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u00088\u0010\u0004JY\u0010@\u001a\u00020\u00052\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020!\u0018\u0001092\u0008\u0010?\u001a\u0004\u0018\u00010>H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008E\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008F\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008G\u0010\u0004R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008O\u0010J\u001a\u0004\u0008P\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R&\u0010`\u001a\u0012\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010^R&\u0010a\u001a\u0012\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010^R&\u0010b\u001a\u0012\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010^R&\u0010c\u001a\u0012\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010_\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010^R\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010f\u00a8\u0006k\u00b2\u0006\u000c\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010j\u001a\u00020i8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;",
        "<init>",
        "()V",
        "",
        "onPause",
        "onDestroyView",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Landroid/view/MenuItem;",
        "item",
        "",
        "onOptionsItemSelected",
        "(Landroid/view/MenuItem;)Z",
        "",
        "librarySectionPosition",
        "",
        "title",
        "navigateToUserLibrarySections",
        "(ILjava/lang/String;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;",
        "sectionId",
        "uiIndex",
        "addTrackToEditSession",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V",
        "removeTrackFromEditSession",
        "isItemInSession",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;",
        "mediaEntityId",
        "uiPosition",
        "uncheckCheckboxItemAtPosition",
        "(Ljava/lang/String;I)V",
        "onBackPressed",
        "()Z",
        "playPausePreview",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V",
        "Landroidx/lifecycle/e0$c;",
        "getViewModelFactory",
        "()Landroidx/lifecycle/e0$c;",
        "initializeVm",
        "resetPreviewState",
        "updateArgs",
        "",
        "suggested",
        "liked",
        "recentlyPlayed",
        "replayedTracks",
        "LJ9/a;",
        "editSession",
        "showRecommendations",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V",
        "save",
        "saveAllActiveSubsessions",
        "(Z)V",
        "savePlaylist",
        "showUpdatedPlaylist",
        "navigateToSearch",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
        "mViewModel$delegate",
        "Lai/k;",
        "getMViewModel",
        "()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
        "mViewModel",
        "Lcom/apple/android/music/collection/DialogFlowViewModel;",
        "playlistFlowViewModel$delegate",
        "getPlaylistFlowViewModel",
        "()Lcom/apple/android/music/collection/DialogFlowViewModel;",
        "playlistFlowViewModel",
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;",
        "mEpoxyCtrl",
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;",
        "Lq8/D5;",
        "mBinding",
        "Lq8/D5;",
        "Lb8/c;",
        "previewPlayer",
        "Lb8/c;",
        "Landroidx/lifecycle/K;",
        "mPlaylistEditSessionObserver",
        "Landroidx/lifecycle/K;",
        "",
        "mSuggestedTracksObserver",
        "mLikedTracksObserver",
        "mRecentlyPlayedTracksObserver",
        "mMostReplayedTracksObserver",
        "com/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e",
        "previewPlayerProgressListener",
        "Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;",
        "Companion",
        "a",
        "Lcom/apple/android/music/common/ActivityViewModel;",
        "activityVm",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$a;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mBinding:Lq8/D5;

.field private mEpoxyCtrl:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

.field private mLikedTracksObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private mMostReplayedTracksObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private mPlaylistEditSessionObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mRecentlyPlayedTracksObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private mSuggestedTracksObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mViewModel$delegate:Lai/k;

.field private final playlistFlowViewModel$delegate:Lai/k;

.field private previewPlayer:Lb8/c;

.field private final previewPlayerProgressListener:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->Companion:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$a;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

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
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->TAG:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN5/T;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, p0, v1}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$k;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$k;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$l;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$l;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$k;)V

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
    const-class v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$m;

    .line 35
    .line 36
    invoke-direct {v4, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$m;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$n;

    .line 40
    .line 41
    invoke-direct {v5, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$n;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mViewModel$delegate:Lai/k;

    .line 49
    .line 50
    const-class v0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$h;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$h;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$i;

    .line 62
    .line 63
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$i;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$j;

    .line 67
    .line 68
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$j;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->playlistFlowViewModel$delegate:Lai/k;

    .line 76
    .line 77
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayerProgressListener:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;

    .line 83
    .line 84
    return-void
.end method

.method public static final synthetic access$getMViewModel(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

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
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$showUpdatedPlaylist(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showUpdatedPlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getPlaylistFlowViewModel()Lcom/apple/android/music/collection/DialogFlowViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->playlistFlowViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getViewModelFactory()Landroidx/lifecycle/e0$c;
    .locals 2

    .line 1
    new-instance v0, Lic/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lic/a;-><init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method private final initializeVm()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v4, "intent_key_edit_playlist_item_id"

    .line 11
    .line 12
    invoke-virtual {v0, v4, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v5, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v5, v3

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const-string v4, "intent_key_new_playlist_parent_pid"

    .line 30
    .line 31
    invoke-virtual {v0, v4, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    :cond_1
    move-wide v9, v1

    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    const-string v1, "intent_key_edit_playlist_item"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object v0, v3

    .line 50
    :goto_1
    instance-of v1, v0, Lcom/apple/android/music/model/Playlist;

    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move-object v0, v3

    .line 58
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, LM9/p;->k(Landroid/content/Context;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    invoke-static {v0}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :cond_4
    move-object v8, v3

    .line 81
    invoke-virtual/range {v4 .. v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private static final mViewModel_delegate$lambda$0(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Landroidx/lifecycle/e0$c;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getViewModelFactory()Landroidx/lifecycle/e0$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final navigateToSearch()V
    .locals 6

    .line 1
    new-instance v2, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    const-string v1, "intent_key_fragments_to_pop"

    .line 14
    .line 15
    invoke-virtual {v2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const v1, 0x7f0a0930

    .line 25
    .line 26
    .line 27
    const/16 v5, 0xc

    .line 28
    .line 29
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private static final navigateToUserLibrarySections$lambda$17(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/common/ActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/ActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final onCreate$lambda$4(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_3

    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->TAG:Ljava/lang/String;

    .line 5
    .line 6
    const-string v0, "Playlist edit session is created."

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->updateArgs()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    sget-object v0, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 25
    .line 26
    invoke-interface {p1, v0}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getPlaylistFlowViewModel()Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const v1, 0x7f1407f5

    .line 46
    .line 47
    .line 48
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, v1, p1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0, p1}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getPlaylistFlowViewModel()Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const v0, 0x7f1407f6

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->setEditSessionBannerText()V

    .line 75
    .line 76
    .line 77
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    move-object v1, p1

    .line 90
    check-cast v1, Ljava/util/List;

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    move-object v2, p1

    .line 105
    check-cast v2, Ljava/util/List;

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    move-object v3, p1

    .line 120
    check-cast v3, Ljava/util/List;

    .line 121
    .line 122
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    move-object v4, p1

    .line 135
    check-cast v4, Ljava/util/List;

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    move-object v0, p0

    .line 146
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    return-void
.end method

.method private static final onCreate$lambda$5(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, Ljava/util/List;

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-object v4, v0

    .line 41
    check-cast v4, Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v5, v0

    .line 56
    check-cast v5, Ljava/util/List;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    move-object v1, p0

    .line 67
    move-object v3, p1

    .line 68
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method

.method private static final onCreate$lambda$6(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v3, v0

    .line 26
    check-cast v3, Ljava/util/List;

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-object v4, v0

    .line 41
    check-cast v4, Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v5, v0

    .line 56
    check-cast v5, Ljava/util/List;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    move-object v1, p0

    .line 67
    move-object v2, p1

    .line 68
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method

.method private static final onCreate$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, Ljava/util/List;

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-object v3, v0

    .line 41
    check-cast v3, Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v5, v0

    .line 56
    check-cast v5, Ljava/util/List;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    move-object v1, p0

    .line 67
    move-object v4, p1

    .line 68
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method

.method private static final onCreate$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, Ljava/util/List;

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-object v3, v0

    .line 41
    check-cast v3, Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v4, v0

    .line 56
    check-cast v4, Ljava/util/List;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    move-object v1, p0

    .line 67
    move-object v5, p1

    .line 68
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method

.method private static final onViewCreated$lambda$10(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->navigateToSearch()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onCreate$lambda$4(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final resetPreviewState()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 50
    .line 51
    .line 52
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->refreshTrackModels()V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public static synthetic s1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Landroidx/lifecycle/e0$c;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mViewModel_delegate$lambda$0(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)Landroidx/lifecycle/e0$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final saveAllActiveSubsessions(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x3d

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/16 p1, 0x3e

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method private final savePlaylist()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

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
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v1, LXj/b;->b:LXj/b;

    .line 23
    .line 24
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$g;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$g;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-static {v0, v1, v3, v2, v4}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, LUj/q;->a:LOj/e;

    .line 40
    .line 41
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$f;

    .line 42
    .line 43
    invoke-direct {v5, v0, p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$f;-><init>(LNj/O;Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v1, v2, v3, v5, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private final showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V
    .locals 0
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

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mEpoxyCtrl:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private final showUpdatedPlaylist()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfChanges()Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x39

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/c;->postEvent(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v1, 0x7f0a0057

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v1, v2}, LO4/w;->g(IZ)V

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x52

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAddMusicMode(Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static synthetic t1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onCreate$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onCreate$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final updateArgs()V
    .locals 4

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$o;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$o;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$p;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$p;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$q;

    .line 20
    .line 21
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$q;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/16 v2, 0x38

    .line 37
    .line 38
    invoke-virtual {p0, v2, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->updateArgs$lambda$16(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/common/ActivityViewModel;->initializeSubsessionTrackCount()V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAddMusicMode(Z)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private static final updateArgs$lambda$16(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/common/ActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/ActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic v1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onCreate$lambda$5(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onCreate$lambda$6(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onViewCreated$lambda$10(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addTrackToEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V
    .locals 6

    .line 1
    const-string p3, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "sectionId"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    invoke-interface {p3, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-nez p3, :cond_2

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    const/4 v1, 0x0

    .line 39
    const/16 v2, 0xe

    .line 40
    .line 41
    invoke-static {p3, p1, v0, v1, v2}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    if-eqz p3, :cond_1

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {v0, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    if-eqz p3, :cond_2

    .line 70
    .line 71
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p3, p1, p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSelectedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    move-object v1, p1

    .line 91
    check-cast v1, Ljava/util/List;

    .line 92
    .line 93
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    move-object v2, p1

    .line 106
    check-cast v2, Ljava/util/List;

    .line 107
    .line 108
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    move-object v3, p1

    .line 121
    check-cast v3, Ljava/util/List;

    .line 122
    .line 123
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    move-object v4, p1

    .line 136
    check-cast v4, Ljava/util/List;

    .line 137
    .line 138
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    move-object v0, p0

    .line 147
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Iterable;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method public navigateToUserLibrarySections(ILjava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->saveSuggestedItemsImpressions()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->resetPreviewState()V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$b;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$c;

    .line 30
    .line 31
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$d;

    .line 35
    .line 36
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$d;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->navigateToUserLibrarySections$lambda$17(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/common/ActivityViewModel;->initializeSubsessionTrackCount()V

    .line 48
    .line 49
    .line 50
    new-instance v3, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne p1, v0, :cond_0

    .line 62
    .line 63
    invoke-static {p0, v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    const-string p1, "titleOfPage"

    .line 67
    .line 68
    invoke-virtual {v3, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const p1, 0x7f0a06d8

    .line 72
    .line 73
    .line 74
    :goto_0
    move v2, p1

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    invoke-static {p0, v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    const-string v0, "intent_key_library_detail_pagetype_position"

    .line 80
    .line 81
    invoke-virtual {v3, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    const-string p1, "intent_key_library_detail_title"

    .line 85
    .line 86
    invoke-virtual {v3, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 90
    .line 91
    add-int/lit8 p1, p1, 0x1

    .line 92
    .line 93
    const-string p2, "intent_key_fragments_to_pop"

    .line 94
    .line 95
    invoke-virtual {v3, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 96
    .line 97
    .line 98
    const p1, 0x7f0a06c8

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_1

    .line 111
    .line 112
    invoke-interface {p1}, LJ9/a;->numOfItems()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    const-string p2, "intent_key_playlist_track_count"

    .line 117
    .line 118
    invoke-virtual {v3, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 119
    .line 120
    .line 121
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const-string p2, "intent_key_is_editing_collaboration_playlist"

    .line 126
    .line 127
    if-eqz p1, :cond_2

    .line 128
    .line 129
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    goto :goto_2

    .line 134
    :cond_2
    const/4 p1, 0x0

    .line 135
    :goto_2
    invoke-virtual {v3, p2, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->setEditSessionBannerText()V

    .line 139
    .line 140
    .line 141
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const/4 v4, 0x0

    .line 146
    const/4 v5, 0x0

    .line 147
    const/16 v6, 0xc

    .line 148
    .line 149
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public onBackPressed()Z
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "onBackPressed()"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    invoke-direct {p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->saveAllActiveSubsessions(Z)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->saveSuggestedItemsImpressions()V

    .line 29
    .line 30
    .line 31
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const-string v4, "intent_key_is_dialog_flow_origin"

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-ne v3, v2, :cond_1

    .line 50
    .line 51
    const-string v3, "onBackPressed(): fragment is the origin of the playlist edit flow. OK to end playlist session now"

    .line 52
    .line 53
    invoke-static {v0, v3}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/16 v3, 0x39

    .line 65
    .line 66
    invoke-virtual {p0, v3, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const-string v3, "onBackPressed(): fragment is NOT the origin of the playlist edit flow. Keep playlist session open, and do NOT end it."

    .line 71
    .line 72
    invoke-static {v0, v3}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setAddMusicMode(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-ne v0, v2, :cond_2

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 92
    .line 93
    .line 94
    :cond_3
    :goto_1
    return v2
.end method

.method public bridge synthetic onCollectionsDownloadedRefresh()V
    .locals 0

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/b;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mPlaylistEditSessionObserver:Landroidx/lifecycle/K;

    .line 11
    .line 12
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/c;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/c;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mLikedTracksObserver:Landroidx/lifecycle/K;

    .line 18
    .line 19
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 20
    .line 21
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mSuggestedTracksObserver:Landroidx/lifecycle/K;

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 27
    .line 28
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mRecentlyPlayedTracksObserver:Landroidx/lifecycle/K;

    .line 32
    .line 33
    new-instance p1, LX8/u;

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    invoke-direct {p1, p0, v0}, LX8/u;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mMostReplayedTracksObserver:Landroidx/lifecycle/K;

    .line 40
    .line 41
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->initializeVm()V

    .line 10
    .line 11
    .line 12
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 13
    .line 14
    const v0, 0x7f0d0264

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lq8/D5;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mBinding:Lq8/D5;

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string p3, "requireActivity(...)"

    .line 33
    .line 34
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "getViewLifecycleOwner(...)"

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p1, p2, p3, v0, p0}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mBinding:Lq8/D5;

    .line 54
    .line 55
    const/4 p3, 0x0

    .line 56
    const-string v0, "mBinding"

    .line 57
    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    iget-object p2, p2, Lq8/D5;->X:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 61
    .line 62
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mEpoxyCtrl:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mBinding:Lq8/D5;

    .line 68
    .line 69
    if-eqz p0, :cond_0

    .line 70
    .line 71
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 72
    .line 73
    const-string p1, "getRoot(...)"

    .line 74
    .line 75
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p3

    .line 83
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p3
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lb8/c;->c()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lb8/c;->b()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public bridge synthetic onDownloadEventData(Lt8/b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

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
    move-result v0

    .line 10
    const v1, 0x102002c

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-eq v0, v1, :cond_6

    .line 16
    .line 17
    const v1, 0x7f0a0772

    .line 18
    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_5

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x0

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-interface {p1}, LJ9/a;->y()LJ9/a$c;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object p1, v0

    .line 54
    :goto_0
    sget-object v1, LJ9/a$c;->SAVING:LJ9/a$c;

    .line 55
    .line 56
    if-eq p1, v1, :cond_5

    .line 57
    .line 58
    invoke-direct {p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->saveAllActiveSubsessions(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    const-string v1, "intent_key_is_dialog_flow_origin"

    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-ne p1, v3, :cond_2

    .line 74
    .line 75
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->savePlaylist()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    const-string v0, "pl_edit_launchMode"

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :cond_3
    sget-object p1, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 92
    .line 93
    if-ne v0, p1, :cond_4

    .line 94
    .line 95
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const v0, 0x7f0a0080

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0, v2}, LO4/w;->g(IZ)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const v0, 0x7f0a0086

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0, v2}, LO4/w;->g(IZ)V

    .line 114
    .line 115
    .line 116
    :cond_5
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->saveSuggestedItemsImpressions()V

    .line 121
    .line 122
    .line 123
    return v3

    .line 124
    :cond_6
    invoke-direct {p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->saveAllActiveSubsessions(Z)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->onBackPressed()Z

    .line 128
    .line 129
    .line 130
    return v3
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Playlist Flow"

    .line 5
    .line 6
    const-string v1, "onpause called from Picker sheet fragment"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->resetPreviewState()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string v0, "intent_key_fragments_to_pop"

    .line 17
    .line 18
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    :cond_0
    iput p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 23
    .line 24
    new-instance p1, Lb8/c;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v0, "requireActivity(...)"

    .line 31
    .line 32
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayerProgressListener:Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment$e;

    .line 36
    .line 37
    invoke-direct {p1, p2, v0}, Lb8/c;-><init>(Landroidx/fragment/app/t;Lb8/c$a;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mBinding:Lq8/D5;

    .line 43
    .line 44
    if-eqz p1, :cond_6

    .line 45
    .line 46
    iget-object p1, p1, Lq8/D5;->Y:Lq8/R1;

    .line 47
    .line 48
    iget-object p1, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/a;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/a;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->updateLibrarySectionsEmptyStatus()V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mPlaylistEditSessionObserver:Landroidx/lifecycle/K;

    .line 67
    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->createEditSessionForPlaylist()Landroidx/lifecycle/H;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mLikedTracksObserver:Landroidx/lifecycle/K;

    .line 86
    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mRecentlyPlayedTracksObserver:Landroidx/lifecycle/K;

    .line 105
    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mSuggestedTracksObserver:Landroidx/lifecycle/K;

    .line 124
    .line 125
    if-eqz p1, :cond_4

    .line 126
    .line 127
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->mMostReplayedTracksObserver:Landroidx/lifecycle/K;

    .line 143
    .line 144
    if-eqz p1, :cond_5

    .line 145
    .line 146
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {p2, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 159
    .line 160
    .line 161
    :cond_5
    return-void

    .line 162
    :cond_6
    const-string p0, "mBinding"

    .line 163
    .line 164
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const/4 p0, 0x0

    .line 168
    throw p0
.end method

.method public playPausePreview(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V
    .locals 5

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sectionId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-nez v0, :cond_4

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->shouldAllowPreviewPlayForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const v2, 0x3dcccccd    # 0.1f

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {v0, p1, v1, p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSuggestionPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_11

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviews()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_11

    .line 92
    .line 93
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Preview;

    .line 98
    .line 99
    if-eqz p1, :cond_11

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Preview;->getUrl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_11

    .line 106
    .line 107
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 108
    .line 109
    if-eqz p2, :cond_11

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Lb8/c;->a(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_2

    .line 115
    .line 116
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const/4 v2, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    if-eqz v0, :cond_8

    .line 127
    .line 128
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_5

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    goto :goto_0

    .line 143
    :cond_5
    move-object v0, v3

    .line 144
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_8

    .line 153
    .line 154
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-eqz p1, :cond_6

    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    if-eqz p1, :cond_6

    .line 169
    .line 170
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p1, :cond_7

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-eqz p1, :cond_7

    .line 190
    .line 191
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 196
    .line 197
    .line 198
    :cond_7
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 206
    .line 207
    if-eqz p1, :cond_11

    .line 208
    .line 209
    iget-object p2, p1, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 210
    .line 211
    invoke-virtual {p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1}, Lb8/c;->c()V

    .line 215
    .line 216
    .line 217
    goto/16 :goto_2

    .line 218
    .line 219
    :cond_8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->shouldAllowPreviewPlayForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-nez v0, :cond_9

    .line 224
    .line 225
    :goto_1
    return-void

    .line 226
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 227
    .line 228
    if-eqz v0, :cond_a

    .line 229
    .line 230
    iget-object v0, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 231
    .line 232
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 233
    .line 234
    .line 235
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    if-eqz v0, :cond_b

    .line 244
    .line 245
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    if-eqz v0, :cond_b

    .line 250
    .line 251
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 252
    .line 253
    invoke-virtual {v0, v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 254
    .line 255
    .line 256
    :cond_b
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    if-eqz v0, :cond_c

    .line 265
    .line 266
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-eqz v0, :cond_c

    .line 271
    .line 272
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    invoke-virtual {v0, v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 277
    .line 278
    .line 279
    :cond_c
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 284
    .line 285
    .line 286
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    if-eqz v0, :cond_d

    .line 295
    .line 296
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p2

    .line 300
    invoke-virtual {v0, p1, v1, p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSuggestionPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/lang/String;)V

    .line 301
    .line 302
    .line 303
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    if-eqz p2, :cond_e

    .line 308
    .line 309
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 310
    .line 311
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 312
    .line 313
    .line 314
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    if-eqz p2, :cond_f

    .line 319
    .line 320
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 325
    .line 326
    .line 327
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 328
    .line 329
    .line 330
    move-result-object p2

    .line 331
    if-eqz p2, :cond_10

    .line 332
    .line 333
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviews()Ljava/util/List;

    .line 334
    .line 335
    .line 336
    move-result-object p2

    .line 337
    if-eqz p2, :cond_10

    .line 338
    .line 339
    invoke-static {p2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Preview;

    .line 344
    .line 345
    if-eqz p2, :cond_10

    .line 346
    .line 347
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Preview;->getUrl()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object p2

    .line 351
    if-eqz p2, :cond_10

    .line 352
    .line 353
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->previewPlayer:Lb8/c;

    .line 354
    .line 355
    if-eqz v0, :cond_10

    .line 356
    .line 357
    invoke-virtual {v0, p2}, Lb8/c;->a(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :cond_10
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-virtual {p2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 365
    .line 366
    .line 367
    :cond_11
    :goto_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->refreshTrackModels()V

    .line 372
    .line 373
    .line 374
    return-void
.end method

.method public removeTrackFromEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V
    .locals 6

    .line 1
    const-string p3, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "sectionId"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    invoke-interface {p3, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    const/4 v0, 0x1

    .line 26
    if-ne p3, v0, :cond_2

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    if-eqz p3, :cond_0

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {p3, p1, v0}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    if-eqz p3, :cond_1

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {v0, p3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    if-eqz p3, :cond_2

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p3, p1, p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSelectedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    move-object v1, p1

    .line 89
    check-cast v1, Ljava/util/List;

    .line 90
    .line 91
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    move-object v2, p1

    .line 104
    check-cast v2, Ljava/util/List;

    .line 105
    .line 106
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    move-object v3, p1

    .line 119
    check-cast v3, Ljava/util/List;

    .line 120
    .line 121
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    move-object v4, p1

    .line 134
    check-cast v4, Ljava/util/List;

    .line 135
    .line 136
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    move-object v0, p0

    .line 145
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "uncheckCheckboxItemAtPosition isAddMusicMode: "

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " mediaEntityId: "

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, " uiPosition: "

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {v0, p2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Ljava/util/Collection;

    .line 49
    .line 50
    invoke-static {p2}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-interface {p2, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    move-object v1, p1

    .line 70
    check-cast v1, Ljava/util/List;

    .line 71
    .line 72
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getLikedTracksResult()Landroidx/lifecycle/H;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    move-object v2, p1

    .line 85
    check-cast v2, Ljava/util/List;

    .line 86
    .line 87
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getRecentlyPlayedTracksResult()Landroidx/lifecycle/H;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    move-object v3, p1

    .line 100
    check-cast v3, Ljava/util/List;

    .line 101
    .line 102
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getReplayTracksResult()Landroidx/lifecycle/H;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    move-object v4, p1

    .line 115
    check-cast v4, Ljava/util/List;

    .line 116
    .line 117
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->getMViewModel()Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getEditPlaylistSession()LJ9/a;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    move-object v0, p0

    .line 126
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->showRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method
