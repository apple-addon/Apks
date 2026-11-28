.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010#\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0011\n\u0002\u0008\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 \u009e\u00012\u00020\u0001:\u0002\u009f\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001d\u0010\u0013J\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0008\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\u0008\u00a2\u0006\u0004\u0008%\u0010&J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00020\u0008\u00a2\u0006\u0004\u0008(\u0010$J\r\u0010)\u001a\u00020\u0008\u00a2\u0006\u0004\u0008)\u0010&J\u0017\u0010,\u001a\u00020\u000f2\u0008\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.\u00a2\u0006\u0004\u00080\u00101J\u0015\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u000802H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0018\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u00086\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u00088\u00109J\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008:\u00109J\u0011\u0010;\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008;\u0010\u0016J\u0011\u0010<\u001a\u0004\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008<\u0010\u001cJ\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u0008=\u00101R\"\u0010>\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010&\"\u0004\u0008A\u0010$R\"\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR(\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0004\u0008I\u0010J\u0012\u0004\u0008O\u0010\u0013\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NR\u001d\u0010Q\u001a\u0008\u0012\u0004\u0012\u00020H0P8\u0006\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR\u0016\u0010U\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010?R\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0016\u0010Y\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010?R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010?R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010CR$\u0010[\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008[\u0010\\\u001a\u0004\u0008]\u0010^\"\u0004\u0008_\u0010`R\"\u0010a\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008a\u0010?\u001a\u0004\u0008a\u0010&\"\u0004\u0008b\u0010$R$\u0010c\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008c\u0010d\u001a\u0004\u0008e\u00109\"\u0004\u0008f\u0010!R*\u0010h\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010g8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010mR\u0016\u0010n\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010?R\u0016\u0010o\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u0010?R$\u0010p\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010q\u001a\u0004\u0008r\u0010s\"\u0004\u0008t\u0010-R*\u0010w\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010u8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008w\u0010x\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R+\u0010~\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e\u00a2\u0006\u0013\n\u0004\u0008~\u0010d\u001a\u0004\u0008\u007f\u00109\"\u0005\u0008\u0080\u0001\u0010!R.\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020\u001e8\u0006@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0081\u0001\u0010d\u001a\u0005\u0008\u0082\u0001\u00109\"\u0005\u0008\u0083\u0001\u0010!R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001\u001a\u0006\u0008\u0087\u0001\u0010\u0088\u0001\"\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001R\'\u0010\u0091\u0001\u001a\u0012\u0012\r\u0012\u000b \u0090\u0001*\u0004\u0018\u00010\u000f0\u000f0\u008f\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R%\u0010\u0094\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u008f\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0092\u0001R9\u0010\u0099\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0008\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020H0\u0093\u00010\u0095\u0001028FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u0096\u0001\u0010\u0097\u0001\u001a\u0005\u0008\u0098\u0001\u00104R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u008f\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009b\u0001\u0010\u0092\u0001\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u00a8\u0006\u00a0\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "pid",
        "",
        "isLibraryContext",
        "Landroid/os/Bundle;",
        "extra",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "existingEntity",
        "parentPid",
        "",
        "setArgs",
        "(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V",
        "refreshData",
        "()V",
        "refreshState",
        "getExistingPlaylist",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/medialibrary/results/c;",
        "savePlaylistSession",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "removeSelectedTrackPositions",
        "",
        "title",
        "saveTitleToPlaylistSession",
        "(Ljava/lang/String;)V",
        "isUserInput",
        "setUserInputOnPlaylistVisibility",
        "(Z)V",
        "isUserInputOnPlaylistVisibility",
        "()Z",
        "isVisible",
        "storeInitialPlaylistVisibility",
        "getInitialPlaylistVisibility",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "recipe",
        "saveCoverRecipe",
        "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V",
        "Landroid/net/Uri;",
        "customArtworkUri",
        "updatePlaylistWithCroppedImage",
        "(Landroid/net/Uri;)V",
        "Landroidx/lifecycle/H;",
        "loadDataForNewPlaylist",
        "()Landroidx/lifecycle/H;",
        "commandId",
        "waitForSaveToComplete",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getTitleFromPlaylistSession",
        "()Ljava/lang/String;",
        "getDescriptionFromPlaylistSession",
        "createMediaEntityToAdd",
        "getExistingPlaylistSession",
        "updateCustomArtworkInPlaylistSession",
        "tempArtwork",
        "Z",
        "getTempArtwork",
        "setTempArtwork",
        "persistentId",
        "J",
        "getPersistentId",
        "()J",
        "setPersistentId",
        "(J)V",
        "",
        "launchMode",
        "I",
        "getLaunchMode",
        "()I",
        "setLaunchMode",
        "(I)V",
        "getLaunchMode$annotations",
        "",
        "selectedItemIds",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "isAddItemToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "itemToAddToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "isAddingMultipleItems",
        "LF9/a;",
        "filterByEntity",
        "LF9/a;",
        "getFilterByEntity",
        "()LF9/a;",
        "setFilterByEntity",
        "(LF9/a;)V",
        "isShowOfflineContentOnly",
        "setShowOfflineContentOnly",
        "playlistImageUrl",
        "Ljava/lang/String;",
        "getPlaylistImageUrl",
        "setPlaylistImageUrl",
        "",
        "playlistImageUrls",
        "[Ljava/lang/String;",
        "getPlaylistImageUrls",
        "()[Ljava/lang/String;",
        "setPlaylistImageUrls",
        "([Ljava/lang/String;)V",
        "mIsUserInputOnVisibility",
        "mInitialVisibility",
        "coverArtworkRecipe",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "getCoverArtworkRecipe",
        "()Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "setCoverArtworkRecipe",
        "",
        "Ln7/a$a;",
        "coversList",
        "Ljava/util/List;",
        "getCoversList",
        "()Ljava/util/List;",
        "setCoversList",
        "(Ljava/util/List;)V",
        "value",
        "userPlaylistTitle",
        "getUserPlaylistTitle",
        "setUserPlaylistTitle",
        "userPlaylistDescription",
        "getUserPlaylistDescription",
        "setUserPlaylistDescription",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "pageResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPageResponse",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setPageResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "playlistSession",
        "LJ9/a;",
        "existingPlaylist",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroidx/lifecycle/MutableLiveData;",
        "kotlin.jvm.PlatformType",
        "reloadTrigger",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "selectedItemSateLiveData",
        "Lkotlin/Pair;",
        "result$delegate",
        "Lai/k;",
        "getResult",
        "result",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
        "errorLiveData",
        "getErrorLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$a;

