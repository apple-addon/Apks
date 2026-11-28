.class public abstract Lcom/apple/android/music/common/SwipingAddDownloadStateButton;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\'\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H$\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008%\u0010\u0010J\u0017\u0010\'\u001a\u00020\u000e2\u0008\u0008\u0001\u0010&\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\'\u0010\u001dJ\u0019\u0010)\u001a\u00020\u000e2\u0008\u0008\u0001\u0010(\u001a\u00020\u0006H\u0004\u00a2\u0006\u0004\u0008)\u0010\u001dJ\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020.\u00a2\u0006\u0004\u0008,\u0010/J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000200\u00a2\u0006\u0004\u0008,\u00101J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000202\u00a2\u0006\u0004\u0008,\u00103J\u0015\u0010,\u001a\u00020\u000e2\u0006\u00105\u001a\u000204\u00a2\u0006\u0004\u0008,\u00106J\u000f\u00108\u001a\u0004\u0018\u000107\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010@\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008@\u0010\u0010J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008F\u0010\u0010J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008H\u0010\u001dJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008J\u0010\u0010J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008L\u0010\u001dJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0002\u00a2\u0006\u0004\u0008N\u0010OR(\u0010T\u001a\u0004\u0018\u00010\u00172\u0008\u0010P\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010;R(\u0010Z\u001a\u0004\u0018\u00010U2\u0008\u0010P\u001a\u0004\u0018\u00010U8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010YR(\u0010K\u001a\u00020\u00068\u0004@\u0004X\u0085\u000e\u00a2\u0006\u0018\n\u0004\u0008[\u0010\\\u0012\u0004\u0008_\u0010`\u001a\u0004\u0008]\u0010\u000b\"\u0004\u0008^\u0010\u001dR\u001a\u0010e\u001a\u0008\u0012\u0004\u0012\u00020b0a8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010d\u00a8\u0006f"
    }
    d2 = {
        "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;",
        "Landroid/widget/FrameLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "getBindingLayoutId",
        "()I",
        "",
        "isItemSelected",
        "",
        "setIsItemSelected",
        "(Z)V",
        "isShowOffYourPlaylistMode",
        "setIsShowOffYourPlaylistMode",
        "isLoading",
        "setLoading",
        "isSwipingSupported",
        "setSwipingActionSupported",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "setMediaEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "buttonDownloadState",
        "setButtonDownloadState",
        "(I)V",
        "contentType",
        "setContentType",
        "",
        "persistentId",
        "setPersistentId",
        "(J)V",
        "isDownloading",
        "setDownloading",
        "newState",
        "setNewState",
        "state",
        "setState",
        "Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;",
        "e",
        "onEventMainThread",
        "(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V",
        "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;",
        "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V",
        "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;",
        "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V",
        "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;",
        "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V",
        "Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;",
        "event",
        "(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V",
        "Landroidx/lifecycle/C;",
        "getParentLifecycleOwner",
        "()Landroidx/lifecycle/C;",
        "getMediaEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/os/Handler;",
        "getHandler",
        "()Landroid/os/Handler;",
        "enable",
        "setEnableButton",
        "",
        "progress",
        "setProgress",
        "(F)V",
        "isEditMode",
        "setIsEditMode",
        "position",
        "setPosition",
        "isAddToPlaylist",
        "setAddMusicToPlaylistMode",
        "currentState",
        "setActionEnabled",
        "Lt8/c;",
        "getProgressListener",
        "()Lt8/c;",
        "value",
        "a",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getItem",
        "item",
        "Landroidx/databinding/ViewDataBinding;",
        "b",
        "Landroidx/databinding/ViewDataBinding;",
        "getBinding",
        "()Landroidx/databinding/ViewDataBinding;",
        "binding",
        "c",
        "I",
        "getCurrentState",
        "setCurrentState",
        "getCurrentState$annotations",
        "()V",
        "Lzh/k;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "getLibraryStateObserver",
        "()Lzh/k;",
        "libraryStateObserver",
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
.field public static final synthetic L:I


# instance fields
.field public H:LNj/J0;

.field public a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public b:Landroidx/databinding/ViewDataBinding;

.field public c:I

.field public d:Lcom/apple/android/music/common/views/a;

.field public e:Z

.field public f:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lt8/e;",
            ">;"
        }
    .end annotation
.end field

.field public g:LAh/a;

.field public h:Landroid/os/Handler;

