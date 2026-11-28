.class public abstract Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\'\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0007H\u0004\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0014R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;",
        "Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;",
        "<init>",
        "()V",
        "Landroid/os/Parcel;",
        "source",
        "(Landroid/os/Parcel;)V",
        "",
        "waitForMediaLibraryToBeInstantiated",
        "waitForMediaLibraryToBeInitialized",
        "",
        "isSubscribedAndLoggedIn",
        "()Z",
        "waitForMediaLibraryToBeAvailable",
        "deleteCache",
        "release",
        "(Z)V",
        "waitForQueryResults",
        "LAh/b;",
        "libraryCreationDisposable",
        "LAh/b;",
        "stateObserverDisposable",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "catalogMetadata",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getCatalogMetadata",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setCatalogMetadata",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;

.field private static final TAG:Ljava/lang/String;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private catalogMetadata:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private libraryCreationDisposable:LAh/b;

.field private stateObserverDisposable:LAh/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->Companion:Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->$stable:I

    .line 12
    .line 13
    const-string v0, "BaseLibQueueItemProv"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public static final synthetic access$getStateObserverDisposable$p(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)LAh/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->stateObserverDisposable:LAh/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$waitForMediaLibraryToBeInitialized(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForMediaLibraryToBeInitialized()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final waitForMediaLibraryToBeInitialized()V
    .locals 3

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
    move-object v1, v0

    .line 9
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 10
    .line 11
    sget-object v2, LWh/a;->c:LOh/f;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;

    .line 20
    .line 21
    invoke-direct {v2, v0, p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$1;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$2;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInitialized$2;-><init>(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->stateObserverDisposable:LAh/b;

    .line 34
    .line 35
    return-void
.end method

.method private final waitForMediaLibraryToBeInstantiated()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 2
    .line 3
    sget-object v1, LWh/a;->c:LOh/f;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$1;-><init>(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$2;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider$waitForMediaLibraryToBeInstantiated$2;-><init>(Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->libraryCreationDisposable:LAh/b;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final getCatalogMetadata()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->catalogMetadata:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isSubscribedAndLoggedIn()Z
    .locals 0

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->h()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public release(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->stateObserverDisposable:LAh/b;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->libraryCreationDisposable:LAh/b;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final setCatalogMetadata(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->catalogMetadata:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final waitForMediaLibraryToBeAvailable()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseLibraryPlaybackQueueItemProvider;->waitForMediaLibraryToBeInstantiated()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public waitForQueryResults()V
    .locals 0

    .line 1
    return-void
.end method
