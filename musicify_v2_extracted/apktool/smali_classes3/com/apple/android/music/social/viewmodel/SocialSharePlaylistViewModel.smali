.class public final Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;
.super Lcom/apple/android/music/social/viewmodel/SocialViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J$\u0010\r\u001a\u00020\u000c2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000c2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0016R#\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u00110\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR,\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00080\u001c0\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0019R \u0010\u001e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u001c0\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0019R\"\u0010\u001f\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0019R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010\"R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R)\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00080\u001c0,8F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010.R\u001d\u00101\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u001c0,8F\u00a2\u0006\u0006\u001a\u0004\u00080\u0010.R\u001f\u00103\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0,8F\u00a2\u0006\u0006\u001a\u0004\u00082\u0010.\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;",
        "Lcom/apple/android/music/social/viewmodel/SocialViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "items",
        "",
        "assignLibraryIds",
        "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadPlaylists",
        "()V",
        "",
        "playlistIds",
        "postPlaylists",
        "(Ljava/util/Set;)V",
        "fetchProfileId",
        "Landroidx/lifecycle/SavedStateHandle;",
        "Landroidx/lifecycle/MutableLiveData;",
        "selectedPlaylistIds",
        "Landroidx/lifecycle/MutableLiveData;",
        "getSelectedPlaylistIds",
        "()Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "_playlistsResult",
        "_postPlaylistsResult",
        "_profileIdResult",
        "LNj/D;",
        "loadPlaylistsErrorHandler",
        "LNj/D;",
        "postPlaylistsErrorHandler",
        "profileIdErrorHandler",
        "",
        "value",
        "getSelectionSeeded",
        "()Z",
        "setSelectionSeeded",
        "(Z)V",
        "selectionSeeded",
        "Landroidx/lifecycle/H;",
        "getPlaylistsResult",
        "()Landroidx/lifecycle/H;",
        "playlistsResult",
        "getPostPlaylistsResult",
        "postPlaylistsResult",
        "getProfileIdResult",
        "profileIdResult",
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

.field public static final Companion:Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$a;

.field private static final KEY_SELECTED_IDS:Ljava/lang/String; = "sharePlaylist.selectedIds"

.field private static final KEY_SELECTION_SEEDED:Ljava/lang/String; = "sharePlaylist.selectionSeeded"


# instance fields
.field private final _playlistsResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private final _postPlaylistsResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _profileIdResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final loadPlaylistsErrorHandler:LNj/D;

.field private final postPlaylistsErrorHandler:LNj/D;

.field private final profileIdErrorHandler:LNj/D;

.field private final savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

