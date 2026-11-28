.class public final Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lo7/J;
.implements Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$a;,
        Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002*\u0002\u0081\u0001\u0008\u0007\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0085\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008%\u0010\u0005J\u000f\u0010&\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008&\u0010$J\u0017\u0010)\u001a\u00020\u00082\u0006\u0010(\u001a\u00020\'H\u0014\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008/\u0010\u0005J\u000f\u00100\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u00080\u0010\u0005J\u000f\u00101\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u00081\u0010\u0005J\u0011\u00103\u001a\u0004\u0018\u000102H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020\u00082\u0006\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010:\u001a\u00020\u00082\u0006\u00109\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008<\u0010\u0005J\u000f\u0010>\u001a\u00020=H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010B\u001a\u00020\u00082\u0006\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010F\u001a\u00020\u00082\u0006\u0010E\u001a\u00020DH\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u000f\u0010H\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008H\u0010\u0005J\u000f\u0010I\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008I\u0010$J\u000f\u0010J\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008J\u0010\u0005J\u0017\u0010L\u001a\u00020\u00082\u0006\u0010K\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u000f\u0010N\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008N\u0010$J\u000f\u0010O\u001a\u00020\"H\u0014\u00a2\u0006\u0004\u0008O\u0010$J!\u0010S\u001a\u00020\u00082\u0006\u0010P\u001a\u00020\u001f2\u0008\u0010R\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u001d\u0010W\u001a\u00020\u00082\u000c\u0010V\u001a\u0008\u0012\u0004\u0012\u00020=0UH\u0002\u00a2\u0006\u0004\u0008W\u0010XJ\u000f\u0010Y\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008Y\u0010\u0005J\u0019\u0010\\\u001a\u00020\u00082\u0008\u0010[\u001a\u0004\u0018\u00010ZH\u0002\u00a2\u0006\u0004\u0008\\\u0010]J\u000f\u0010^\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008^\u0010\u0005J\u0019\u0010a\u001a\u00020\u00062\u0008\u0010`\u001a\u0004\u0018\u00010_H\u0002\u00a2\u0006\u0004\u0008a\u0010bJ\u0017\u0010c\u001a\u00020\u00082\u0006\u00106\u001a\u000205H\u0002\u00a2\u0006\u0004\u0008c\u00108J\u000f\u0010d\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008d\u0010\u0005R\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010eR\u0016\u0010P\u001a\u00020f8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008P\u0010gR$\u0010h\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010mR\u001e\u0010n\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008n\u0010o\u0012\u0004\u0008p\u0010\u0005R\"\u0010s\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002050r0q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008v\u0010w\u001a\u0004\u0008x\u0010yR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008|\u0010}R\"\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008~\u0010w\u001a\u0004\u0008\u007f\u0010\u001bR\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001\u00a8\u0006\u0088\u0001\u00b2\u0006\u000e\u0010\u0087\u0001\u001a\u00030\u0086\u00018\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lo7/J;",
        "Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onActivityCreated",
        "onDestroyView",
        "Landroid/net/Uri;",
        "uri",
        "setCroppedImage",
        "(Landroid/net/Uri;)V",
        "",
        "Lh8/a;",
        "getTitleScrollListenerViewBundles",
        "()Ljava/util/List;",
        "Lcom/apple/android/music/common/I0$b;",
        "getCallback",
        "()Lcom/apple/android/music/common/I0$b;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "getRecyclerView",
        "()Landroidx/recyclerview/widget/RecyclerView;",
        "",
        "adapterAllowsExternalRefresh",
        "()Z",
        "refreshViews",
        "isProcessEditPlEvents",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        "svPlaylistSessionEvent",
        "onSVPlaylistSessionEvent",
        "(Lcom/apple/android/medialibrary/playlist/events/f;)V",
        "Landroid/view/MenuItem;",
        "item",
        "onOptionsItemSelected",
        "(Landroid/view/MenuItem;)Z",
        "startActionMode",
        "stopActionMode",
        "startAddMusicMode",
        "Landroidx/lifecycle/C;",
        "lifecycleOwner",
        "()Landroidx/lifecycle/C;",
        "",
        "title",
        "titleWasChanged",
        "(Ljava/lang/String;)V",
        "view",
        "openKeyboardForTitle",
        "(Landroid/view/View;)V",
        "setOnCustomImageClick",
        "",
        "getDecorViewHorizontalPadding",
        "()I",
        "itemPos",
        "isSelected",
        "editPlaylistSelectItem",
        "(IZ)V",
        "Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;",
        "mode",
        "onActionItemClicked",
        "(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V",
        "onDestroyActionMode",
        "onBackPressed",
        "updatePlaylistArtwork",
        "didUserChange",
        "setUserChangedPlaylistVisibility",
        "(Z)V",
        "didUserChangePlaylistVisibility",
        "isAddMusicMode",
        "recyclerView",
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
        "playlistPageController",
        "setupDrag",
        "(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V",
        "",
        "selected",
        "setControllerData",
        "(Ljava/util/Set;)V",
        "savePlaylist",
        "Lcom/apple/android/medialibrary/results/c;",
        "saveResult",
        "onPlaylistSaveFinished",
        "(Lcom/apple/android/medialibrary/results/c;)V",
        "showUpdatedPlaylist",
        "",
        "id",
        "openPlaylistBundle",
        "(Ljava/lang/Long;)Landroid/os/Bundle;",
        "setActionModeTitle",
        "startActionModeForDeletingTracks",
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
        "Lcom/airbnb/epoxy/EpoxyRecyclerView;",
        "Lcom/airbnb/epoxy/EpoxyRecyclerView;",
        "pid",
        "Ljava/lang/Long;",
        "getPid",
        "()Ljava/lang/Long;",
        "setPid",
        "(Ljava/lang/Long;)V",
        "launchMode",
        "Ljava/lang/Integer;",
        "getLaunchMode$annotations",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "liveImageUrls",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
        "vm$delegate",
        "Lai/k;",
        "getVm",
        "()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
        "vm",
        "LSb/m1;",
        "imageSelector",
        "LSb/m1;",
        "mTitleScrollListenerContainerList$delegate",
        "getMTitleScrollListenerContainerList",
        "mTitleScrollListenerContainerList",
        "com/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c",
        "onDragCallback",
        "Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$a;

.field private static final TAG:Ljava/lang/String; = "NewPlaylistFragment"


# instance fields
.field private imageSelector:LSb/m1;

.field private launchMode:Ljava/lang/Integer;

.field private liveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mTitleScrollListenerContainerList$delegate:Lai/k;

.field private onDragCallback:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;

.field private pid:Ljava/lang/Long;

.field private playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field private recyclerView:Lcom/airbnb/epoxy/EpoxyRecyclerView;

.field private final vm$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->Companion:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$f;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$f;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$g;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$g;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$f;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$h;

    .line 36
    .line 37
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$h;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$i;

    .line 41
    .line 42
    invoke-direct {v3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$i;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$j;

    .line 46
    .line 47
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$j;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lai/k;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->vm$delegate:Lai/k;

    .line 55
    .line 56
    new-instance v0, LSa/B;

    .line 57
    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-direct {v0, v1}, LSa/B;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->mTitleScrollListenerContainerList$delegate:Lai/k;

    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 71
    .line 72
    .line 73
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onDragCallback:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;

    .line 74
    .line 75
    return-void
.end method

.method public static final synthetic access$getPlaylistPageController$p(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getVm(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$onPlaylistSaveFinished(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/medialibrary/results/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onPlaylistSaveFinished(Lcom/apple/android/medialibrary/results/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getMTitleScrollListenerContainerList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->mTitleScrollListenerContainerList$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->vm$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final mTitleScrollListenerContainerList_delegate$lambda$0()Ljava/util/List;
    .locals 4

    .line 1
    new-instance v0, Lh8/a;

    .line 2
    .line 3
    const v1, 0x7f0a00d2

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0a027b

    .line 7
    .line 8
    .line 9
    const v3, 0x7f0a0279

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v2, v3, v1}, Lh8/a;-><init>(III)V

    .line 13
    .line 14
    .line 15
    filled-new-array {v0}, [Lh8/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method private static final onActionItemClicked$lambda$15(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->removeSelectedTrackPositions()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;->a:LSa/q;

    .line 20
    .line 21
    invoke-virtual {p1}, LSa/q;->invoke()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshData()V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method

.method private static final onActivityCreated$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;)Lkotlin/Unit;
    .locals 10

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    instance-of v3, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v0, v2

    .line 29
    :goto_0
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionEnabled(Z)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move-object v0, v2

    .line 80
    :goto_1
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    new-instance v1, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 99
    .line 100
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 101
    .line 102
    const/4 v4, 0x1

    .line 103
    invoke-direct {v1, v0, v3, v4}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 104
    .line 105
    .line 106
    sget-object v3, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 107
    .line 108
    invoke-virtual {v3, v1}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/a0;

    .line 120
    .line 121
    invoke-direct {v5, v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/a0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;)V

    .line 122
    .line 123
    .line 124
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 125
    .line 126
    invoke-direct {p1, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v4, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyWithoutArtworkToken()V

    .line 133
    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_4
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Ljava/util/Set;

    .line 141
    .line 142
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setControllerData(Ljava/util/Set;)V

    .line 143
    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-eqz v0, :cond_6

    .line 155
    .line 156
    new-instance v3, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 157
    .line 158
    const/4 v6, 0x0

    .line 159
    const/4 v7, 0x0

    .line 160
    const-string v4, "0.1"

    .line 161
    .line 162
    const/4 v5, 0x0

    .line 163
    const/16 v8, 0xc

    .line 164
    .line 165
    const/4 v9, 0x0

    .line 166
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v0, v3}, LJ9/a;->w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_7

    .line 181
    .line 182
    sget-object v1, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 183
    .line 184
    invoke-interface {v0, v1}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    goto :goto_2

    .line 189
    :cond_7
    move-object v0, v2

    .line 190
    :goto_2
    if-eqz v0, :cond_a

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-nez v0, :cond_8

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_8
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    if-eqz v1, :cond_9

    .line 212
    .line 213
    sget-object v3, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 214
    .line 215
    invoke-interface {v1, v3}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    goto :goto_3

    .line 220
    :cond_9
    move-object v1, v2

    .line 221
    :goto_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setPlaylistImageUrl(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    :cond_a
    :goto_4
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    check-cast p1, Ljava/util/Set;

    .line 229
    .line 230
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setControllerData(Ljava/util/Set;)V

    .line 231
    .line 232
    .line 233
    :goto_5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    if-eqz p1, :cond_c

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getActivityLevelAttributesReaderInterface()Lcom/apple/android/music/viewmodel/a;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    if-eqz v0, :cond_b

    .line 248
    .line 249
    const/16 v1, 0x20

    .line 250
    .line 251
    const-class v2, LJ9/a;

    .line 252
    .line 253
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    move-object v2, v0

    .line 258
    check-cast v2, LJ9/a;

    .line 259
    .line 260
    :cond_b
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    if-nez p1, :cond_c

    .line 265
    .line 266
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    const/16 v0, 0x38

    .line 275
    .line 276
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 280
    .line 281
    return-object p0
.end method

.method private static final onActivityCreated$lambda$7$lambda$4$lambda$3(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;[Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-direct {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p3, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setPlaylistImageUrl(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    invoke-direct {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setPlaylistImageUrls([Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/util/Set;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setControllerData(Ljava/util/Set;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method

.method private static final onActivityCreated$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$b;->a:[I

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v0, v0, v1

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private static final onCreate$lambda$1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Landroid/net/Uri;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setCroppedImage(Landroid/net/Uri;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private final onPlaylistSaveFinished(Lcom/apple/android/medialibrary/results/c;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p1, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-eqz p1, :cond_3

    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 17
    .line 18
    if-ne p1, v0, :cond_2

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->showUpdatedPlaylist()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final openPlaylistBundle(Ljava/lang/Long;)Landroid/os/Bundle;
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "intent_destination_id"

    .line 7
    .line 8
    const v2, 0x7f0a0085

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    const-string v1, "launchMode"

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    const-string p1, "medialibrary_pid"

    .line 28
    .line 29
    invoke-virtual {v0, p1, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 30
    .line 31
    .line 32
    const-string p1, "intent_key_library_downloaded_music"

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-virtual {v0, p1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 39
    .line 40
    .line 41
    const-string p0, "repo_cache_reload"

    .line 42
    .line 43
    invoke-virtual {v0, p0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public static synthetic r1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onActionItemClicked$lambda$15(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onActivityCreated$lambda$7(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final savePlaylist()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->setNewPlaylistLook(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v1, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    invoke-static {v0, v1, v3, v2, v4}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LUj/q;->a:LOj/e;

    .line 33
    .line 34
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;

    .line 35
    .line 36
    invoke-direct {v5, v0, p0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$d;-><init>(LNj/O;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v1, v2, v3, v5, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private final setActionModeTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyActionModeTitle(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private final setControllerData(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p1, p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method private final setupDrag(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V
    .locals 8

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x3

    .line 5
    invoke-static {v1, v0}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    new-instance v7, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const-class v6, Lq7/f;

    .line 16
    .line 17
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/airbnb/epoxy/F;

    .line 21
    .line 22
    move-object v4, p1

    .line 23
    move-object v3, p2

    .line 24
    invoke-direct/range {v2 .. v7}, Lcom/airbnb/epoxy/F;-><init>(Lcom/airbnb/epoxy/r;Landroidx/recyclerview/widget/RecyclerView;ILjava/lang/Class;Ljava/util/ArrayList;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onDragCallback:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$c;

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Lcom/airbnb/epoxy/F;->a(Lde/f;)Landroidx/recyclerview/widget/p;

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/NullPointerException;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final showUpdatedPlaylist()V
    .locals 15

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->launchMode:Ljava/lang/Integer;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x2

    .line 27
    if-ne v0, v2, :cond_3

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, LJ9/a;->playlistPersistentID()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_2
    invoke-direct {p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->openPlaylistBundle(Ljava/lang/Long;)Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string p0, "intent_destination_id"

    .line 56
    .line 57
    const v0, 0x7f0a02f3

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, p0, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    new-instance v5, LO4/L;

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const v8, 0x7f0a0080

    .line 69
    .line 70
    .line 71
    const/4 v9, 0x1

    .line 72
    const/4 v10, 0x0

    .line 73
    const/4 v11, -0x1

    .line 74
    move v12, v11

    .line 75
    move v13, v11

    .line 76
    move v14, v11

    .line 77
    invoke-direct/range {v5 .. v14}, LO4/L;-><init>(ZZIZZIIII)V

    .line 78
    .line 79
    .line 80
    const/16 v7, 0x8

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_3
    :goto_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const v2, 0x7f0a0086

    .line 92
    .line 93
    .line 94
    const/4 v3, 0x1

    .line 95
    invoke-virtual {v0, v2, v3}, LO4/w;->g(IZ)V

    .line 96
    .line 97
    .line 98
    const/16 v0, 0x52

    .line 99
    .line 100
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method private final startActionModeForDeletingTracks()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->startActionMode()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->stopActionMode()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const v3, 0x7f120023

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "getQuantityString(...)"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setActionModeTitle(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private static final startAddMusicMode$lambda$9(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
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

.method public static synthetic t1()Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->mTitleScrollListenerContainerList_delegate$lambda$0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic u1(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;[Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onActivityCreated$lambda$7$lambda$4$lambda$3(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lkotlin/Pair;[Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onActivityCreated$lambda$8(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Landroid/net/Uri;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onCreate$lambda$1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Landroid/net/Uri;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public didUserChangePlaylistVisibility()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->isUserInputOnPlaylistVisibility()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public editPlaylistSelectItem(IZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshState()V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->startActionModeForDeletingTracks()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getDecorViewHorizontalPadding()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Landroidx/fragment/app/DialogFragment;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Landroidx/fragment/app/DialogFragment;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    add-int/2addr p0, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    :goto_1
    return p0
.end method

.method public bridge synthetic getItemDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getPid()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->pid:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->recyclerView:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "recyclerView"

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

.method public getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getMTitleScrollListenerContainerList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public isAddMusicMode()Z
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

.method public isProcessEditPlEvents()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public lifecycleOwner()Landroidx/lifecycle/C;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public onActionItemClicked(Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;)V
    .locals 3

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    new-instance v1, Landroidx/work/impl/utils/b;

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    invoke-direct {v1, p0, v2, p1}, Landroidx/work/impl/utils/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/c0;->a(Landroidx/fragment/app/o;ILoi/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 11

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->recyclerView:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 9
    .line 10
    const-string v0, "recyclerView"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz p1, :cond_9

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 16
    .line 17
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setupDrag(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->recyclerView:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 21
    .line 22
    if-eqz p1, :cond_8

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v0, v1

    .line 34
    :goto_0
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_7

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-wide/16 v2, 0x0

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    const-string v0, "intent_key_edit_playlist_item_id"

    .line 52
    .line 53
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 54
    .line 55
    .line 56
    move-result-wide v4

    .line 57
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    move-object v5, p1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    move-object v5, v1

    .line 64
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    const-string v0, "intent_key_new_playlist_parent_pid"

    .line 71
    .line 72
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    :cond_2
    move-wide v9, v2

    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    const-string v0, "intent_key_edit_playlist_item"

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    move-object p1, v1

    .line 91
    :goto_2
    instance-of v0, p1, Lcom/apple/android/music/model/Playlist;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_4
    move-object p1, v1

    .line 99
    :goto_3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, LM9/p;->k(Landroid/content/Context;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    invoke-static {p1}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    move-object v8, p1

    .line 125
    goto :goto_4

    .line 126
    :cond_5
    move-object v8, v1

    .line 127
    :goto_4
    invoke-virtual/range {v4 .. v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setArgs(Ljava/lang/Long;ZLandroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;J)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-eqz p1, :cond_6

    .line 135
    .line 136
    const-string v0, "intent_key_is_adding_multiple_items_to_playlist"

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    :cond_6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_7

    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_7

    .line 160
    .line 161
    const-string v0, "intent_key_add_item_to_playlist"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_7
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getResult()Landroidx/lifecycle/H;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    new-instance v1, LK/b0;

    .line 179
    .line 180
    const/4 v2, 0x5

    .line 181
    invoke-direct {v1, p0, v2}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 182
    .line 183
    .line 184
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 185
    .line 186
    invoke-direct {v2, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1, v0, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 190
    .line 191
    .line 192
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/Z;

    .line 193
    .line 194
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/Z;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 195
    .line 196
    .line 197
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :cond_8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw v1

    .line 217
    :cond_9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v1
.end method

.method public onBackPressed()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/16 v2, 0x39

    .line 28
    .line 29
    invoke-virtual {p0, v2, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-ne v0, v1, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return v1
.end method

.method public bridge synthetic onCollectionsDownloadedRefresh()V
    .locals 0

    .line 1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f140490

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, LFj/n;

    .line 12
    .line 13
    const/4 p1, 0x3

    .line 14
    invoke-direct {v3, p0, p1}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const-string v1, "temp_playlist_image_upload.png"

    .line 20
    .line 21
    const/16 v6, 0x18

    .line 22
    .line 23
    move-object v0, p0

    .line 24
    invoke-static/range {v0 .. v6}, LSb/q1;->a(Landroidx/fragment/app/o;Ljava/lang/String;Ljava/lang/String;Loi/l;LI/A0;Loi/a;I)LSb/s1;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->imageSelector:LSb/m1;

    .line 29
    .line 30
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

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
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "requireContext(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->isAddMusicMode()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-direct {v2, v3, v1, v4, v5}, Lcom/apple/android/music/collection/mediaapi/controller/b;-><init>(Landroid/content/Context;ZZLjava/lang/Boolean;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-direct {p3, v0, p0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;-><init>(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V

    .line 47
    .line 48
    .line 49
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 50
    .line 51
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 52
    .line 53
    const v0, 0x7f0d023e

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lq8/t4;

    .line 62
    .line 63
    iget-object p2, p1, Lq8/t4;->Z:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 64
    .line 65
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->recyclerView:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 66
    .line 67
    const/4 p3, 0x0

    .line 68
    if-eqz p2, :cond_3

    .line 69
    .line 70
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    invoke-direct {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    const-wide/16 v2, 0x0

    .line 87
    .line 88
    const-string v0, "intent_key_edit_playlist_item_id"

    .line 89
    .line 90
    if-eqz p2, :cond_0

    .line 91
    .line 92
    invoke-virtual {p2, v0, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 93
    .line 94
    .line 95
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-eqz p2, :cond_1

    .line 100
    .line 101
    invoke-virtual {p2, v0, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v2

    .line 105
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    goto :goto_0

    .line 110
    :cond_1
    move-object p2, p3

    .line 111
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->pid:Ljava/lang/Long;

    .line 112
    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-eqz p2, :cond_2

    .line 118
    .line 119
    const-string p3, "launchMode"

    .line 120
    .line 121
    invoke-virtual {p2, p3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object p3

    .line 129
    :cond_2
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->launchMode:Ljava/lang/Integer;

    .line 130
    .line 131
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 132
    .line 133
    const-string p1, "getRoot(...)"

    .line 134
    .line 135
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-object p0

    .line 139
    :cond_3
    const-string p0, "recyclerView"

    .line 140
    .line 141
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p3
.end method

.method public onDestroyActionMode()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Collection;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshData()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->stopActionMode()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->cleanup()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->cancelPendingModelBuild()V

    .line 20
    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->playlistPageController:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 24
    .line 25
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 26
    .line 27
    .line 28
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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "input_method"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const v1, 0x7f0a0772

    .line 40
    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    if-ne v0, v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v1, 0x0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    invoke-interface {v0}, LJ9/a;->y()LJ9/a$c;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    move-object v0, v1

    .line 73
    :goto_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-eqz p1, :cond_1

    .line 98
    .line 99
    invoke-interface {p1}, LJ9/a;->y()LJ9/a$c;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    :cond_1
    sget-object p1, LJ9/a$c;->SAVING:LJ9/a$c;

    .line 104
    .line 105
    if-eq v1, p1, :cond_2

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->savePlaylist()V

    .line 108
    .line 109
    .line 110
    :cond_2
    return v3

    .line 111
    :cond_3
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    const v1, 0x102002c

    .line 116
    .line 117
    .line 118
    if-eq v0, v1, :cond_5

    .line 119
    .line 120
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    const v1, 0x7f0a066a

    .line 125
    .line 126
    .line 127
    if-ne v0, v1, :cond_4

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    return p0

    .line 135
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->launchMode:Ljava/lang/Integer;

    .line 136
    .line 137
    if-nez p1, :cond_6

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    const/4 v0, 0x2

    .line 145
    if-ne p1, v0, :cond_7

    .line 146
    .line 147
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    const v0, 0x7f0a0080

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0, v2}, LO4/w;->g(IZ)V

    .line 155
    .line 156
    .line 157
    :cond_7
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->onBackPressed()Z

    .line 158
    .line 159
    .line 160
    return v3
.end method

.method public onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 3

    .line 1
    const-string v0, "svPlaylistSessionEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->PROCESSING_COMPLETE:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 7
    .line 8
    iget-object v1, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 9
    .line 10
    if-eq v1, v0, :cond_1

    .line 11
    .line 12
    sget-object v2, Lcom/apple/android/medialibrary/playlist/events/f$a;->ITEMS_PROCESSED:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshData()V

    .line 26
    .line 27
    .line 28
    if-ne v1, v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public openKeyboardForTitle(Landroid/view/View;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v0, p0, Landroidx/fragment/app/DialogFragment;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    check-cast p0, Landroidx/fragment/app/DialogFragment;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    instance-of v0, p1, Lcom/apple/android/music/common/views/CustomEditText;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lx2/v;

    .line 40
    .line 41
    invoke-direct {v0, p1}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    const/16 v2, 0x23

    .line 47
    .line 48
    if-lt v1, v2, :cond_0

    .line 49
    .line 50
    new-instance v1, Lx2/W$c;

    .line 51
    .line 52
    invoke-direct {v1, p0, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance v1, Lx2/W$a;

    .line 57
    .line 58
    invoke-direct {v1, p0, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    iget-object p0, v1, Lx2/W$a;->b:Lx2/v;

    .line 62
    .line 63
    iget-object p0, p0, Lx2/v;->a:Lx2/v$b;

    .line 64
    .line 65
    invoke-virtual {p0}, Lx2/v$b;->b()V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x0

    .line 69
    iget-object v0, v1, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 70
    .line 71
    invoke-interface {v0, p0}, Landroid/view/WindowInsetsController;->show(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 75
    .line 76
    .line 77
    :cond_1
    return-void
.end method

.method public refreshViews()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->refreshData()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setCroppedImage(Landroid/net/Uri;)V
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->updatePlaylistWithCroppedImage(Landroid/net/Uri;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setOnCustomImageClick()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->imageSelector:LSb/m1;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1, v0}, LSb/m1;->a(LSb/m1;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final setPid(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->pid:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setUserChangedPlaylistVisibility(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserInputOnPlaylistVisibility(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public startActionMode()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyActionModeActive(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->stopActionMode()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const v3, 0x7f120023

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v1, "getQuantityString(...)"

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->setActionModeTitle(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public startAddMusicMode()V
    .locals 8

    .line 1
    const/16 v0, 0x3d

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 7
    .line 8
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$k;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$k;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$l;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$l;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$m;

    .line 25
    .line 26
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment$m;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->startAddMusicMode$lambda$9(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/common/ActivityViewModel;->initializeSubsessionTrackCount()V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAddMusicMode(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    new-instance v1, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {v1, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    move-object v4, v1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 58
    .line 59
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :goto_1
    const-string v0, "intent_key_is_dialog_flow_origin"

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPersistentId()J

    .line 74
    .line 75
    .line 76
    move-result-wide v2

    .line 77
    const-string v0, "intent_key_edit_playlist_item_id"

    .line 78
    .line 79
    invoke-virtual {v4, v0, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    const-string v2, "intent_key_edit_playlist_item"

    .line 93
    .line 94
    const/4 v3, 0x0

    .line 95
    invoke-virtual {v0, v3, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v4, v2, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 100
    .line 101
    .line 102
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 103
    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    move-object v3, v0

    .line 107
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 108
    .line 109
    :cond_1
    if-eqz v3, :cond_2

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    :cond_2
    const-string v0, "intent_key_is_editing_collaboration_playlist"

    .line 116
    .line 117
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 118
    .line 119
    .line 120
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const-string v1, "intent_key_playlist_track_count"

    .line 135
    .line 136
    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 137
    .line 138
    .line 139
    :cond_4
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const/4 v5, 0x0

    .line 144
    const/4 v6, 0x0

    .line 145
    const v3, 0x7f0a0057

    .line 146
    .line 147
    .line 148
    const/16 v7, 0xc

    .line 149
    .line 150
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public stopActionMode()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyActionModeActive(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public titleWasChanged(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->getVm()Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->saveTitleToPlaylistSession(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    instance-of p1, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/4 p0, 0x0

    .line 36
    :goto_1
    if-eqz p0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionEnabled(Z)V

    .line 45
    .line 46
    .line 47
    :cond_3
    return-void
.end method

.method public updatePlaylistArtwork()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->imageSelector:LSb/m1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const v1, 0x7f14090d

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-static {v0, p0, v1}, LSb/m1;->a(LSb/m1;Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
