.class public Lcom/apple/android/music/common/BaseViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/BaseViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\t\u0008\u0017\u0018\u0000 >2\u00020\u0001:\u0001?B9\u0008\u0007\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0004\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0084@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000b2\u0008\u0010 \u001a\u0004\u0018\u00010\u0019H\u0084@\u00a2\u0006\u0004\u0008!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\"\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010$R\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010%R$\u0010\'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00148\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010\u0016R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008+\u0010-\"\u0004\u0008.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0013\u00106\u001a\u0004\u0018\u0001038F\u00a2\u0006\u0006\u001a\u0004\u00084\u00105R\u0011\u0010:\u001a\u0002078F\u00a2\u0006\u0006\u001a\u0004\u00088\u00109R\u0011\u0010=\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<\u00a8\u0006@"
    }
    d2 = {
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Landroidx/lifecycle/b0;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "",
        "startListeningCloudServiceEvents",
        "()V",
        "",
        "code",
        "",
        "payload",
        "setAndNotifyActivityAttributeChange",
        "(ILjava/lang/Object;)V",
        "",
        "canLoadContent",
        "()Z",
        "updateNetworkConnectionStatus",
        "reloadFromCloudServiceEvent",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "updateLibraryAttributesForItem",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "queryLibraryAttributesFromSource",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "responseCollection",
        "fetchLibraryArtworksIfNeeded",
        "onCleared",
        "Lcom/apple/android/music/viewmodel/a;",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "Lcom/apple/android/music/viewmodel/c;",
        "value",
        "hasNetworkConnection",
        "Z",
        "getHasNetworkConnection",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isCatalogSubmitted",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "()Ljava/util/concurrent/atomic/AtomicBoolean;",
        "setCatalogSubmitted",
        "(Ljava/util/concurrent/atomic/AtomicBoolean;)V",
        "Lcom/apple/android/music/common/B;",
        "cloudServiceEventsListener",
        "Lcom/apple/android/music/common/B;",
        "",
        "getCurrentPlaybackId",
        "()Ljava/lang/String;",
        "currentPlaybackId",
        "",
        "getCurrentPlaybackPersistentId",
        "()J",
        "currentPlaybackPersistentId",
        "getCurrentPlaybackState",
        "()I",
        "currentPlaybackState",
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

.field public static final Companion:Lcom/apple/android/music/common/BaseViewModel$a;

.field public static final MOTION_ARTWORK_TIMEOUT_MS:J = 0x1388L

.field private static final TAG:Ljava/lang/String; = "BaseViewModel"


# instance fields
.field protected activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

.field private cloudServiceEventsListener:Lcom/apple/android/music/common/B;

.field private hasNetworkConnection:Z

.field private isCatalogSubmitted:Ljava/util/concurrent/atomic/AtomicBoolean;

.field protected libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

.field protected notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

.field protected playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/BaseViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/BaseViewModel;->Companion:Lcom/apple/android/music/common/BaseViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;)V
    .locals 7

    .line 2
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;)V
    .locals 7

    .line 3
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 7

    .line 4
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 8
    iput-object p2, p0, Lcom/apple/android/music/common/BaseViewModel;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 9
    iput-object p3, p0, Lcom/apple/android/music/common/BaseViewModel;->libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/BaseViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 11
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->canLoadContent()Z

    move-result p1

    iput-boolean p1, p0, Lcom/apple/android/music/common/BaseViewModel;->hasNetworkConnection:Z

    .line 13
    new-instance p1, Lcom/apple/android/music/common/B;

    invoke-direct {p1}, Lcom/apple/android/music/common/B;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/BaseViewModel;->cloudServiceEventsListener:Lcom/apple/android/music/common/B;

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseViewModel;->startListeningCloudServiceEvents()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    move-object p4, v0

    .line 5
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/BaseViewModel;Lw6/c;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/BaseViewModel;->startListeningCloudServiceEvents$lambda$0(Lcom/apple/android/music/common/BaseViewModel;Lw6/c;)Lkotlin/Unit;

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
    sget-object v0, Lcom/apple/android/music/common/BaseViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private final startListeningCloudServiceEvents()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->cloudServiceEventsListener:Lcom/apple/android/music/common/B;

    .line 2
    .line 3
    new-instance v1, LCk/H;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    invoke-direct {v1, p0, v2}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/B;->b(Loi/l;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static final startListeningCloudServiceEvents$lambda$0(Lcom/apple/android/music/common/BaseViewModel;Lw6/c;)Lkotlin/Unit;
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    sget-object v1, Lw6/c$a;->REVISION_NUMBER_UPDATE:Lw6/c$a;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    instance-of v0, p1, Lw6/a;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, Lw6/a;

    .line 16
    .line 17
    iget-wide v0, p1, Lw6/a;->c:J

    .line 18
    .line 19
    iget-wide v2, p1, Lw6/a;->b:J

    .line 20
    .line 21
    cmp-long p1, v0, v2

    .line 22
    .line 23
    if-lez p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->reloadFromCloudServiceEvent()V

    .line 26
    .line 27
    .line 28
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method


# virtual methods
.method public final canLoadContent()Z
    .locals 2

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lgc/d;->g()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    :cond_0
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public final fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/common/BaseViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/common/BaseViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/BaseViewModel$b;->e:I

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
    iput v1, v0, Lcom/apple/android/music/common/BaseViewModel$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/BaseViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/BaseViewModel$b;-><init>(Lcom/apple/android/music/common/BaseViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/common/BaseViewModel$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/BaseViewModel$b;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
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
    iget-object p1, v0, Lcom/apple/android/music/common/BaseViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    iget-object p0, v0, Lcom/apple/android/music/common/BaseViewModel$b;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 64
    .line 65
    if-nez p2, :cond_4

    .line 66
    .line 67
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 68
    .line 69
    if-nez p2, :cond_4

    .line 70
    .line 71
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_4
    sget-object p2, Lja/u0;->a:Lja/u0;

    .line 78
    .line 79
    iput-object p0, v0, Lcom/apple/android/music/common/BaseViewModel$b;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 80
    .line 81
    iput-object p1, v0, Lcom/apple/android/music/common/BaseViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    iput v4, v0, Lcom/apple/android/music/common/BaseViewModel$b;->e:I

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 93
    .line 94
    sget-object v4, Lja/u0;->f:LO2/e$a;

    .line 95
    .line 96
    invoke-virtual {p2, v4, v2, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-ne p2, v1, :cond_5

    .line 101
    .line 102
    goto/16 :goto_6

    .line 103
    .line 104
    :cond_5
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-static {p0}, LNj/H;->g(LNj/G;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-nez p0, :cond_6

    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const/4 v2, 0x0

    .line 128
    if-eqz p0, :cond_7

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    goto :goto_2

    .line 135
    :cond_7
    move-object p0, v2

    .line 136
    :goto_2
    if-eqz p0, :cond_16

    .line 137
    .line 138
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_8

    .line 143
    .line 144
    goto/16 :goto_a

    .line 145
    .line 146
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    const-wide/16 v5, 0x0

    .line 151
    .line 152
    if-eqz v4, :cond_9

    .line 153
    .line 154
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 155
    .line 156
    .line 157
    move-result-wide v7

    .line 158
    goto :goto_3

    .line 159
    :cond_9
    move-wide v7, v5

    .line 160
    :goto_3
    cmp-long v4, v7, v5

    .line 161
    .line 162
    if-nez v4, :cond_a

    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :cond_a
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 168
    .line 169
    invoke-interface {p0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_b

    .line 174
    .line 175
    if-eqz p2, :cond_b

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_b
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 179
    .line 180
    invoke-interface {p0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_c

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_c
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 188
    .line 189
    invoke-interface {p0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    if-eqz v5, :cond_d

    .line 194
    .line 195
    if-eqz p2, :cond_d

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_d
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 199
    .line 200
    invoke-interface {p0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    :goto_4
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    check-cast p0, Ljava/lang/String;

    .line 208
    .line 209
    if-eqz p0, :cond_15

    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 212
    .line 213
    .line 214
    move-result p2

    .line 215
    if-nez p2, :cond_e

    .line 216
    .line 217
    goto :goto_9

    .line 218
    :cond_e
    invoke-static {v7, v8, p0, v4}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    if-eqz p0, :cond_14

    .line 223
    .line 224
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result p2

    .line 228
    if-nez p2, :cond_f

    .line 229
    .line 230
    goto :goto_8

    .line 231
    :cond_f
    sget-object p2, Li7/j;->INSTANCE:Li7/j;

    .line 232
    .line 233
    invoke-virtual {p2, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    if-eqz p0, :cond_11

    .line 238
    .line 239
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-nez p0, :cond_10

    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    .line 251
    return-object p0

    .line 252
    :cond_11
    :goto_5
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 253
    .line 254
    .line 255
    move-result-wide v5

    .line 256
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    if-nez v8, :cond_12

    .line 261
    .line 262
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    return-object p0

    .line 265
    :cond_12
    new-instance v9, Landroidx/lifecycle/MutableLiveData;

    .line 266
    .line 267
    invoke-direct {v9}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 268
    .line 269
    .line 270
    new-instance v7, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 271
    .line 272
    const/4 v12, 0x0

    .line 273
    const/4 v10, 0x0

    .line 274
    const/4 v11, 0x4

    .line 275
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 276
    .line 277
    .line 278
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 279
    .line 280
    invoke-virtual {p0, v7, v4}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 281
    .line 282
    .line 283
    new-instance p0, Lcom/apple/android/music/common/BaseViewModel$c;

    .line 284
    .line 285
    invoke-direct {p0, v9, v5, v6, v2}, Lcom/apple/android/music/common/BaseViewModel$c;-><init>(Landroidx/lifecycle/MutableLiveData;JLkotlin/coroutines/Continuation;)V

    .line 286
    .line 287
    .line 288
    iput-object v2, v0, Lcom/apple/android/music/common/BaseViewModel$b;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 289
    .line 290
    iput-object v2, v0, Lcom/apple/android/music/common/BaseViewModel$b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 291
    .line 292
    iput v3, v0, Lcom/apple/android/music/common/BaseViewModel$b;->e:I

    .line 293
    .line 294
    const-wide/16 p1, 0x1388

    .line 295
    .line 296
    invoke-static {p1, p2, p0, v0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 300
    if-ne p0, v1, :cond_13

    .line 301
    .line 302
    :goto_6
    return-object v1

    .line 303
    :catch_0
    :cond_13
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 304
    .line 305
    return-object p0

    .line 306
    :cond_14
    :goto_8
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 310
    .line 311
    return-object p0

    .line 312
    :cond_15
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    return-object p0

    .line 315
    :cond_16
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 316
    .line 317
    return-object p0
.end method

.method public final getCurrentPlaybackId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x29

    .line 6
    .line 7
    const-class v1, Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getCurrentPlaybackPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x27

    .line 6
    .line 7
    const-class v1, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Long;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    const-wide/16 v0, -0x1

    .line 23
    .line 24
    return-wide v0
.end method

.method public final getCurrentPlaybackState()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x28

    .line 6
    .line 7
    const-class v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final getHasNetworkConnection()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/BaseViewModel;->hasNetworkConnection:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isCatalogSubmitted()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->cloudServiceEventsListener:Lcom/apple/android/music/common/B;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/common/B;->a()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->playerLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->libraryViewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/common/BaseViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 17
    .line 18
    return-void
.end method

.method public final queryLibraryAttributesFromSource(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/common/BaseViewModel$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/common/BaseViewModel$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/BaseViewModel$d;->d:I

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
    iput v1, v0, Lcom/apple/android/music/common/BaseViewModel$d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/BaseViewModel$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/BaseViewModel$d;-><init>(Lcom/apple/android/music/common/BaseViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/common/BaseViewModel$d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/common/BaseViewModel$d;->d:I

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
    iget-object p1, v0, Lcom/apple/android/music/common/BaseViewModel$d;->a:Lkotlin/jvm/internal/F;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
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
    const/4 p0, 0x0

    .line 55
    if-eqz p1, :cond_8

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    const/4 v3, 0x3

    .line 70
    if-eq p1, v3, :cond_5

    .line 71
    .line 72
    const/4 v3, 0x4

    .line 73
    if-eq p1, v3, :cond_4

    .line 74
    .line 75
    const/4 v3, 0x5

    .line 76
    if-eq p1, v3, :cond_5

    .line 77
    .line 78
    move-object p1, p0

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 81
    .line 82
    invoke-direct {p1, v1}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 87
    .line 88
    invoke-direct {p1, v1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :goto_1
    if-nez p1, :cond_6

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 98
    .line 99
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    new-instance p1, LN6/f$a;

    .line 107
    .line 108
    invoke-direct {p1}, LN6/f$a;-><init>()V

    .line 109
    .line 110
    .line 111
    new-instance v1, LN6/f;

    .line 112
    .line 113
    invoke-direct {v1, p1}, LN6/f;-><init>(LN6/f$a;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    new-instance p1, Ljava/lang/Integer;

    .line 121
    .line 122
    const/4 v1, 0x2

    .line 123
    invoke-direct {p1, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 124
    .line 125
    .line 126
    filled-new-array {p1}, [Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const/4 p1, 0x0

    .line 139
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 150
    .line 151
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-interface {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    new-instance p1, Lcom/apple/android/music/common/BaseViewModel$e;

    .line 163
    .line 164
    invoke-direct {p1, v1}, Lcom/apple/android/music/common/BaseViewModel$e;-><init>(Lkotlin/jvm/internal/F;)V

    .line 165
    .line 166
    .line 167
    iput-object v1, v0, Lcom/apple/android/music/common/BaseViewModel$d;->a:Lkotlin/jvm/internal/F;

    .line 168
    .line 169
    iput v2, v0, Lcom/apple/android/music/common/BaseViewModel$d;->d:I

    .line 170
    .line 171
    invoke-interface {p0, p1, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    if-ne p0, p2, :cond_7

    .line 176
    .line 177
    return-object p2

    .line 178
    :cond_7
    move-object p1, v1

    .line 179
    :goto_2
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 180
    .line 181
    :cond_8
    :goto_3
    return-object p0
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setAndNotifyActivityAttributeChange(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/viewmodel/c;->setAndNotifyAttributeChange(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setCatalogSubmitted(Ljava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    return-void
.end method

.method public final updateLibraryAttributesForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/apple/android/music/common/BaseViewModel$f;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/BaseViewModel$f;-><init>(Lcom/apple/android/music/common/BaseViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final updateNetworkConnectionStatus()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/common/BaseViewModel;->hasNetworkConnection:Z

    .line 6
    .line 7
    return-void
.end method