.field private final selectedPlaylistIds:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->Companion:Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialViewModel;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 15
    .line 16
    sget-object p1, Lbi/z;->a:Lbi/z;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    const-string v1, "sharePlaylist.selectedIds"

    .line 20
    .line 21
    invoke-virtual {p2, v1, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->b(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->selectedPlaylistIds:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_playlistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_postPlaylistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_profileIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$i;

    .line 49
    .line 50
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$i;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->loadPlaylistsErrorHandler:LNj/D;

    .line 54
    .line 55
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$j;

    .line 56
    .line 57
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$j;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->postPlaylistsErrorHandler:LNj/D;

    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$k;

    .line 63
    .line 64
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$k;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->profileIdErrorHandler:LNj/D;

    .line 68
    .line 69
    return-void
.end method

.method public static synthetic a()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->assignLibraryIds$lambda$3()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$assignLibraryIds(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->assignLibraryIds(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_playlistsResult$p(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_playlistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_postPlaylistsResult$p(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_postPlaylistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_profileIdResult$p(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_profileIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method private final assignLibraryIds(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->e:I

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
    iput v1, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->e:I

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
    iget-object p0, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->b:Ljava/util/Map;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Ljava/util/Map;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->a:Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-nez p2, :cond_3

    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_3
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-nez p2, :cond_4

    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_4
    :try_start_1
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Ljava/util/Collection;

    .line 83
    .line 84
    invoke-static {p2}, LF9/o;->o(Ljava/util/Collection;)Lzh/m;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iput-object p0, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->a:Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 89
    .line 90
    move-object v2, p1

    .line 91
    check-cast v2, Ljava/util/Map;

    .line 92
    .line 93
    iput-object v2, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->b:Ljava/util/Map;

    .line 94
    .line 95
    iput v3, v0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$b;->e:I

    .line 96
    .line 97
    new-instance v2, LNj/l;

    .line 98
    .line 99
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {v2, v3, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, LNj/l;->s()V

    .line 107
    .line 108
    .line 109
    new-instance v0, Llh/f;

    .line 110
    .line 111
    invoke-direct {v0, v2}, Llh/f;-><init>(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v0}, Lzh/m;->b(Lzh/o;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, LNj/l;->r()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    if-ne p2, v1, :cond_5

    .line 122
    .line 123
    return-object v1

    .line 124
    :cond_5
    :goto_1
    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    .line 125
    .line 126
    if-nez p2, :cond_6

    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_6
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    const/4 v1, 0x0

    .line 136
    :goto_2
    if-ge v1, v0, :cond_c

    .line 137
    .line 138
    invoke-virtual {p2, v1}, Lcom/apple/android/medialibrary/results/l;->a(I)LB6/f;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    instance-of v3, v2, LB6/k;

    .line 143
    .line 144
    const/4 v4, 0x0

    .line 145
    if-eqz v3, :cond_7

    .line 146
    .line 147
    check-cast v2, LB6/k;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_7
    move-object v2, v4

    .line 151
    :goto_3
    if-nez v2, :cond_8

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_8
    iget-object v3, v2, LB6/k;->m:Ljava/lang/String;

    .line 155
    .line 156
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    instance-of v5, v3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 161
    .line 162
    if-eqz v5, :cond_9

    .line 163
    .line 164
    check-cast v3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_9
    move-object v3, v4

    .line 168
    :goto_4
    if-nez v3, :cond_a

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_a
    invoke-static {v3, v2}, LF9/o;->b(Lcom/apple/android/music/model/PlaylistCollectionItem;LB6/k;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isHasCloudArtwork()Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-nez v2, :cond_b

    .line 179
    .line 180
    invoke-virtual {v3, v4}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    :cond_b
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_c
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 187
    .line 188
    .line 189
    goto :goto_6

    .line 190
    :catch_0
    new-instance p1, LSa/h;

    .line 191
    .line 192
    const/4 p2, 0x6

    .line 193
    invoke-direct {p1, p2}, LSa/h;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 197
    .line 198
    .line 199
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0
.end method

.method private static final assignLibraryIds$lambda$3()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Error assigning library IDs to playlists"

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final fetchProfileId()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_profileIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v1

    .line 16
    :goto_0
    sget-object v2, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 17
    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->profileIdErrorHandler:LNj/D;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$c;

    .line 36
    .line 37
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$c;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x2

    .line 41
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final getPlaylistsResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_playlistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPostPlaylistsResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_postPlaylistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProfileIdResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_profileIdResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedPlaylistIds()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->selectedPlaylistIds:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectionSeeded()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "sharePlaylist.selectionSeeded"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final loadPlaylists()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_playlistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v1

    .line 16
    :goto_0
    sget-object v2, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 17
    .line 18
    if-ne v0, v2, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->loadPlaylistsErrorHandler:LNj/D;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$d;

    .line 36
    .line 37
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$d;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x2

    .line 41
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final postPlaylists(Ljava/util/Set;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "playlistIds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->_postPlaylistsResult:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    sget-object v2, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 22
    .line 23
    if-ne v0, v2, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 31
    .line 32
    sget-object v2, LXj/b;->b:LXj/b;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->postPlaylistsErrorHandler:LNj/D;

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$f;

    .line 41
    .line 42
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel$f;-><init>(Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x2

    .line 46
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final setSelectionSeeded(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "sharePlaylist.selectionSeeded"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