.field private static final TAG:Ljava/lang/String; = "NewPlaylistViewModel"


# instance fields
.field private coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

.field private coversList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;"
        }
    .end annotation
.end field

.field private final errorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
            ">;"
        }
    .end annotation
.end field

.field private existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private filterByEntity:LF9/a;

.field private isAddItemToPlaylist:Z

.field private isAddingMultipleItems:Z

.field private isLibraryContext:Z

.field private isShowOfflineContentOnly:Z

.field private itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

.field private launchMode:I

.field private mInitialVisibility:Z

.field private mIsUserInputOnVisibility:Z

.field public pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private parentPid:J

.field private persistentId:J

.field private playlistImageUrl:Ljava/lang/String;

.field private playlistImageUrls:[Ljava/lang/String;

.field private playlistSession:LJ9/a;

.field private final reloadTrigger:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final result$delegate:Lai/k;

.field private final selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private tempArtwork:Z

.field private volatile userPlaylistDescription:Ljava/lang/String;

.field private volatile userPlaylistTitle:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->launchMode:I

    .line 11
    .line 12
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->mInitialVisibility:Z

    .line 21
    .line 22
    const-string v0, ""

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistTitle:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistDescription:Ljava/lang/String;

    .line 27
    .line 28
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->reloadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 36
    .line 37
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    invoke-direct {v0, p1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    new-instance p1, LFj/m;

    .line 45
    .line 46
    const/4 v0, 0x7

    .line 47
    invoke-direct {p1, p0, v0}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->result$delegate:Lai/k;

    .line 55
    .line 56
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->loadDataForNewPlaylist$lambda$3(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$waitForSaveToComplete(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->waitForSaveToComplete(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/Unit;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->result_delegate$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/Unit;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->result_delegate$lambda$1(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createMediaEntityToAdd()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    :try_start_0
    invoke-static {v0}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v2, v1

    .line 34
    :goto_1
    if-eqz v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v4, 0x1

    .line 47
    if-ne v3, v4, :cond_2

    .line 48
    .line 49
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isAddItemToPlaylist:Z

    .line 50
    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v4, 0x0

    .line 55
    :goto_2
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setStrictLibraryInstance(Z)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    :cond_3
    return-object v0

    .line 59
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 60
    .line 61
    .line 62
    :cond_4
    return-object v1
.end method

.method private final getDescriptionFromPlaylistSession()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, LJ6/f$a;->PLAYLIST_DESCRIPTION:LJ6/f$a;

    .line 6
    .line 7
    invoke-interface {p0, v0}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private final getExistingPlaylistSession()LJ9/a;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/AppleMusicApplication;->H:LJ9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getTitleFromPlaylistSession()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 6
    .line 7
    invoke-interface {p0, v0}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private final loadDataForNewPlaylist()Landroidx/lifecycle/H;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylistSession()LJ9/a;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylistSession()LJ9/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 14
    .line 15
    if-nez v1, :cond_8

    .line 16
    .line 17
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->launchMode:I

    .line 18
    .line 19
    if-ne v1, v0, :cond_7

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->createMediaEntityToAdd()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    new-instance v9, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isAddingMultipleItems:Z

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    instance-of v1, v0, Lcom/apple/android/music/model/Playlist;

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v0, v1

    .line 49
    :goto_0
    if-nez v0, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 52
    .line 53
    instance-of v2, v0, Lcom/apple/android/music/model/Playlist;

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    move-object v1, v0

    .line 58
    check-cast v1, Lcom/apple/android/music/model/Playlist;

    .line 59
    .line 60
    :cond_1
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    new-instance v1, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_2

    .line 90
    .line 91
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Ljava/util/Map$Entry;

    .line 96
    .line 97
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    invoke-static {v2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 120
    .line 121
    .line 122
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    if-eqz v10, :cond_4

    .line 127
    .line 128
    move-object v0, v10

    .line 129
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_4

    .line 136
    .line 137
    new-instance v2, LI9/d;

    .line 138
    .line 139
    sget-object v3, LJ9/a$b;->NEW:LJ9/a$b;

    .line 140
    .line 141
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 146
    .line 147
    sget-object v1, LUj/q;->a:LOj/e;

    .line 148
    .line 149
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    iget-wide v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->parentPid:J

    .line 162
    .line 163
    const/4 v11, 0x4

    .line 164
    const/4 v5, 0x0

    .line 165
    invoke-direct/range {v2 .. v11}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 166
    .line 167
    .line 168
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 169
    .line 170
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 171
    .line 172
    if-eqz v0, :cond_5

    .line 173
    .line 174
    if-eqz v8, :cond_6

    .line 175
    .line 176
    :cond_5
    if-nez v10, :cond_b

    .line 177
    .line 178
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 179
    .line 180
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITHOUT_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_7
    new-instance v1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 187
    .line 188
    iget-wide v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 189
    .line 190
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(J)V

    .line 191
    .line 192
    .line 193
    new-instance v2, LN6/f$a;

    .line 194
    .line 195
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 196
    .line 197
    .line 198
    const/4 v3, 0x0

    .line 199
    iput-boolean v3, v2, LN6/h$a;->f:Z

    .line 200
    .line 201
    const/4 v3, 0x1

    .line 202
    iput-boolean v3, v2, LN6/f$a;->r:Z

    .line 203
    .line 204
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 205
    .line 206
    invoke-direct {v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v4, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    new-instance v4, LN6/f;

    .line 214
    .line 215
    invoke-direct {v4, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-static {v2}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-static {v2}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 255
    .line 256
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-interface {v2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    new-instance v2, Lb9/a;

    .line 265
    .line 266
    invoke-direct {v2, p0, v0}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 267
    .line 268
    .line 269
    invoke-static {v1, v2}, Landroidx/lifecycle/Transformations;->a(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    return-object p0

    .line 274
    :cond_8
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getTitleFromPlaylistSession()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    const-string v1, ""

    .line 279
    .line 280
    if-nez v0, :cond_9

    .line 281
    .line 282
    move-object v0, v1

    .line 283
    :cond_9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistTitle(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getDescriptionFromPlaylistSession()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    if-nez v0, :cond_a

    .line 291
    .line 292
    goto :goto_2

    .line 293
    :cond_a
    move-object v1, v0

    .line 294
    :goto_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistDescription(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    :cond_b
    :goto_3
    new-instance p0, Landroidx/lifecycle/MutableLiveData;

    .line 298
    .line 299
    invoke-direct {p0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 300
    .line 301
    .line 302
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 303
    .line 304
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    return-object p0
.end method

.method private static final loadDataForNewPlaylist$lambda$3(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 10

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    if-eqz v8, :cond_2

    .line 8
    .line 9
    move-object v0, v8

    .line 10
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LI9/d;

    .line 22
    .line 23
    sget-object v1, LJ9/a$b;->EXISTING:LJ9/a$b;

    .line 24
    .line 25
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 30
    .line 31
    sget-object v2, LUj/q;->a:LOj/e;

    .line 32
    .line 33
    invoke-virtual {v2}, LOj/e;->z0()LOj/e;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {p1, v2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-wide v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    const/16 v9, 0x30

    .line 54
    .line 55
    invoke-direct/range {v0 .. v9}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getTitleFromPlaylistSession()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, ""

    .line 65
    .line 66
    if-nez p1, :cond_0

    .line 67
    .line 68
    move-object p1, v0

    .line 69
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistTitle(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getDescriptionFromPlaylistSession()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-nez p1, :cond_1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    move-object v0, p1

    .line 80
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistDescription(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 86
    .line 87
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITHOUT_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method private static final result_delegate$lambda$1(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)Landroidx/lifecycle/H;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->reloadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    new-instance v1, LU5/e;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    invoke-direct {v1, p0, v2}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1}, Landroidx/lifecycle/Transformations;->b(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final result_delegate$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/Unit;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->loadDataForNewPlaylist()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    invoke-static {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->e(Landroidx/lifecycle/H;Landroidx/lifecycle/H;)Landroidx/lifecycle/MediatorLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic setArgs$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;JILjava/lang/Object;)V
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x2

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p7, 0x10

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    const-wide/16 p5, 0x0

    .line 12
    .line 13
    :cond_1
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    move-wide v5, p5

    .line 18
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private final updateCustomArtworkInPlaylistSession(Landroid/net/Uri;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mounted"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v1, Ljava/io/File;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    sget-object v0, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p0, v0, p1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method private final waitForSaveToComplete(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-nez p0, :cond_3

    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_3
    :try_start_1
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 63
    .line 64
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$d;

    .line 73
    .line 74
    invoke-direct {v1, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$d;-><init>(J)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v1}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 82
    .line 83
    const-wide/16 p1, 0x5

    .line 84
    .line 85
    invoke-virtual {p0, p1, p2}, Lzh/i;->o(J)LKh/y;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iput v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

    .line 90
    .line 91
    new-instance p1, LNj/l;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, LNj/l;->s()V

    .line 101
    .line 102
    .line 103
    new-instance p2, Lcom/apple/android/music/utils/R0;

    .line 104
    .line 105
    invoke-direct {p2, p1}, Lcom/apple/android/music/utils/R0;-><init>(LNj/l;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, Lcom/apple/android/music/utils/Q0;

    .line 109
    .line 110
    const/4 v1, 0x0

    .line 111
    invoke-direct {v0, p2, v1}, Lcom/apple/android/music/utils/Q0;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, LNj/l;->u(Loi/l;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, p2}, Lzh/i;->d(Lzh/k;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-ne p0, p3, :cond_4

    .line 125
    .line 126
    return-object p3

    .line 127
    :cond_4
    :goto_1
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :catch_0
    move-exception p0

    .line 132
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method


# virtual methods
.method public final getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCoversList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->coversList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFilterByEntity()LF9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInitialPlaylistVisibility()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->mInitialVisibility:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLaunchMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->launchMode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "pageResponse"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistImageUrls()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistImageUrls:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Ljava/lang/Boolean;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->result$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getSelectedItemIds()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTempArtwork()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->tempArtwork:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getUserPlaylistDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistDescription:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserPlaylistTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isUserInputOnPlaylistVisibility()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->mIsUserInputOnVisibility:Z

    .line 2
    .line 3
    return p0
.end method

.method public final refreshData()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->reloadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final refreshState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final removeSelectedTrackPositions()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 4
    .line 5
    const-string v1, "<this>"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Ldi/c;->a:Ldi/c;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-interface {v2, v1}, LJ9/a;->removeItemAtIdx(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public final saveCoverRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    return-void
.end method

.method public final savePlaylistSession(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v3, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->b:Lcom/apple/android/medialibrary/results/c;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 46
    .line 47
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->b:Lcom/apple/android/medialibrary/results/c;

    .line 60
    .line 61
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 68
    .line 69
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->tempArtwork:Z

    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 80
    .line 81
    if-eqz p1, :cond_e

    .line 82
    .line 83
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 84
    .line 85
    iput v5, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

    .line 86
    .line 87
    invoke-interface {p1, v0}, LJ9/a;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v1, :cond_5

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 95
    .line 96
    if-eqz p1, :cond_e

    .line 97
    .line 98
    iget-object v2, p1, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 99
    .line 100
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    sget-object v7, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 105
    .line 106
    if-ne v2, v7, :cond_d

    .line 107
    .line 108
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 109
    .line 110
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->b:Lcom/apple/android/medialibrary/results/c;

    .line 111
    .line 112
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

    .line 113
    .line 114
    iget-wide v2, p1, Lcom/apple/android/medialibrary/results/c;->b:J

    .line 115
    .line 116
    invoke-direct {p0, v2, v3, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->waitForSaveToComplete(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-ne v2, v1, :cond_6

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    move-object v2, p0

    .line 124
    move-object p0, p1

    .line 125
    :goto_2
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 126
    .line 127
    if-eqz p1, :cond_c

    .line 128
    .line 129
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 130
    .line 131
    iput-object v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 132
    .line 133
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->b:Lcom/apple/android/medialibrary/results/c;

    .line 134
    .line 135
    iput v4, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$b;->e:I

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Lja/Y;->d(Lgi/c;)Ljava/lang/Enum;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-ne p1, v1, :cond_7

    .line 142
    .line 143
    :goto_3
    return-object v1

    .line 144
    :cond_7
    move-object v0, v2

    .line 145
    :goto_4
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 146
    .line 147
    if-ne p1, v1, :cond_c

    .line 148
    .line 149
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 150
    .line 151
    if-eqz p1, :cond_8

    .line 152
    .line 153
    invoke-interface {p1, v5}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 154
    .line 155
    .line 156
    :cond_8
    new-instance p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 157
    .line 158
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 159
    .line 160
    if-eqz v1, :cond_9

    .line 161
    .line 162
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    goto :goto_5

    .line 167
    :cond_9
    move-object v1, v6

    .line 168
    :goto_5
    invoke-direct {p1, v1, v4}, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;-><init>(Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 172
    .line 173
    instance-of v1, v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 174
    .line 175
    if-eqz v1, :cond_a

    .line 176
    .line 177
    move-object v6, v0

    .line 178
    check-cast v6, Lcom/apple/android/music/model/BaseContentItem;

    .line 179
    .line 180
    :cond_a
    if-eqz v6, :cond_b

    .line 181
    .line 182
    invoke-virtual {v6}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    :cond_b
    new-instance v0, LP9/d;

    .line 186
    .line 187
    const/16 v1, 0x1b

    .line 188
    .line 189
    invoke-direct {v0, v1, p1}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 193
    .line 194
    .line 195
    :cond_c
    return-object p0

    .line 196
    :cond_d
    return-object p1

    .line 197
    :cond_e
    return-object v6
.end method

.method public final saveTitleToPlaylistSession(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistSession:LJ9/a;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    sget-object v0, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    .line 11
    .line 12
    invoke-interface {p0, v0, p1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    :goto_0
    iput-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 11
    .line 12
    if-eqz p4, :cond_1

    .line 13
    .line 14
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    :cond_1
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isAddItemToPlaylist:Z

    .line 17
    .line 18
    if-eqz p3, :cond_4

    .line 19
    .line 20
    const-string p1, "launchMode"

    .line 21
    .line 22
    const/4 p4, 0x2

    .line 23
    invoke-virtual {p3, p1, p4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->launchMode:I

    .line 28
    .line 29
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isLibraryContext:Z

    .line 30
    .line 31
    const-string p1, "intent_key_add_item_to_playlist_in_mode"

    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    invoke-virtual {p3, p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isAddItemToPlaylist:Z

    .line 39
    .line 40
    const-string p1, "intent_key_add_item_to_playlist"

    .line 41
    .line 42
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    instance-of p4, p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 47
    .line 48
    if-eqz p4, :cond_2

    .line 49
    .line 50
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const/4 p1, 0x0

    .line 54
    :goto_1
    if-nez p1, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    :cond_3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 59
    .line 60
    const-string p1, "intent_key_is_adding_multiple_items_to_playlist"

    .line 61
    .line 62
    invoke-virtual {p3, p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isAddingMultipleItems:Z

    .line 67
    .line 68
    const-string p1, "intent_key_filter_by_entity"

    .line 69
    .line 70
    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LF9/a;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->filterByEntity:LF9/a;

    .line 77
    .line 78
    const-string p1, "intent_key_library_downloaded_music"

    .line 79
    .line 80
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 85
    .line 86
    :cond_4
    iput-wide p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->parentPid:J

    .line 87
    .line 88
    return-void
.end method

.method public final setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    return-void
.end method

.method public final setCoversList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->coversList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setFilterByEntity(LF9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->filterByEntity:LF9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setLaunchMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->launchMode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 7
    .line 8
    return-void
.end method

.method public final setPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistImageUrls([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->playlistImageUrls:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTempArtwork(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->tempArtwork:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setUserInputOnPlaylistVisibility(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->mIsUserInputOnVisibility:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setUserPlaylistDescription(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x3f

    .line 7
    .line 8
    invoke-static {p1, v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistDescription:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public final setUserPlaylistTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x3f

    .line 7
    .line 8
    invoke-static {p1, v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->userPlaylistTitle:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method

.method public final storeInitialPlaylistVisibility(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->mInitialVisibility:Z

    .line 2
    .line 3
    return-void
.end method

.method public final updatePlaylistWithCroppedImage(Landroid/net/Uri;)V
    .locals 5

    .line 1
    const-string v0, "customArtworkUri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->updateCustomArtworkInPlaylistSession(Landroid/net/Uri;)V

    .line 7
    .line 8
    .line 9
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 10
    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v2, v0, v2

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    sget-object v2, Li7/j;->INSTANCE:Li7/j;

    .line 18
    .line 19
    invoke-virtual {v2, v0, v1}, Li7/j;->s(J)V

    .line 20
    .line 21
    .line 22
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 23
    .line 24
    invoke-virtual {v2, v0, v1}, Li7/j;->u(J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v0, v1, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :cond_0
    iget-wide v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->persistentId:J

    .line 46
    .line 47
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 48
    .line 49
    invoke-static {v3, v4, v1, v0}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-virtual {v2, v0}, Li7/j;->v(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-static {}, LC3/k;->e()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->existingPlaylist:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v2, "toString(...)"

    .line 79
    .line 80
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v1, p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    const/4 p1, 0x1

    .line 90
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->tempArtwork:Z

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshData()V

    .line 93
    .line 94
    .line 95
    return-void
.end method
