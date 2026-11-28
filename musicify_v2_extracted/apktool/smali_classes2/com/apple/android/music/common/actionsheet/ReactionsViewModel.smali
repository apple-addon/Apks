.class public final Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0011\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0015\u001a\u00020\u00142\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J!\u0010&\u001a\u00020\u00112\u0008\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010)\u001a\u00020\u00112\u0008\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008+\u0010\u001fJ\'\u0010/\u001a\u00020\u0011\"\u0004\u0008\u0000\u0010,*\u0008\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010.\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008/\u00100R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R>\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000c0=j\u0008\u0012\u0004\u0012\u00020\u000c`>0<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR(\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010\u000e\"\u0004\u0008H\u0010IR$\u0010J\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR$\u0010P\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010K\u001a\u0004\u0008Q\u0010M\"\u0004\u0008R\u0010OR$\u0010S\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010K\u001a\u0004\u0008T\u0010M\"\u0004\u0008U\u0010OR\"\u0010V\u001a\u0002038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u00105\u001a\u0004\u0008W\u00107\"\u0004\u0008X\u00109R\u001d\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\u00140-8\u0006\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008[\u0010\\R\u001d\u0010^\u001a\u0008\u0012\u0004\u0012\u00020\u00080]8\u0006\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010aR\u001f\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0-8\u0006\u00a2\u0006\u000c\n\u0004\u0008b\u0010Z\u001a\u0004\u0008c\u0010\\R#\u0010d\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000f0\u00160-8\u0006\u00a2\u0006\u000c\n\u0004\u0008d\u0010Z\u001a\u0004\u0008e\u0010\\\u00a8\u0006h"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroid/os/Bundle;",
        "arguments",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)Z",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getAllReactions",
        "()Ljava/util/List;",
        "",
        "emoji",
        "",
        "updateReaction",
        "(Ljava/lang/String;)V",
        "",
        "num",
        "",
        "getMostRecentReactions",
        "(ILjava/lang/String;)Ljava/util/List;",
        "Landroidx/fragment/app/G;",
        "fm",
        "Lcom/apple/android/music/common/views/EmojiKeyboard;",
        "showEmojiKeyboard",
        "(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;",
        "resetCurrentData",
        "()V",
        "",
        "reactions",
        "populateReactionToCollaborators",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "reactionString",
        "reactionEntity",
        "addToReactionMap",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "newEmoji",
        "updateReactionLocally",
        "clearCurrentReaction",
        "queryReactionsForTrack",
        "T",
        "Landroidx/lifecycle/H;",
        "value",
        "post",
        "(Landroidx/lifecycle/H;Ljava/lang/Object;)V",
        "mediaEntityReactionsList",
        "[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "trackPlaylistItemPid",
        "J",
        "getTrackPlaylistItemPid",
        "()J",
        "setTrackPlaylistItemPid",
        "(J)V",
        "currentUserProfileId",
        "Ljava/lang/String;",
        "",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "reactionToListMap",
        "Ljava/util/Map;",
        "getReactionToListMap",
        "()Ljava/util/Map;",
        "setReactionToListMap",
        "(Ljava/util/Map;)V",
        "reactionList",
        "Ljava/util/List;",
        "getReactionList",
        "setReactionList",
        "(Ljava/util/List;)V",
        "latestReaction",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getLatestReaction",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setLatestReaction",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "currentUsersReaction",
        "getCurrentUsersReaction",
        "setCurrentUsersReaction",
        "track",
        "getTrack",
        "setTrack",
        "playlistPersistentId",
        "getPlaylistPersistentId",
        "setPlaylistPersistentId",
        "collabPageLiveData",
        "Landroidx/lifecycle/H;",
        "getCollabPageLiveData",
        "()Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "showEmojiBarLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getShowEmojiBarLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "currentUsersReactionLiveData",
        "getCurrentUsersReactionLiveData",
        "mostRecentReactionsListLiveData",
        "getMostRecentReactionsListLiveData",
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

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$a;

.field public static final NUM_REACTIONS_TO_ANIMATE:I = 0x3

.field public static final REFRESH_DATA:I = 0x8

.field private static final TAG:Ljava/lang/String; = "ReactionsViewModel"


# instance fields
.field private final collabPageLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private currentUserProfileId:Ljava/lang/String;

.field private currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final currentUsersReactionLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private mediaEntityReactionsList:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final mostRecentReactionsListLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private playlistPersistentId:J

.field private reactionList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private reactionToListMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final showEmojiBarLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private trackPlaylistItemPid:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$a;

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
    const-wide/16 v0, -0x1

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 12
    .line 13
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 19
    .line 20
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 26
    .line 27
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->collabPageLiveData:Landroidx/lifecycle/H;

    .line 33
    .line 34
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 35
    .line 36
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->showEmojiBarLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 40
    .line 41
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReactionLiveData:Landroidx/lifecycle/H;

    .line 47
    .line 48
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mostRecentReactionsListLiveData:Landroidx/lifecycle/H;

    .line 54
    .line 55
    return-void