.field public j:Landroidx/lifecycle/MediatorLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field public k:Lcom/apple/android/music/common/G0;

.field public l:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field

.field public volatile x:Z

.field public y:LUj/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-direct {p0, p1, v0, v2, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    const/4 v1, 0x0

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p2, 0x64

    .line 4
    iput p2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->e:Z

    .line 6
    instance-of p3, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    if-eqz p3, :cond_0

    .line 7
    new-instance p3, Ljava/lang/ref/WeakReference;

    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    iget-object p1, p1, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 9
    invoke-direct {p3, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p3, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 10
    :cond_0
    invoke-virtual {p0, p2}, Landroid/view/View;->setFocusable(Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 p3, 0x0

    .line 11
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setBindingComponent$lambda$0(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 42
    .line 43
    .line 44
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    const-wide/16 v1, 0x0

    .line 49
    .line 50
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 51
    .line 52
    .line 53
    :cond_4
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setActionEnabled(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static final c(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 48
    .line 49
    if-eqz v2, :cond_6

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_1

    .line 59
    :cond_4
    move-object p1, v2

    .line 60
    :goto_1
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 61
    .line 62
    if-eqz v3, :cond_5

    .line 63
    .line 64
    move-object v2, p1

    .line 65
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 66
    .line 67
    :cond_5
    if-eqz v2, :cond_6

    .line 68
    .line 69
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setDownloadedItemCount(I)V

    .line 70
    .line 71
    .line 72
    :cond_6
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setActionEnabled(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static final d(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;IIJ)V
    .locals 4

    .line 1
    const-string v0, "button"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getBindingLayoutId()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-static {v0, v1, p0, v3, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getHandler()Landroid/os/Handler;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    new-instance v1, LJ4/B2;

    .line 38
    .line 39
    const/4 v2, 0x2

    .line 40
    invoke-direct {v1, p0, v2}, LJ4/B2;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setIsEditMode(Z)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setAddMusicToPlaylistMode(Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setIsItemSelected(Z)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setPosition(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setIsShowOffYourPlaylistMode(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setSwipingActionSupported(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setButtonDownloadState(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setContentType(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p3, p4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setPersistentId(J)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public static synthetic getCurrentState$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getLibraryStateObserver()Lzh/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/k<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$a;-><init>(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final getProgressListener()Lt8/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/views/a;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 18
    .line 19
    return-object p0
.end method

.method private final setActionEnabled(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x6

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/16 v0, 0xca

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method private final setAddMusicToPlaylistMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0xd

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private static final setBindingComponent$lambda$0(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->p(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final setEnableButton(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->e:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->e()V

    .line 13
    .line 14
    .line 15
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->e:Z

    .line 16
    .line 17
    return-void
.end method

.method private final setIsEditMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0xdb

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private final setPosition(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x150

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private final setProgress(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x157

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public e()V
    .locals 0

    .line 1
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public g()V
    .locals 0

    .line 1
    return-void
.end method

.method public final getBinding()Landroidx/databinding/ViewDataBinding;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getBindingLayoutId()I
.end method

.method public final getCurrentState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h:Landroid/os/Handler;

    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h:Landroid/os/Handler;

    .line 17
    .line 18
    return-object p0
.end method

.method public final getItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentLifecycleOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    invoke-static {p0}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final h(LE9/b;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCollectionPersistentId()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    if-eqz p0, :cond_3

    .line 28
    .line 29
    iget-wide v0, p1, LE9/b;->b:J

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCollectionPersistentId()Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    cmp-long p0, v0, p0

    .line 43
    .line 44
    if-nez p0, :cond_3

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 49
    return p0
.end method

.method public final i(LE9/b;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-wide v1, p1, LE9/b;->b:J

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v3, v1, v3

    .line 10
    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    cmp-long v0, v1, v3

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    :goto_0
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    :goto_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    :goto_2
    const/4 p0, 0x1

    .line 52
    return p0

    .line 53
    :cond_3
    const/4 p0, 0x0

    .line 54
    return p0
.end method

.method public final j()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setEnableButton(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    const/4 v1, 0x1

    .line 25
    iput-boolean v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    iput-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z

    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public final l(Lcom/apple/android/music/mediaapi/models/MediaEntity;F)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setProgress(F)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final m()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->y:LUj/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v0, LUj/q;->a:LOj/e;

    .line 16
    .line 17
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->y:LUj/d;

    .line 30
    .line 31
    new-instance v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b;-><init>(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->H:LNj/J0;

    .line 43
    .line 44
    return-void
.end method

.method public final n()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->H:LNj/J0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->H:LNj/J0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->y:LUj/d;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->y:LUj/d;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    :catch_0
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p0}, Llh/b;->l(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z

    .line 23
    .line 24
    return-void

    .line 25
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z

    .line 26
    .line 27
    throw v1

    .line 28
    :catch_0
    iput-boolean v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->x:Z

    .line 29
    .line 30
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->m()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getParentLifecycleOwner()Landroidx/lifecycle/C;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getParentLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 25
    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/common/G0;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/G0;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k:Lcom/apple/android/music/common/G0;

    .line 35
    .line 36
    new-instance v1, Landroidx/lifecycle/MediatorLiveData;

    .line 37
    .line 38
    invoke-direct {v1}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k:Lcom/apple/android/music/common/G0;

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->o()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->n()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getHandler()Landroid/os/Handler;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h:Landroid/os/Handler;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getParentLifecycleOwner()Landroidx/lifecycle/C;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k:Lcom/apple/android/music/common/G0;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l:Landroidx/lifecycle/H;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l:Landroidx/lifecycle/H;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k:Lcom/apple/android/music/common/G0;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    invoke-static {v1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 68
    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1}, LAh/a;->dispose()V

    .line 72
    .line 73
    .line 74
    :cond_4
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    invoke-virtual {v1}, Landroidx/databinding/ViewDataBinding;->k0()V

    .line 81
    .line 82
    .line 83
    :cond_5
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 86
    .line 87
    if-eqz v1, :cond_6

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V

    .line 90
    .line 91
    .line 92
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->f:Ljava/lang/ref/WeakReference;

    .line 93
    .line 94
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p1

    if-eqz p1, :cond_1

    const/high16 v0, -0x40800000    # -1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    :cond_1
    const/4 p1, 0x3

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x2

    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V
    .locals 1

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x4

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_2

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v0, :cond_3

    .line 17
    :try_start_0
    invoke-direct {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getProgressListener()Lt8/c;

    move-result-object p0

    if-eqz p0, :cond_3

    .line 18
    sget-object v1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_2

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    .line 20
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 21
    invoke-interface {p1, v0, p0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    :goto_2
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p1, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->k()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->m()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setEnableButton(Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    new-instance p1, LAh/a;

    .line 37
    .line 38
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 42
    .line 43
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-direct {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getLibraryStateObserver()Lzh/k;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v0, v1}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, LJ3/j;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1, v0}, LAh/a;->c(LAh/b;)Z

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 77
    .line 78
    if-nez p1, :cond_3

    .line 79
    .line 80
    new-instance p1, Lcom/apple/android/music/common/views/a;

    .line 81
    .line 82
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 83
    .line 84
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-direct {p1, v0}, Lcom/apple/android/music/common/views/a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 91
    .line 92
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 98
    .line 99
    if-eqz p0, :cond_4

    .line 100
    .line 101
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    return-void

    .line 105
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 106
    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 110
    .line 111
    .line 112
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->n()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->o()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getHandler()Landroid/os/Handler;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_7
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h:Landroid/os/Handler;

    .line 130
    .line 131
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 132
    .line 133
    if-eqz p1, :cond_8

    .line 134
    .line 135
    invoke-virtual {p1}, LAh/a;->dispose()V

    .line 136
    .line 137
    .line 138
    :cond_8
    iput-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->g:LAh/a;

    .line 139
    .line 140
    return-void
.end method

.method public final p(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    goto/16 :goto_1

    .line 24
    .line 25
    :cond_1
    instance-of p1, v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_4

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 38
    .line 39
    invoke-direct {v0, p1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 52
    .line 53
    invoke-direct {v0, p1}, Lcom/apple/android/music/mediaapi/models/Song;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 57
    .line 58
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const/4 v0, 0x1

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v2, 0x2

    .line 71
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    filled-new-array {v1, v3}, [Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    filled-new-array {v0, v1}, [Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l:Landroidx/lifecycle/H;

    .line 112
    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 116
    .line 117
    if-eqz v1, :cond_3

    .line 118
    .line 119
    invoke-virtual {v1, v0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 120
    .line 121
    .line 122
    :cond_3
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 123
    .line 124
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->l:Landroidx/lifecycle/H;

    .line 133
    .line 134
    if-eqz p1, :cond_4

    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 137
    .line 138
    if-eqz v0, :cond_4

    .line 139
    .line 140
    new-instance v1, LBa/f0;

    .line 141
    .line 142
    const/4 v2, 0x4

    .line 143
    invoke-direct {v1, p0, v2}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    new-instance p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0;

    .line 147
    .line 148
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, p1, p0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 152
    .line 153
    .line 154
    :cond_4
    :goto_1
    return-void
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 13
    .line 14
    if-eqz v1, :cond_18

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v1

    .line 29
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    move v2, v4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v1

    .line 46
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    if-eqz v6, :cond_2

    .line 54
    .line 55
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move-object v5, v7

    .line 59
    :goto_2
    if-eqz v5, :cond_3

    .line 60
    .line 61
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    move v5, v1

    .line 67
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    instance-of v8, v6, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 72
    .line 73
    if-eqz v8, :cond_4

    .line 74
    .line 75
    move-object v7, v6

    .line 76
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 77
    .line 78
    :cond_4
    if-eqz v7, :cond_5

    .line 79
    .line 80
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    goto :goto_4

    .line 85
    :cond_5
    move v6, v1

    .line 86
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    if-eqz v7, :cond_6

    .line 91
    .line 92
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    if-eqz v7, :cond_6

    .line 97
    .line 98
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    goto :goto_5

    .line 103
    :cond_6
    move v7, v1

    .line 104
    :goto_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    const/4 v9, 0x4

    .line 109
    if-eqz v8, :cond_7

    .line 110
    .line 111
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-ne v8, v9, :cond_7

    .line 116
    .line 117
    move v8, v4

    .line 118
    goto :goto_6

    .line 119
    :cond_7
    move v8, v1

    .line 120
    :goto_6
    if-nez v0, :cond_9

    .line 121
    .line 122
    if-lez v5, :cond_8

    .line 123
    .line 124
    if-lez v6, :cond_8

    .line 125
    .line 126
    if-ne v5, v6, :cond_8

    .line 127
    .line 128
    if-ge v5, v7, :cond_8

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_8
    move v10, v1

    .line 132
    goto :goto_8

    .line 133
    :cond_9
    :goto_7
    move v10, v4

    .line 134
    :goto_8
    if-nez v0, :cond_b

    .line 135
    .line 136
    if-lez v6, :cond_a

    .line 137
    .line 138
    if-ne v6, v7, :cond_a

    .line 139
    .line 140
    if-ne v5, v7, :cond_a

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_a
    move v0, v1

    .line 144
    goto :goto_a

    .line 145
    :cond_b
    :goto_9
    move v0, v4

    .line 146
    :goto_a
    if-lez v5, :cond_c

    .line 147
    .line 148
    if-lez v7, :cond_c

    .line 149
    .line 150
    if-ge v5, v7, :cond_c

    .line 151
    .line 152
    move v6, v4

    .line 153
    goto :goto_b

    .line 154
    :cond_c
    move v6, v1

    .line 155
    :goto_b
    if-lez v5, :cond_d

    .line 156
    .line 157
    if-lez v7, :cond_d

    .line 158
    .line 159
    if-ne v5, v7, :cond_d

    .line 160
    .line 161
    move v5, v4

    .line 162
    goto :goto_c

    .line 163
    :cond_d
    move v5, v1

    .line 164
    :goto_c
    if-nez v0, :cond_12

    .line 165
    .line 166
    if-eqz v10, :cond_e

    .line 167
    .line 168
    goto :goto_e

    .line 169
    :cond_e
    if-eqz v2, :cond_f

    .line 170
    .line 171
    move v1, v3

    .line 172
    goto :goto_f

    .line 173
    :cond_f
    if-nez v6, :cond_11

    .line 174
    .line 175
    if-eqz v5, :cond_10

    .line 176
    .line 177
    goto :goto_d

    .line 178
    :cond_10
    if-eqz v8, :cond_13

    .line 179
    .line 180
    move v1, v9

    .line 181
    goto :goto_f

    .line 182
    :cond_11
    :goto_d
    move v1, v4

    .line 183
    goto :goto_f

    .line 184
    :cond_12
    :goto_e
    const/4 v1, 0x3

    .line 185
    :cond_13
    :goto_f
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 186
    .line 187
    if-eqz v0, :cond_14

    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 193
    .line 194
    if-eqz v0, :cond_15

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    :cond_15
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 200
    .line 201
    if-eqz v0, :cond_16

    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 204
    .line 205
    .line 206
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    if-eqz p1, :cond_17

    .line 211
    .line 212
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 213
    .line 214
    .line 215
    :cond_17
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_18
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 229
    .line 230
    if-eqz v0, :cond_19

    .line 231
    .line 232
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    :cond_19
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 236
    .line 237
    if-eqz v0, :cond_1a

    .line 238
    .line 239
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 240
    .line 241
    .line 242
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 243
    .line 244
    if-eqz v0, :cond_1b

    .line 245
    .line 246
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    if-eqz v0, :cond_1b

    .line 251
    .line 252
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 253
    .line 254
    .line 255
    :cond_1b
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 256
    .line 257
    if-eqz v0, :cond_1c

    .line 258
    .line 259
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    if-eqz v0, :cond_1c

    .line 264
    .line 265
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 266
    .line 267
    .line 268
    :cond_1c
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 269
    .line 270
    .line 271
    return-void
.end method

.method public final setButtonDownloadState(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x38

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setContentType(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x5d

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setCurrentState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloading(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d:Lcom/apple/android/music/common/views/a;

    .line 17
    .line 18
    return-void
.end method

.method public final setIsItemSelected(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0xe9

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setIsShowOffYourPlaylistMode(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0xfe

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setLoading(Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/high16 v0, -0x40800000    # -1.0f

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x157

    .line 12
    .line 13
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p1, 0x2

    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_1
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    :cond_2
    if-eqz p1, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 27
    .line 28
    .line 29
    :cond_3
    if-eqz p1, :cond_4

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 38
    .line 39
    .line 40
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 41
    .line 42
    if-eqz p0, :cond_6

    .line 43
    .line 44
    if-eqz p1, :cond_5

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_5

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    goto :goto_0

    .line 57
    :cond_5
    const-wide/16 v0, 0x0

    .line 58
    .line 59
    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const/16 v0, 0x140

    .line 64
    .line 65
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_6
    return-void
.end method

.method public final setNewState(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 19
    .line 20
    .line 21
    :cond_1
    iget v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setActionEnabled(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const-wide/16 v1, 0x0

    .line 46
    .line 47
    :goto_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/16 v2, 0x140

    .line 52
    .line 53
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setButtonDownloadState(I)V

    .line 57
    .line 58
    .line 59
    iput p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 60
    .line 61
    return-void
.end method

.method public final setPersistentId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 p2, 0x140

    .line 10
    .line 11
    invoke-virtual {p0, p2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final setState(I)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    const/16 v3, 0x140

    .line 6
    .line 7
    if-ne v0, p1, :cond_1

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setActionEnabled(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    if-eqz p1, :cond_9

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p1, v3, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iput p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eq p1, v0, :cond_5

    .line 43
    .line 44
    const/4 v5, 0x2

    .line 45
    if-eq p1, v5, :cond_4

    .line 46
    .line 47
    const/4 v5, 0x3

    .line 48
    if-eq p1, v5, :cond_3

    .line 49
    .line 50
    const/4 v5, 0x4

    .line 51
    if-eq p1, v5, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v4}, Landroid/view/View;->setClickable(Z)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setLoading(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 61
    .line 62
    .line 63
    :goto_0
    move v4, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setLoading(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setDownloading(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v4}, Landroid/view/View;->setClickable(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setDownloading(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v4}, Landroid/view/View;->setClickable(Z)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setLoading(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setDownloading(Z)V

    .line 86
    .line 87
    .line 88
    :goto_1
    iget p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c:I

    .line 89
    .line 90
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setActionEnabled(I)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 94
    .line 95
    if-eqz p1, :cond_7

    .line 96
    .line 97
    iget-object v5, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    if-eqz v5, :cond_6

    .line 100
    .line 101
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    if-eqz v5, :cond_6

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    :cond_6
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {p1, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 121
    .line 122
    const/16 v2, 0x106

    .line 123
    .line 124
    if-nez v1, :cond_a

    .line 125
    .line 126
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 127
    .line 128
    if-eqz p1, :cond_8

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 132
    .line 133
    if-eqz p0, :cond_9

    .line 134
    .line 135
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p0, v2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    :cond_9
    return-void

    .line 143
    :cond_a
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 144
    .line 145
    if-eqz p1, :cond_b

    .line 146
    .line 147
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {p1, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_b
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public final setSwipingActionSupported(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x101

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
