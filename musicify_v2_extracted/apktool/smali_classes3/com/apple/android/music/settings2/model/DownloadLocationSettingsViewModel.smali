.class public final Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$a;,
        Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;,
        Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001b\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020 \u00a2\u0006\u0004\u0008\u001e\u0010!J\u0015\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\"\u00a2\u0006\u0004\u0008\u001e\u0010#J\u0015\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020$\u00a2\u0006\u0004\u0008\u001e\u0010%R\u0017\u0010\'\u001a\u00020&8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150.8\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105\u00a8\u00069"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "summaryOverride",
        "",
        "reload",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/download/g;",
        "location",
        "onLocationSelected",
        "(Lcom/apple/android/music/download/g;)V",
        "destination",
        "startTransferService",
        "freeSpaceSummary",
        "(Lcom/apple/android/music/download/g;)Ljava/lang/String;",
        "onCleared",
        "()V",
        "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
        "currentState",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;",
        "onDownloadInProgressDialogDismissed",
        "Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;",
        "event",
        "onEventMainThread",
        "(Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;)V",
        "Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;",
        "(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V",
        "Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;",
        "(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V",
        "Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;",
        "(Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;)V",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "LNj/r0;",
        "reloadJob",
        "LNj/r0;",
        "Companion",
        "a",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$a;

.field private static final TAG:Ljava/lang/String; = "DownloadLocationSettingsViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private reloadJob:LNj/r0;

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$a;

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
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->state:LQj/x0;

    .line 29
    .line 30
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {v0, v1, p0, v1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-static {p0, p1, v0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload$default(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->getPreferenceItems$lambda$3$lambda$2(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$freeSpaceSummary(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->freeSpaceSummary(Lcom/apple/android/music/download/g;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method private final freeSpaceSummary(Lcom/apple/android/music/download/g;)Ljava/lang/String;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Ls8/j;->e()Ls8/j$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->getFreeSpace()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    :cond_0
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Landroid/os/StatFs;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {v1, v0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockSizeLong()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v1}, Landroid/os/StatFs;->getAvailableBlocksLong()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    mul-long/2addr v0, v2

    .line 41
    :goto_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    sget-object p1, Ls8/j;->a:Ls8/j;

    .line 53
    .line 54
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1, v0, v1}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "formatFileSize(...)"

    .line 65
    .line 66
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const v0, 0x7f140ad4

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string p1, "getString(...)"

    .line 81
    .line 82
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$3$lambda$2(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->onLocationSelected(Lcom/apple/android/music/download/g;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final onLocationSelected(Lcom/apple/android/music/download/g;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a:Lcom/apple/android/music/download/g;

    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 31
    .line 32
    :cond_3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    move-object v1, p0

    .line 37
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x1

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v6, 0x7

    .line 46
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;Lcom/apple/android/music/download/g;ZLjava/lang/String;ZI)Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :cond_4
    const/4 p1, 0x0

    .line 52
    :goto_0
    invoke-interface {v0, p0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    :goto_1
    return-void

    .line 59
    :cond_5
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->startTransferService(Lcom/apple/android/music/download/g;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private final reload(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reloadJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v2, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;-><init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reloadJob:LNj/r0;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic reload$default(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final startTransferService(Lcom/apple/android/music/download/g;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Landroid/content/Intent;

    .line 10
    .line 11
    const-class v1, Lcom/apple/android/music/settings/services/MediaTransferService;

    .line 12
    .line 13
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "media_transfer_event"

    .line 17
    .line 18
    const-string v2, "value_start_transfer"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string v1, "destinationLocation"

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    :catch_0
    return-void
.end method


# virtual methods
.method public final getPreferenceItems(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v0, "currentState"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v2, 0x7f03000e

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "getStringArray(...)"

    .line 28
    .line 29
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const v4, 0x7f03000f

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Ljava/util/ArrayList;

    .line 43
    .line 44
    array-length v0, v4

    .line 45
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    array-length v5, v4

    .line 49
    const/4 v6, 0x0

    .line 50
    move v7, v6

    .line 51
    :goto_0
    const/4 v8, 0x0

    .line 52
    if-ge v7, v5, :cond_1

    .line 53
    .line 54
    aget-object v0, v4, v7

    .line 55
    .line 56
    :try_start_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Lcom/apple/android/music/download/g;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/download/g;

    .line 60
    .line 61
    .line 62
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :goto_1
    instance-of v9, v0, Lai/q$a;

    .line 70
    .line 71
    if-eqz v9, :cond_0

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_0
    move-object v8, v0

    .line 75
    :goto_2
    check-cast v8, Lcom/apple/android/music/download/g;

    .line 76
    .line 77
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    add-int/lit8 v7, v7, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    move v4, v6

    .line 93
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_7

    .line 98
    .line 99
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    add-int/lit8 v7, v4, 0x1

    .line 104
    .line 105
    if-ltz v4, :cond_6

    .line 106
    .line 107
    check-cast v5, Lcom/apple/android/music/download/g;

    .line 108
    .line 109
    if-nez v5, :cond_2

    .line 110
    .line 111
    move-object v9, v8

    .line 112
    goto :goto_5

    .line 113
    :cond_2
    new-instance v9, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 114
    .line 115
    invoke-static {v4, v2}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Ljava/lang/String;

    .line 120
    .line 121
    if-nez v4, :cond_3

    .line 122
    .line 123
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    :cond_3
    move-object v10, v4

    .line 128
    iget-object v4, v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a:Lcom/apple/android/music/download/g;

    .line 129
    .line 130
    if-ne v5, v4, :cond_4

    .line 131
    .line 132
    const/4 v4, 0x1

    .line 133
    move v11, v4

    .line 134
    goto :goto_4

    .line 135
    :cond_4
    move v11, v6

    .line 136
    :goto_4
    new-instance v15, LSa/q;

    .line 137
    .line 138
    const/4 v4, 0x0

    .line 139
    move-object/from16 v12, p0

    .line 140
    .line 141
    invoke-direct {v15, v12, v4, v5}, LSa/q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iget-boolean v13, v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->b:Z

    .line 145
    .line 146
    const/4 v14, 0x0

    .line 147
    const/4 v12, 0x0

    .line 148
    const/16 v16, 0x14

    .line 149
    .line 150
    invoke-direct/range {v9 .. v16}, Lcom/apple/android/music/settings2/model/b$b$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V

    .line 151
    .line 152
    .line 153
    :goto_5
    if-eqz v9, :cond_5

    .line 154
    .line 155
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    :cond_5
    move v4, v7

    .line 159
    goto :goto_3

    .line 160
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 161
    .line 162
    .line 163
    throw v8

    .line 164
    :cond_7
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 165
    .line 166
    const/16 v3, 0x33

    .line 167
    .line 168
    iget-object v1, v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->c:Ljava/lang/String;

    .line 169
    .line 170
    invoke-direct {v2, v8, v0, v1, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onDownloadInProgressDialogDismissed()V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v6, 0x7

    .line 17
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;Lcom/apple/android/music/download/g;ZLjava/lang/String;ZI)Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 13
    invoke-static {p0, p1, v0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload$default(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 12
    invoke-static {p0, p1, v0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload$default(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;)V
    .locals 8

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p1, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->b:Lcom/apple/android/music/download/g;

    if-nez v0, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$c;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    :goto_0
    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    const v0, 0x7f1406de

    goto :goto_1

    :cond_1
    const v0, 0x7f1406dd

    .line 2
    :goto_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    .line 4
    iget v2, p1, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->a:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 5
    iget p1, p1, Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;->c:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {v2, p1}, [Ljava/lang/Object;

    move-result-object p1

    .line 6
    invoke-virtual {v1, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const-string p1, "getString(...)"

    invoke-static {v5, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->_state:LQj/j0;

    .line 8
    :cond_2
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object p1

    .line 9
    move-object v2, p1

    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    if-eqz v2, :cond_3

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/16 v7, 0xb

    .line 10
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;Lcom/apple/android/music/download/g;ZLjava/lang/String;ZI)Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    move-result-object v0

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    .line 11
    :goto_2
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 16
    iget-object p1, p1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;->b:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    invoke-virtual {p1}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->e()I

    move-result p1

    .line 17
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload(Ljava/lang/String;)V

    return-void
.end method