.end method

.method public static final synthetic access$getCurrentUserProfileId$p(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUserProfileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$populateReactionToCollaborators(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->populateReactionToCollaborators([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$queryReactionsForTrack(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->queryReactionsForTrack()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final addToReactionMap(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    move-object v0, p2

    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Reaction;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 39
    .line 40
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    move-object v2, p2

    .line 44
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Reaction;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    new-array v3, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    aput-object v2, v3, v4

    .line 51
    .line 52
    invoke-static {v3}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    move-object p1, p2

    .line 63
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Reaction;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes"

    .line 70
    .line 71
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPersonCloudIdentifier()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_2

    .line 81
    .line 82
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUserProfileId:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_2

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    :cond_2
    return-void
.end method

.method private final clearCurrentReaction()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0, v2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    return-void
.end method

.method public static synthetic getMostRecentReactions$default(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;ILjava/lang/String;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final populateReactionToCollaborators([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 7
    .line 8
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    array-length v2, p1

    .line 20
    move v3, v0

    .line 21
    :goto_0
    if-ge v3, v2, :cond_1

    .line 22
    .line 23
    aget-object v4, p1, v3

    .line 24
    .line 25
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    move-object v5, v1

    .line 37
    :goto_1
    invoke-direct {p0, v5, v4}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->addToReactionMap(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-static {v0, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move-object v0, v1

    .line 53
    :goto_2
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReactionLiveData:Landroidx/lifecycle/H;

    .line 56
    .line 57
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    const-string v2, "reactions"

    .line 79
    .line 80
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 85
    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Association;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mediaEntityReactionsList:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mostRecentReactionsListLiveData:Landroidx/lifecycle/H;

    .line 94
    .line 95
    const/4 v0, 0x3

    .line 96
    const/4 v2, 0x2

    .line 97
    invoke-static {p0, v0, v1, v2, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions$default(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;ILjava/lang/String;ILjava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->collabPageLiveData:Landroidx/lifecycle/H;

    .line 105
    .line 106
    const/16 v0, 0x8

    .line 107
    .line 108
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method private final post(Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    instance-of p0, p1, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method private final queryReactionsForTrack()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainerItem:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 9
    .line 10
    sget-object v2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 11
    .line 12
    iget-wide v3, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 13
    .line 14
    new-instance v5, LM6/d;

    .line 15
    .line 16
    invoke-direct {v5, v1, v2, v3, v4}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 24
    .line 25
    sget-object v2, LXj/b;->b:LXj/b;

    .line 26
    .line 27
    sget-object v3, LNj/D$a;->a:LNj/D$a;

    .line 28
    .line 29
    new-instance v4, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$b;

    .line 30
    .line 31
    invoke-direct {v4, v3}, Lei/a;-><init>(Lei/e$b;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-direct {v3, v0, v5, p0, v4}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x2

    .line 45
    invoke-static {v1, v2, v4, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private final resetCurrentData()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mediaEntityReactionsList:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    const-wide/16 v1, -0x1

    .line 14
    .line 15
    iput-wide v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 16
    .line 17
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    const-wide/16 v0, 0x0

    .line 29
    .line 30
    iput-wide v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->playlistPersistentId:J

    .line 31
    .line 32
    return-void
.end method

.method private final updateReactionLocally(Ljava/lang/String;)V
    .locals 195

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v2, v3

    .line 22
    :goto_0
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 25
    .line 26
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Ljava/util/ArrayList;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    invoke-static {v4, v5}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const/4 v6, 0x1

    .line 41
    if-ne v5, v6, :cond_1

    .line 42
    .line 43
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    invoke-static {v4}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-interface {v6, v5}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_1

    .line 60
    .line 61
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 62
    .line 63
    invoke-interface {v4, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v4, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_1
    if-nez v1, :cond_2

    .line 72
    .line 73
    invoke-direct {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->clearCurrentReaction()V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReactionLiveData:Landroidx/lifecycle/H;

    .line 77
    .line 78
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    if-nez v2, :cond_5

    .line 87
    .line 88
    new-instance v2, Lcom/apple/android/music/model/Reaction;

    .line 89
    .line 90
    invoke-direct {v2}, Lcom/apple/android/music/model/Reaction;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lcom/apple/android/music/model/Reaction;->setReaction(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    move-object v4, v3

    .line 113
    :goto_1
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/Reaction;->setPersonName(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 117
    .line 118
    .line 119
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    if-eqz v4, :cond_4

    .line 124
    .line 125
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    move-object v4, v3

    .line 131
    :goto_2
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/Reaction;->setPersonCloudIdentifier(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v4, Lcom/apple/android/music/mediaapi/models/Reaction;

    .line 135
    .line 136
    invoke-direct {v4, v2}, Lcom/apple/android/music/mediaapi/models/Reaction;-><init>(Lcom/apple/android/music/model/Reaction;)V

    .line 137
    .line 138
    .line 139
    move-object v2, v4

    .line 140
    :cond_5
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 141
    .line 142
    if-eqz v4, :cond_6

    .line 143
    .line 144
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    :cond_6
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 154
    .line 155
    if-eqz v4, :cond_8

    .line 156
    .line 157
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    if-eqz v5, :cond_7

    .line 162
    .line 163
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    :cond_7
    move-object v5, v3

    .line 168
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 169
    .line 170
    const/16 v189, -0x1

    .line 171
    .line 172
    const v190, -0x20001

    .line 173
    .line 174
    .line 175
    const v191, 0xffffff

    .line 176
    .line 177
    .line 178
    const/16 v192, 0x0

    .line 179
    .line 180
    move-object v3, v2

    .line 181
    const/4 v2, 0x0

    .line 182
    move-object v6, v3

    .line 183
    const/4 v3, 0x0

    .line 184
    move-object v7, v4

    .line 185
    const/4 v4, 0x0

    .line 186
    move-object v8, v6

    .line 187
    const/4 v6, 0x0

    .line 188
    move-object v9, v7

    .line 189
    const/4 v7, 0x0

    .line 190
    move-object v10, v8

    .line 191
    const/4 v8, 0x0

    .line 192
    move-object v11, v9

    .line 193
    const/4 v9, 0x0

    .line 194
    move-object v12, v10

    .line 195
    const/4 v10, 0x0

    .line 196
    move-object v13, v11

    .line 197
    const/4 v11, 0x0

    .line 198
    move-object v14, v12

    .line 199
    const/4 v12, 0x0

    .line 200
    move-object v15, v13

    .line 201
    const/4 v13, 0x0

    .line 202
    move-object/from16 v16, v14

    .line 203
    .line 204
    const/4 v14, 0x0

    .line 205
    move-object/from16 v17, v15

    .line 206
    .line 207
    const/4 v15, 0x0

    .line 208
    move-object/from16 v18, v16

    .line 209
    .line 210
    const/16 v16, 0x0

    .line 211
    .line 212
    move-object/from16 v19, v17

    .line 213
    .line 214
    const/16 v17, 0x0

    .line 215
    .line 216
    move-object/from16 v20, v18

    .line 217
    .line 218
    const/16 v18, 0x0

    .line 219
    .line 220
    move-object/from16 v21, v19

    .line 221
    .line 222
    const/16 v19, 0x0

    .line 223
    .line 224
    move-object/from16 v22, v20

    .line 225
    .line 226
    const/16 v20, 0x0

    .line 227
    .line 228
    move-object/from16 v23, v21

    .line 229
    .line 230
    const/16 v21, 0x0

    .line 231
    .line 232
    move-object/from16 v24, v22

    .line 233
    .line 234
    const/16 v22, 0x0

    .line 235
    .line 236
    move-object/from16 v25, v23

    .line 237
    .line 238
    const/16 v23, 0x0

    .line 239
    .line 240
    move-object/from16 v26, v24

    .line 241
    .line 242
    const/16 v24, 0x0

    .line 243
    .line 244
    move-object/from16 v27, v25

    .line 245
    .line 246
    const/16 v25, 0x0

    .line 247
    .line 248
    move-object/from16 v28, v26

    .line 249
    .line 250
    const/16 v26, 0x0

    .line 251
    .line 252
    move-object/from16 v29, v27

    .line 253
    .line 254
    const/16 v27, 0x0

    .line 255
    .line 256
    move-object/from16 v30, v28

    .line 257
    .line 258
    const/16 v28, 0x0

    .line 259
    .line 260
    move-object/from16 v31, v29

    .line 261
    .line 262
    const/16 v29, 0x0

    .line 263
    .line 264
    move-object/from16 v32, v30

    .line 265
    .line 266
    const/16 v30, 0x0

    .line 267
    .line 268
    move-object/from16 v33, v31

    .line 269
    .line 270
    const/16 v31, 0x0

    .line 271
    .line 272
    move-object/from16 v34, v32

    .line 273
    .line 274
    const/16 v32, 0x0

    .line 275
    .line 276
    move-object/from16 v35, v33

    .line 277
    .line 278
    const/16 v33, 0x0

    .line 279
    .line 280
    move-object/from16 v36, v34

    .line 281
    .line 282
    const/16 v34, 0x0

    .line 283
    .line 284
    move-object/from16 v37, v35

    .line 285
    .line 286
    const/16 v35, 0x0

    .line 287
    .line 288
    move-object/from16 v38, v36

    .line 289
    .line 290
    const/16 v36, 0x0

    .line 291
    .line 292
    move-object/from16 v39, v37

    .line 293
    .line 294
    const/16 v37, 0x0

    .line 295
    .line 296
    move-object/from16 v40, v38

    .line 297
    .line 298
    const/16 v38, 0x0

    .line 299
    .line 300
    move-object/from16 v41, v39

    .line 301
    .line 302
    const/16 v39, 0x0

    .line 303
    .line 304
    move-object/from16 v42, v40

    .line 305
    .line 306
    const/16 v40, 0x0

    .line 307
    .line 308
    move-object/from16 v43, v41

    .line 309
    .line 310
    const/16 v41, 0x0

    .line 311
    .line 312
    move-object/from16 v44, v42

    .line 313
    .line 314
    const/16 v42, 0x0

    .line 315
    .line 316
    move-object/from16 v45, v43

    .line 317
    .line 318
    const/16 v43, 0x0

    .line 319
    .line 320
    move-object/from16 v46, v44

    .line 321
    .line 322
    const/16 v44, 0x0

    .line 323
    .line 324
    move-object/from16 v47, v45

    .line 325
    .line 326
    const/16 v45, 0x0

    .line 327
    .line 328
    move-object/from16 v48, v46

    .line 329
    .line 330
    const/16 v46, 0x0

    .line 331
    .line 332
    move-object/from16 v49, v47

    .line 333
    .line 334
    const/16 v47, 0x0

    .line 335
    .line 336
    move-object/from16 v50, v48

    .line 337
    .line 338
    const/16 v48, 0x0

    .line 339
    .line 340
    move-object/from16 v51, v49

    .line 341
    .line 342
    const/16 v49, 0x0

    .line 343
    .line 344
    move-object/from16 v52, v50

    .line 345
    .line 346
    const/16 v50, 0x0

    .line 347
    .line 348
    move-object/from16 v53, v51

    .line 349
    .line 350
    const/16 v51, 0x0

    .line 351
    .line 352
    move-object/from16 v54, v52

    .line 353
    .line 354
    const/16 v52, 0x0

    .line 355
    .line 356
    move-object/from16 v55, v53

    .line 357
    .line 358
    const/16 v53, 0x0

    .line 359
    .line 360
    move-object/from16 v56, v54

    .line 361
    .line 362
    const/16 v54, 0x0

    .line 363
    .line 364
    move-object/from16 v57, v55

    .line 365
    .line 366
    const/16 v55, 0x0

    .line 367
    .line 368
    move-object/from16 v58, v56

    .line 369
    .line 370
    const/16 v56, 0x0

    .line 371
    .line 372
    move-object/from16 v59, v57

    .line 373
    .line 374
    const/16 v57, 0x0

    .line 375
    .line 376
    move-object/from16 v60, v58

    .line 377
    .line 378
    const/16 v58, 0x0

    .line 379
    .line 380
    move-object/from16 v61, v59

    .line 381
    .line 382
    const/16 v59, 0x0

    .line 383
    .line 384
    move-object/from16 v62, v60

    .line 385
    .line 386
    const/16 v60, 0x0

    .line 387
    .line 388
    move-object/from16 v63, v61

    .line 389
    .line 390
    const/16 v61, 0x0

    .line 391
    .line 392
    move-object/from16 v64, v62

    .line 393
    .line 394
    const/16 v62, 0x0

    .line 395
    .line 396
    move-object/from16 v65, v63

    .line 397
    .line 398
    const/16 v63, 0x0

    .line 399
    .line 400
    move-object/from16 v66, v64

    .line 401
    .line 402
    const/16 v64, 0x0

    .line 403
    .line 404
    move-object/from16 v67, v65

    .line 405
    .line 406
    const/16 v65, 0x0

    .line 407
    .line 408
    move-object/from16 v68, v66

    .line 409
    .line 410
    const/16 v66, 0x0

    .line 411
    .line 412
    move-object/from16 v69, v67

    .line 413
    .line 414
    const/16 v67, 0x0

    .line 415
    .line 416
    move-object/from16 v70, v68

    .line 417
    .line 418
    const/16 v68, 0x0

    .line 419
    .line 420
    move-object/from16 v71, v69

    .line 421
    .line 422
    const/16 v69, 0x0

    .line 423
    .line 424
    move-object/from16 v72, v70

    .line 425
    .line 426
    const/16 v70, 0x0

    .line 427
    .line 428
    move-object/from16 v73, v71

    .line 429
    .line 430
    const/16 v71, 0x0

    .line 431
    .line 432
    move-object/from16 v74, v72

    .line 433
    .line 434
    const/16 v72, 0x0

    .line 435
    .line 436
    move-object/from16 v75, v73

    .line 437
    .line 438
    const/16 v73, 0x0

    .line 439
    .line 440
    move-object/from16 v76, v74

    .line 441
    .line 442
    const/16 v74, 0x0

    .line 443
    .line 444
    move-object/from16 v77, v75

    .line 445
    .line 446
    const/16 v75, 0x0

    .line 447
    .line 448
    move-object/from16 v78, v76

    .line 449
    .line 450
    const/16 v76, 0x0

    .line 451
    .line 452
    move-object/from16 v79, v77

    .line 453
    .line 454
    const/16 v77, 0x0

    .line 455
    .line 456
    move-object/from16 v80, v78

    .line 457
    .line 458
    const/16 v78, 0x0

    .line 459
    .line 460
    move-object/from16 v81, v79

    .line 461
    .line 462
    const/16 v79, 0x0

    .line 463
    .line 464
    move-object/from16 v82, v80

    .line 465
    .line 466
    const/16 v80, 0x0

    .line 467
    .line 468
    move-object/from16 v83, v81

    .line 469
    .line 470
    const/16 v81, 0x0

    .line 471
    .line 472
    move-object/from16 v84, v82

    .line 473
    .line 474
    const/16 v82, 0x0

    .line 475
    .line 476
    move-object/from16 v85, v83

    .line 477
    .line 478
    const/16 v83, 0x0

    .line 479
    .line 480
    move-object/from16 v86, v84

    .line 481
    .line 482
    const/16 v84, 0x0

    .line 483
    .line 484
    move-object/from16 v87, v85

    .line 485
    .line 486
    const/16 v85, 0x0

    .line 487
    .line 488
    move-object/from16 v88, v86

    .line 489
    .line 490
    const/16 v86, 0x0

    .line 491
    .line 492
    move-object/from16 v89, v87

    .line 493
    .line 494
    const/16 v87, 0x0

    .line 495
    .line 496
    move-object/from16 v90, v88

    .line 497
    .line 498
    const/16 v88, 0x0

    .line 499
    .line 500
    move-object/from16 v91, v89

    .line 501
    .line 502
    const/16 v89, 0x0

    .line 503
    .line 504
    move-object/from16 v92, v90

    .line 505
    .line 506
    const/16 v90, 0x0

    .line 507
    .line 508
    move-object/from16 v93, v91

    .line 509
    .line 510
    const/16 v91, 0x0

    .line 511
    .line 512
    move-object/from16 v94, v92

    .line 513
    .line 514
    const/16 v92, 0x0

    .line 515
    .line 516
    move-object/from16 v95, v93

    .line 517
    .line 518
    const/16 v93, 0x0

    .line 519
    .line 520
    move-object/from16 v96, v94

    .line 521
    .line 522
    const/16 v94, 0x0

    .line 523
    .line 524
    move-object/from16 v97, v95

    .line 525
    .line 526
    const/16 v95, 0x0

    .line 527
    .line 528
    move-object/from16 v98, v96

    .line 529
    .line 530
    const/16 v96, 0x0

    .line 531
    .line 532
    move-object/from16 v99, v97

    .line 533
    .line 534
    const/16 v97, 0x0

    .line 535
    .line 536
    move-object/from16 v100, v98

    .line 537
    .line 538
    const/16 v98, 0x0

    .line 539
    .line 540
    move-object/from16 v101, v99

    .line 541
    .line 542
    const/16 v99, 0x0

    .line 543
    .line 544
    move-object/from16 v102, v100

    .line 545
    .line 546
    const/16 v100, 0x0

    .line 547
    .line 548
    move-object/from16 v103, v101

    .line 549
    .line 550
    const/16 v101, 0x0

    .line 551
    .line 552
    move-object/from16 v104, v102

    .line 553
    .line 554
    const/16 v102, 0x0

    .line 555
    .line 556
    move-object/from16 v105, v103

    .line 557
    .line 558
    const/16 v103, 0x0

    .line 559
    .line 560
    move-object/from16 v106, v104

    .line 561
    .line 562
    const/16 v104, 0x0

    .line 563
    .line 564
    move-object/from16 v107, v105

    .line 565
    .line 566
    const/16 v105, 0x0

    .line 567
    .line 568
    move-object/from16 v108, v106

    .line 569
    .line 570
    const/16 v106, 0x0

    .line 571
    .line 572
    move-object/from16 v109, v107

    .line 573
    .line 574
    const/16 v107, 0x0

    .line 575
    .line 576
    move-object/from16 v110, v108

    .line 577
    .line 578
    const/16 v108, 0x0

    .line 579
    .line 580
    move-object/from16 v111, v109

    .line 581
    .line 582
    const/16 v109, 0x0

    .line 583
    .line 584
    move-object/from16 v112, v110

    .line 585
    .line 586
    const/16 v110, 0x0

    .line 587
    .line 588
    move-object/from16 v113, v111

    .line 589
    .line 590
    const/16 v111, 0x0

    .line 591
    .line 592
    move-object/from16 v114, v112

    .line 593
    .line 594
    const/16 v112, 0x0

    .line 595
    .line 596
    move-object/from16 v115, v113

    .line 597
    .line 598
    const/16 v113, 0x0

    .line 599
    .line 600
    move-object/from16 v116, v114

    .line 601
    .line 602
    const/16 v114, 0x0

    .line 603
    .line 604
    move-object/from16 v117, v115

    .line 605
    .line 606
    const/16 v115, 0x0

    .line 607
    .line 608
    move-object/from16 v118, v116

    .line 609
    .line 610
    const/16 v116, 0x0

    .line 611
    .line 612
    move-object/from16 v119, v117

    .line 613
    .line 614
    const/16 v117, 0x0

    .line 615
    .line 616
    move-object/from16 v120, v118

    .line 617
    .line 618
    const/16 v118, 0x0

    .line 619
    .line 620
    move-object/from16 v121, v119

    .line 621
    .line 622
    const/16 v119, 0x0

    .line 623
    .line 624
    move-object/from16 v122, v120

    .line 625
    .line 626
    const/16 v120, 0x0

    .line 627
    .line 628
    move-object/from16 v123, v121

    .line 629
    .line 630
    const/16 v121, 0x0

    .line 631
    .line 632
    move-object/from16 v124, v122

    .line 633
    .line 634
    const/16 v122, 0x0

    .line 635
    .line 636
    move-object/from16 v125, v123

    .line 637
    .line 638
    const/16 v123, 0x0

    .line 639
    .line 640
    move-object/from16 v126, v124

    .line 641
    .line 642
    const/16 v124, 0x0

    .line 643
    .line 644
    move-object/from16 v127, v125

    .line 645
    .line 646
    const/16 v125, 0x0

    .line 647
    .line 648
    move-object/from16 v128, v126

    .line 649
    .line 650
    const/16 v126, 0x0

    .line 651
    .line 652
    move-object/from16 v129, v127

    .line 653
    .line 654
    const/16 v127, 0x0

    .line 655
    .line 656
    move-object/from16 v130, v128

    .line 657
    .line 658
    const/16 v128, 0x0

    .line 659
    .line 660
    move-object/from16 v131, v129

    .line 661
    .line 662
    const/16 v129, 0x0

    .line 663
    .line 664
    move-object/from16 v132, v130

    .line 665
    .line 666
    const/16 v130, 0x0

    .line 667
    .line 668
    move-object/from16 v133, v131

    .line 669
    .line 670
    const/16 v131, 0x0

    .line 671
    .line 672
    move-object/from16 v134, v132

    .line 673
    .line 674
    const/16 v132, 0x0

    .line 675
    .line 676
    move-object/from16 v135, v133

    .line 677
    .line 678
    const/16 v133, 0x0

    .line 679
    .line 680
    move-object/from16 v136, v134

    .line 681
    .line 682
    const/16 v134, 0x0

    .line 683
    .line 684
    move-object/from16 v137, v135

    .line 685
    .line 686
    const/16 v135, 0x0

    .line 687
    .line 688
    move-object/from16 v138, v136

    .line 689
    .line 690
    const/16 v136, 0x0

    .line 691
    .line 692
    move-object/from16 v139, v137

    .line 693
    .line 694
    const/16 v137, 0x0

    .line 695
    .line 696
    move-object/from16 v140, v138

    .line 697
    .line 698
    const/16 v138, 0x0

    .line 699
    .line 700
    move-object/from16 v141, v139

    .line 701
    .line 702
    const/16 v139, 0x0

    .line 703
    .line 704
    move-object/from16 v142, v140

    .line 705
    .line 706
    const/16 v140, 0x0

    .line 707
    .line 708
    move-object/from16 v143, v141

    .line 709
    .line 710
    const/16 v141, 0x0

    .line 711
    .line 712
    move-object/from16 v144, v142

    .line 713
    .line 714
    const/16 v142, 0x0

    .line 715
    .line 716
    move-object/from16 v145, v143

    .line 717
    .line 718
    const/16 v143, 0x0

    .line 719
    .line 720
    move-object/from16 v146, v144

    .line 721
    .line 722
    const/16 v144, 0x0

    .line 723
    .line 724
    move-object/from16 v147, v145

    .line 725
    .line 726
    const/16 v145, 0x0

    .line 727
    .line 728
    move-object/from16 v148, v146

    .line 729
    .line 730
    const/16 v146, 0x0

    .line 731
    .line 732
    move-object/from16 v149, v148

    .line 733
    .line 734
    const/16 v148, 0x0

    .line 735
    .line 736
    move-object/from16 v150, v149

    .line 737
    .line 738
    const/16 v149, 0x0

    .line 739
    .line 740
    move-object/from16 v151, v150

    .line 741
    .line 742
    const/16 v150, 0x0

    .line 743
    .line 744
    move-object/from16 v152, v151

    .line 745
    .line 746
    const/16 v151, 0x0

    .line 747
    .line 748
    move-object/from16 v153, v152

    .line 749
    .line 750
    const/16 v152, 0x0

    .line 751
    .line 752
    move-object/from16 v154, v153

    .line 753
    .line 754
    const/16 v153, 0x0

    .line 755
    .line 756
    move-object/from16 v155, v154

    .line 757
    .line 758
    const/16 v154, 0x0

    .line 759
    .line 760
    move-object/from16 v156, v155

    .line 761
    .line 762
    const/16 v155, 0x0

    .line 763
    .line 764
    move-object/from16 v157, v156

    .line 765
    .line 766
    const/16 v156, 0x0

    .line 767
    .line 768
    move-object/from16 v158, v157

    .line 769
    .line 770
    const/16 v157, 0x0

    .line 771
    .line 772
    move-object/from16 v159, v158

    .line 773
    .line 774
    const/16 v158, 0x0

    .line 775
    .line 776
    move-object/from16 v160, v159

    .line 777
    .line 778
    const/16 v159, 0x0

    .line 779
    .line 780
    move-object/from16 v161, v160

    .line 781
    .line 782
    const/16 v160, 0x0

    .line 783
    .line 784
    move-object/from16 v162, v161

    .line 785
    .line 786
    const/16 v161, 0x0

    .line 787
    .line 788
    move-object/from16 v163, v162

    .line 789
    .line 790
    const/16 v162, 0x0

    .line 791
    .line 792
    move-object/from16 v164, v163

    .line 793
    .line 794
    const/16 v163, 0x0

    .line 795
    .line 796
    move-object/from16 v165, v164

    .line 797
    .line 798
    const/16 v164, 0x0

    .line 799
    .line 800
    move-object/from16 v166, v165

    .line 801
    .line 802
    const/16 v165, 0x0

    .line 803
    .line 804
    move-object/from16 v167, v166

    .line 805
    .line 806
    const/16 v166, 0x0

    .line 807
    .line 808
    move-object/from16 v168, v167

    .line 809
    .line 810
    const/16 v167, 0x0

    .line 811
    .line 812
    move-object/from16 v169, v168

    .line 813
    .line 814
    const/16 v168, 0x0

    .line 815
    .line 816
    move-object/from16 v170, v169

    .line 817
    .line 818
    const/16 v169, 0x0

    .line 819
    .line 820
    move-object/from16 v171, v170

    .line 821
    .line 822
    const/16 v170, 0x0

    .line 823
    .line 824
    move-object/from16 v172, v171

    .line 825
    .line 826
    const/16 v171, 0x0

    .line 827
    .line 828
    move-object/from16 v173, v172

    .line 829
    .line 830
    const/16 v172, 0x0

    .line 831
    .line 832
    move-object/from16 v174, v173

    .line 833
    .line 834
    const/16 v173, 0x0

    .line 835
    .line 836
    move-object/from16 v175, v174

    .line 837
    .line 838
    const/16 v174, 0x0

    .line 839
    .line 840
    move-object/from16 v176, v175

    .line 841
    .line 842
    const/16 v175, 0x0

    .line 843
    .line 844
    move-object/from16 v177, v176

    .line 845
    .line 846
    const/16 v176, 0x0

    .line 847
    .line 848
    move-object/from16 v178, v177

    .line 849
    .line 850
    const/16 v177, 0x0

    .line 851
    .line 852
    move-object/from16 v179, v178

    .line 853
    .line 854
    const/16 v178, 0x0

    .line 855
    .line 856
    move-object/from16 v180, v179

    .line 857
    .line 858
    const/16 v179, 0x0

    .line 859
    .line 860
    move-object/from16 v181, v180

    .line 861
    .line 862
    const/16 v180, 0x0

    .line 863
    .line 864
    move-object/from16 v182, v181

    .line 865
    .line 866
    const/16 v181, 0x0

    .line 867
    .line 868
    move-object/from16 v183, v182

    .line 869
    .line 870
    const/16 v182, 0x0

    .line 871
    .line 872
    move-object/from16 v184, v183

    .line 873
    .line 874
    const/16 v183, 0x0

    .line 875
    .line 876
    move-object/from16 v185, v184

    .line 877
    .line 878
    const/16 v184, 0x0

    .line 879
    .line 880
    move-object/from16 v186, v185

    .line 881
    .line 882
    const/16 v185, 0x0

    .line 883
    .line 884
    move-object/from16 v187, v186

    .line 885
    .line 886
    const/16 v186, -0x9

    .line 887
    .line 888
    move-object/from16 v188, v187

    .line 889
    .line 890
    const/16 v187, -0x1

    .line 891
    .line 892
    move-object/from16 v193, v188

    .line 893
    .line 894
    const/16 v188, -0x1

    .line 895
    .line 896
    move-object/from16 v0, v147

    .line 897
    .line 898
    move-object/from16 v194, v193

    .line 899
    .line 900
    move-object/from16 v147, p1

    .line 901
    .line 902
    invoke-direct/range {v1 .. v192}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Description;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/AirTime;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Display;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Link;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;[Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/apple/android/music/mediaapi/models/Link;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/Ticket;[Lcom/apple/android/music/mediaapi/models/DataProvider;Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lcom/apple/android/music/mediaapi/models/GeoLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;IIIIIILkotlin/jvm/internal/g;)V

    .line 903
    .line 904
    .line 905
    move-object v2, v1

    .line 906
    move-object/from16 v1, v147

    .line 907
    .line 908
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 909
    .line 910
    .line 911
    :goto_3
    move-object/from16 v0, p0

    .line 912
    .line 913
    goto :goto_4

    .line 914
    :cond_8
    move-object/from16 v194, v2

    .line 915
    .line 916
    goto :goto_3

    .line 917
    :goto_4
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 918
    .line 919
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 920
    .line 921
    move-object/from16 v3, v194

    .line 922
    .line 923
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->addToReactionMap(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 924
    .line 925
    .line 926
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mostRecentReactionsListLiveData:Landroidx/lifecycle/H;

    .line 927
    .line 928
    const/4 v3, 0x3

    .line 929
    invoke-virtual {v0, v3, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;

    .line 930
    .line 931
    .line 932
    move-result-object v1

    .line 933
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->post(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 934
    .line 935
    .line 936
    return-void
.end method


# virtual methods
.method public final getAllReactions()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mediaEntityReactionsList:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lla/f0;->d([Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const-string v0, "reactions"

    .line 27
    .line 28
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    invoke-static {p0}, Lla/f0;->d([Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    return-object p0
.end method

.method public final getCollabPageLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->collabPageLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentUsersReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentUsersReactionLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReactionLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLatestReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getAllReactions()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_4

    .line 16
    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/Iterable;

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object p2, v1

    .line 54
    :goto_1
    if-eqz p2, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    return-object v0
.end method

.method public final getMostRecentReactionsListLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->mostRecentReactionsListLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->playlistPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getReactionList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReactionToListMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowEmojiBarLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->showEmojiBarLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTrack()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTrackPlaylistItemPid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final parseArguments(Landroid/os/Bundle;)Z
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->resetCurrentData()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string v2, "medialibrary_pid"

    .line 9
    .line 10
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-wide v2, v0

    .line 16
    :goto_0
    iput-wide v2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->playlistPersistentId:J

    .line 17
    .line 18
    cmp-long v0, v2, v0

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v0, v2

    .line 42
    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUserProfileId:Ljava/lang/String;

    .line 43
    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    invoke-static {}, LC3/k;->e()V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    if-eqz p1, :cond_4

    .line 51
    .line 52
    const-string v0, "mediaentity_item"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    move-object v0, v2

    .line 60
    :goto_2
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    if-eqz v1, :cond_5

    .line 63
    .line 64
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-object v0, v2

    .line 68
    :goto_3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    if-nez v0, :cond_7

    .line 75
    .line 76
    if-eqz p1, :cond_6

    .line 77
    .line 78
    const-string v1, "medialibrary_playlist_item_pid"

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const-wide/16 v3, -0x1

    .line 86
    .line 87
    :goto_4
    iput-wide v3, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->queryReactionsForTrack()V

    .line 90
    .line 91
    .line 92
    :cond_7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    if-eqz v0, :cond_d

    .line 96
    .line 97
    instance-of p1, v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 98
    .line 99
    if-nez p1, :cond_9

    .line 100
    .line 101
    instance-of p1, v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 102
    .line 103
    if-eqz p1, :cond_8

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 107
    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_9
    :goto_5
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const-string v1, "reactions"

    .line 117
    .line 118
    if-eqz p1, :cond_a

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_a

    .line 125
    .line 126
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_a
    move-object p1, v2

    .line 134
    :goto_6
    if-nez p1, :cond_b

    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->playlistItemPersistentId()J

    .line 137
    .line 138
    .line 139
    move-result-wide v0

    .line 140
    iput-wide v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 141
    .line 142
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->queryReactionsForTrack()V

    .line 143
    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_b
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->playlistItemPersistentId()J

    .line 147
    .line 148
    .line 149
    move-result-wide v3

    .line 150
    iput-wide v3, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    if-eqz p1, :cond_c

    .line 157
    .line 158
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-eqz p1, :cond_c

    .line 163
    .line 164
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 169
    .line 170
    if-eqz p1, :cond_c

    .line 171
    .line 172
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    :cond_c
    invoke-direct {p0, v2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->populateReactionToCollaborators([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 177
    .line 178
    .line 179
    :cond_d
    :goto_7
    const/4 p0, 0x1

    .line 180
    return p0
.end method

.method public final setCurrentUsersReaction(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUsersReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setLatestReaction(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->latestReaction:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->playlistPersistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setReactionList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionList:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setReactionToListMap(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->reactionToListMap:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public final setTrack(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->track:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setTrackPlaylistItemPid(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->trackPlaylistItemPid:J

    .line 2
    .line 3
    return-void
.end method

.method public final showEmojiKeyboard(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;
    .locals 1

    .line 1
    const-string p0, "fm"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "emojiKeyboard"

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public final updateReaction(Ljava/lang/String;)V
    .locals 4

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
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->currentUserProfileId:Ljava/lang/String;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, LC3/k;->e()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReactionLocally(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$d;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$d;-><init>(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$e;-><init>(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x2

    .line 43
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method
