.class public final Lcom/apple/android/music/mli/MLIViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mli/MLIViewModel$a;,
        Lcom/apple/android/music/mli/MLIViewModel$b;,
        Lcom/apple/android/music/mli/MLIViewModel$c;,
        Lcom/apple/android/music/mli/MLIViewModel$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0000\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u008a\u0001\u008b\u0001\u008c\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000c\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001a\u0010\u000eJ\u001d\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001e\u0010\u000eJ#\u0010\"\u001a\u00020\u00082\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00080\u001f\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020\u00082\u0008\u0010$\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008%\u0010\nJ\u0015\u0010(\u001a\u00020\u00082\u0006\u0010\'\u001a\u00020&\u00a2\u0006\u0004\u0008(\u0010)J!\u0010-\u001a\u00020\u00082\u0008\u0010*\u001a\u0004\u0018\u00010\u00062\u0008\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\u0008-\u0010.J\r\u0010/\u001a\u00020\u0008\u00a2\u0006\u0004\u0008/\u0010\u0011J\r\u00100\u001a\u00020\u0008\u00a2\u0006\u0004\u00080\u0010\u0011J!\u00103\u001a\u00020\u00082\u0008\u00101\u001a\u0004\u0018\u00010+2\u0008\u00102\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u00083\u00104J\u0015\u00106\u001a\u00020\u00082\u0006\u00105\u001a\u00020\u0012\u00a2\u0006\u0004\u00086\u00107J#\u00109\u001a\u00020\u00082\u0008\u0010*\u001a\u0004\u0018\u00010\u00062\u0008\u00108\u001a\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0004\u00089\u0010.J\u0017\u0010:\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008:\u0010\u000eJ\u001f\u0010=\u001a\u00020\u00082\u0006\u0010<\u001a\u00020;2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010?\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u001d\u0010C\u001a\u00020\u00082\u000c\u0010B\u001a\u0008\u0012\u0004\u0012\u00020\u00080AH\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\u000f\u0010G\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008G\u0010\u0011J\u0017\u0010J\u001a\u00020\u00082\u0006\u0010I\u001a\u00020HH\u0002\u00a2\u0006\u0004\u0008J\u0010KR\u0016\u0010L\u001a\u00020+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR$\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010N\u001a\u0004\u0008O\u0010F\"\u0004\u0008P\u0010\nR\"\u0010Q\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010@\"\u0004\u0008T\u00107R\u0018\u0010\'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010NR\u001d\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\u00060X8\u0006\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008[\u0010\\R$\u0010]\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010N\u001a\u0004\u0008^\u0010F\"\u0004\u0008_\u0010\nR$\u0010`\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00080\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\"\u0010b\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010M\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\"\u0010g\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010M\u001a\u0004\u0008h\u0010d\"\u0004\u0008i\u0010fR\"\u0010j\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010M\u001a\u0004\u0008k\u0010d\"\u0004\u0008l\u0010fR$\u0010m\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008m\u0010N\u001a\u0004\u0008n\u0010F\"\u0004\u0008o\u0010\nR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010r\u001a\u0004\u0008s\u0010t\"\u0004\u0008u\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008x\u0010y\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010}R\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008~\u0010RR\u0016\u0010\u007f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u007f\u0010RR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0001\u0010\u0082\u0001R!\u0010\u0088\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u00a8\u0006\u008d\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mli/MLIViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "data",
        "",
        "parseData",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/mli/MLIViewModel$a;",
        "listener",
        "startMliWithDelay",
        "(Lcom/apple/android/music/mli/MLIViewModel$a;)V",
        "onNetworkRestarted",
        "onNoNetwork",
        "()V",
        "",
        "hasNetwork",
        "onNetworkStateChanged",
        "(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mli/o;",
        "evaluateStartupAction",
        "()Lcom/apple/android/music/mli/o;",
        "evaluateResumeAction",
        "postInitialTransferBanner",
        "sessionId",
        "startProgressBanner",
        "(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V",
        "startFlow",
        "Lkotlin/Function1;",
        "LQ7/e;",
        "action",
        "setBannerHandler",
        "(Loi/l;)V",
        "params",
        "setServiceAuthParams",
        "Lcom/apple/android/music/mli/MLIViewModel$c;",
        "callback",
        "setCallbacks",
        "(Lcom/apple/android/music/mli/MLIViewModel$c;)V",
        "replyId",
        "",
        "reply",
        "sendCloseButtonClickNotification",
        "(Ljava/lang/String;Ljava/lang/Integer;)V",
        "reset",
        "close",
        "response",
        "replyIdentifier",
        "setSimpleResponse",
        "(Ljava/lang/Integer;Ljava/lang/String;)V",
        "isStarted",
        "notifyLifecycleStarted",
        "(Z)V",
        "payloadReason",
        "presentErrorAlert",
        "startMli",
        "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;",
        "result",
        "showCompletionBanner",
        "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V",
        "shouldShowInitialTransferBanner",
        "()Z",
        "Lkotlin/Function0;",
        "block",
        "whenLibraryReady",
        "(Loi/a;)V",
        "getLang",
        "()Ljava/lang/String;",
        "deleteSessionId",
        "",
        "payload",
        "callBridgeReply",
        "(Ljava/lang/Object;)V",
        "closeReason",
        "I",
        "Ljava/lang/String;",
        "getSessionId",
        "setSessionId",
        "closeButtonWithAlert",
        "Z",
        "getCloseButtonWithAlert",
        "setCloseButtonWithAlert",
        "Lcom/apple/android/music/mli/MLIViewModel$c;",
        "authenticatonSessionFinishedReplyId",
        "closeButtonReplyId",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "postJsLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getPostJsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "metricsRefUrl",
        "getMetricsRefUrl",
        "setMetricsRefUrl",
        "postBannerAction",
        "Loi/l;",
        "songs",
        "getSongs",
        "()I",
        "setSongs",
        "(I)V",
        "albums",
        "getAlbums",
        "setAlbums",
        "callLog",
        "getCallLog",
        "setCallLog",
        "metricsActionUrl",
        "getMetricsActionUrl",
        "setMetricsActionUrl",
        "Lcom/apple/android/music/mli/n;",
        "progressStatus",
        "Lcom/apple/android/music/mli/n;",
        "getProgressStatus",
        "()Lcom/apple/android/music/mli/n;",
        "setProgressStatus",
        "(Lcom/apple/android/music/mli/n;)V",
        "",
        "progress",
        "F",
        "getProgress",
        "()F",
        "setProgress",
        "(F)V",
        "isLifecycleStarted",
        "isInNeedForDelay",
        "LNj/r0;",
        "progressStartBannerTimer",
        "LNj/r0;",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "Companion",
        "b",
        "c",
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

.field public static final Companion:Lcom/apple/android/music/mli/MLIViewModel$b;

.field private static final PROGRESS_START_BANNER_DELAY:J = 0x7d0L

.field private static final TAG:Ljava/lang/String; = "MLIViewModel"

.field private static final parseJson:Lgk/c;

.field private static final replyJson:Lgk/c;


# instance fields
.field private albums:I

.field private authenticatonSessionFinishedReplyId:Ljava/lang/String;

.field private callLog:I

.field private callback:Lcom/apple/android/music/mli/MLIViewModel$c;

.field private closeButtonReplyId:Ljava/lang/String;

.field private closeButtonWithAlert:Z

.field private closeReason:I

.field private isInNeedForDelay:Z

.field private isLifecycleStarted:Z

.field private final mediaApi$delegate:Lai/k;

.field private metricsActionUrl:Ljava/lang/String;

.field private metricsRefUrl:Ljava/lang/String;

.field private postBannerAction:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LQ7/e;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private progress:F

.field private progressStartBannerTimer:LNj/r0;

.field private progressStatus:Lcom/apple/android/music/mli/n;

.field private sessionId:Ljava/lang/String;

.field private songs:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mli/MLIViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mli/MLIViewModel;->Companion:Lcom/apple/android/music/mli/MLIViewModel$b;

    .line 7
    .line 8
    new-instance v0, LQ9/k;

    .line 9
    .line 10
    const/4 v1, 0x6

    .line 11
    invoke-direct {v0, v1}, LQ9/k;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/apple/android/music/mli/MLIViewModel;->parseJson:Lgk/c;

    .line 19
    .line 20
    new-instance v0, Lb0/x1;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-direct {v0, v1}, Lb0/x1;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/apple/android/music/mli/MLIViewModel;->replyJson:Lgk/c;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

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
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeReason:I

    .line 11
    .line 12
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 13
    .line 14
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 18
    .line 19
    new-instance p1, LO4/a;

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    invoke-direct {p1, v0}, LO4/a;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 26
    .line 27
    sget-object p1, Lcom/apple/android/music/mli/n;->UNKNOWN:Lcom/apple/android/music/mli/n;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStatus:Lcom/apple/android/music/mli/n;

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->isLifecycleStarted:Z

    .line 33
    .line 34
    new-instance p1, LRb/f;

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    invoke-direct {p1, v0}, LRb/f;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->mediaApi$delegate:Lai/k;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic a(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel;->startProgressBanner$lambda$12(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$callBridgeReply(Lcom/apple/android/music/mli/MLIViewModel;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->callBridgeReply(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$deleteSessionId(Lcom/apple/android/music/mli/MLIViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mli/MLIViewModel;->deleteSessionId()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getLang(Lcom/apple/android/music/mli/MLIViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getLang()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/mli/MLIViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPostBannerAction$p(Lcom/apple/android/music/mli/MLIViewModel;)Loi/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getProgressStartBannerTimer$p(Lcom/apple/android/music/mli/MLIViewModel;)LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStartBannerTimer:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$isInNeedForDelay$p(Lcom/apple/android/music/mli/MLIViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->isInNeedForDelay:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$setInNeedForDelay$p(Lcom/apple/android/music/mli/MLIViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->isInNeedForDelay:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$showCompletionBanner(Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel;->showCompletionBanner(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$startMli(Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p2, p1, p3}, Lcom/apple/android/music/mli/MLIViewModel;->showCompletionBanner$lambda$6(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->postInitialTransferBanner$lambda$11(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final callBridgeReply(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mli/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel;->replyJson:Lgk/c;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/mli/g;->Companion:Lcom/apple/android/music/mli/g$b;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/mli/g$b;->serializer()Lbk/c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/mli/e;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel;->replyJson:Lgk/c;

    .line 23
    .line 24
    sget-object v1, Lcom/apple/android/music/mli/e;->Companion:Lcom/apple/android/music/mli/e$b;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mli/e$b;->serializer()Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    const-string v0, "javascript:bridgeReply(\'"

    .line 43
    .line 44
    const-string v1, "\');"

    .line 45
    .line 46
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/mli/MLIViewModel;->startMliWithDelay$lambda$3$lambda$2(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final deleteSessionId()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 3
    .line 4
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v1, Lja/Y;->z:LO2/e$a;

    .line 14
    .line 15
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/mli/MLIViewModel$a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mli/MLIViewModel;->postInitialTransferBanner$lambda$11$lambda$9(Lcom/apple/android/music/mli/MLIViewModel$a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mli/MLIViewModel;->replyJson$lambda$15(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/mli/MLIViewModel;->showCompletionBanner$lambda$7(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getLang()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(LQ7/e;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction$lambda$0(LQ7/e;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mli/MLIViewModel;->parseJson$lambda$14(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mli/MLIViewModel;->postInitialTransferBanner$lambda$11$lambda$10(Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->mediaApi_delegate$lambda$1()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final mediaApi_delegate$lambda$1()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final parseJson$lambda$14(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final postBannerAction$lambda$0(LQ7/e;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final postInitialTransferBanner$lambda$11(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 14

    .line 1
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabled()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliEntryUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, p1, Lcom/apple/android/music/mli/MLIViewModel;->metricsActionUrl:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v1, p1, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliEntryBannerTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    new-instance v8, LI/Q;

    .line 43
    .line 44
    const/4 v0, 0x4

    .line 45
    invoke-direct {v8, p0, v0}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    new-instance v9, LCk/h0;

    .line 49
    .line 50
    const/4 p0, 0x6

    .line 51
    invoke-direct {v9, p1, p0}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    iget-object v11, p1, Lcom/apple/android/music/mli/MLIViewModel;->metricsActionUrl:Ljava/lang/String;

    .line 55
    .line 56
    const-string p0, "title"

    .line 57
    .line 58
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, LQ7/e;

    .line 62
    .line 63
    sget-object v3, LQ7/e$a;->MLI_INITIATE_IMPORT:LQ7/e$a;

    .line 64
    .line 65
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const p1, 0x7f1406e6

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    const/4 v7, 0x0

    .line 79
    const/16 v13, 0x520

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v10, 0x0

    .line 83
    const/4 v12, 0x0

    .line 84
    invoke-direct/range {v2 .. v13}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method

.method private static final postInitialTransferBanner$lambda$11$lambda$10(Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 3

    .line 1
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v2, Lja/Y;->s:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method private static final postInitialTransferBanner$lambda$11$lambda$9(Lcom/apple/android/music/mli/MLIViewModel$a;)Lkotlin/Unit;
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/mli/MLIViewModel$a;->t()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    sget-object v1, Lja/Y;->s:LO2/e$a;

    .line 16
    .line 17
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method private final presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->isLifecycleStarted:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->callback:Lcom/apple/android/music/mli/MLIViewModel$c;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/mli/MLIViewModel$c;->h(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private static final replyJson$lambda$15(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->a:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private final shouldShowInitialTransferBanner()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 6
    .line 7
    const-string v0, "context"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lja/b;->a:Lja/b;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, Lja/b;->f:LO2/e$a;

    .line 34
    .line 35
    invoke-virtual {v0, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eq v0, v2, :cond_e

    .line 46
    .line 47
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    goto/16 :goto_9

    .line 54
    .line 55
    :cond_1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-nez p0, :cond_2

    .line 60
    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliShowInitialBanner()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_3
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    sget-object v3, Lja/Y;->s:LO2/e$a;

    .line 83
    .line 84
    invoke-virtual {v0, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/4 v2, 0x1

    .line 95
    if-nez v0, :cond_7

    .line 96
    .line 97
    sget-object v0, LQb/a;->a:LQb/a;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    sget-object v0, Lja/a1;->H:LQj/y0;

    .line 108
    .line 109
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, LO2/e;

    .line 114
    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    sget-object v3, Lja/a1;->v:LO2/e$a;

    .line 118
    .line 119
    invoke-virtual {v0, v3}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/Boolean;

    .line 124
    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    goto :goto_0

    .line 132
    :cond_4
    move v0, v1

    .line 133
    :goto_0
    if-nez v0, :cond_6

    .line 134
    .line 135
    invoke-static {}, LQb/a;->j()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_5

    .line 140
    .line 141
    invoke-static {}, Lja/a1;->d()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_5

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_5
    move v0, v1

    .line 149
    goto :goto_2

    .line 150
    :cond_6
    :goto_1
    move v0, v2

    .line 151
    :goto_2
    if-eqz v0, :cond_7

    .line 152
    .line 153
    move v0, v2

    .line 154
    goto :goto_3

    .line 155
    :cond_7
    move v0, v1

    .line 156
    :goto_3
    if-nez v0, :cond_8

    .line 157
    .line 158
    goto :goto_9

    .line 159
    :cond_8
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    sget-object v3, Lja/Y;->x:LO2/e$a;

    .line 164
    .line 165
    const-string v4, ""

    .line 166
    .line 167
    invoke-virtual {v0, v3, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    if-lez v4, :cond_9

    .line 178
    .line 179
    move v4, v2

    .line 180
    goto :goto_4

    .line 181
    :cond_9
    move v4, v1

    .line 182
    :goto_4
    if-eqz v4, :cond_a

    .line 183
    .line 184
    :try_start_0
    sget-object v3, Ljava/time/temporal/ChronoUnit;->DAYS:Ljava/time/temporal/ChronoUnit;

    .line 185
    .line 186
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->h(Ljava/lang/String;)Ljava/time/LocalDate;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    const-string v5, "now(...)"

    .line 195
    .line 196
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v0, v4}, Ljava/time/temporal/ChronoUnit;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)J

    .line 200
    .line 201
    .line 202
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 203
    goto :goto_5

    .line 204
    :cond_a
    invoke-static {}, Lcom/apple/android/music/utils/i;->g()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {v4, v3, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    const-wide/16 v3, 0x0

    .line 216
    .line 217
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliBannerDays()I

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    if-eqz p0, :cond_b

    .line 226
    .line 227
    move p0, v2

    .line 228
    goto :goto_6

    .line 229
    :cond_b
    move p0, v1

    .line 230
    :goto_6
    if-eqz p0, :cond_c

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_c
    const/4 v0, 0x0

    .line 234
    :goto_7
    if-eqz v0, :cond_d

    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    goto :goto_8

    .line 241
    :cond_d
    const/16 p0, 0x1e

    .line 242
    .line 243
    :goto_8
    int-to-long v5, p0

    .line 244
    cmp-long p0, v3, v5

    .line 245
    .line 246
    if-gtz p0, :cond_e

    .line 247
    .line 248
    return v2

    .line 249
    :catch_0
    :cond_e
    :goto_9
    return v1
.end method

.method private final showCompletionBanner(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 19

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v6, v2, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v9

    .line 13
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getSubtitle()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v10

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getActionString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    new-instance v13, Lcom/apple/android/music/mli/i;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    move-object/from16 v4, p1

    .line 25
    .line 26
    move-object/from16 v3, p2

    .line 27
    .line 28
    move-object v0, v13

    .line 29
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mli/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    new-instance v14, Lcom/apple/android/music/mli/j;

    .line 33
    .line 34
    invoke-direct {v14, v1, v3, v2, v4}, Lcom/apple/android/music/mli/j;-><init>(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, -0x1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    move v1, v0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object v3, Lcom/apple/android/music/mli/MLIViewModel$d;->b:[I

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    aget v1, v3, v1

    .line 49
    .line 50
    :goto_0
    const/4 v3, 0x3

    .line 51
    const/4 v5, 0x2

    .line 52
    const/4 v7, 0x1

    .line 53
    const/4 v8, 0x0

    .line 54
    if-eq v1, v7, :cond_1

    .line 55
    .line 56
    if-eq v1, v5, :cond_3

    .line 57
    .line 58
    if-eq v1, v3, :cond_2

    .line 59
    .line 60
    :cond_1
    move-object v15, v8

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const-string v1, "ReviewNow"

    .line 63
    .line 64
    :goto_1
    move-object v15, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    const-string v1, "OK"

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :goto_2
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v12, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->review:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 74
    .line 75
    if-ne v1, v12, :cond_4

    .line 76
    .line 77
    iget-object v1, v2, Lcom/apple/android/music/mli/MLIViewModel;->metricsActionUrl:Ljava/lang/String;

    .line 78
    .line 79
    move-object/from16 v16, v1

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move-object/from16 v16, v8

    .line 83
    .line 84
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-nez v1, :cond_5

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel$d;->b:[I

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    aget v0, v0, v1

    .line 98
    .line 99
    :goto_4
    if-eq v0, v7, :cond_8

    .line 100
    .line 101
    if-eq v0, v5, :cond_7

    .line 102
    .line 103
    if-eq v0, v3, :cond_6

    .line 104
    .line 105
    :goto_5
    move-object/from16 v17, v8

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_6
    const-string v8, "mli_review"

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_7
    const-string v8, "mli_complete"

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_8
    const-string v8, "mli_error"

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :goto_6
    const-string v0, "title"

    .line 118
    .line 119
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string v0, "desc"

    .line 123
    .line 124
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v0, "actionStr"

    .line 128
    .line 129
    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance v7, LQ7/e;

    .line 133
    .line 134
    sget-object v8, LQ7/e$a;->MLI_COMPLETION:LQ7/e$a;

    .line 135
    .line 136
    const/4 v12, 0x0

    .line 137
    const/16 v18, 0x24

    .line 138
    .line 139
    invoke-direct/range {v7 .. v18}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v6, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method private static final showCompletionBanner$lambda$6(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel$d;->b:[I

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    aget p0, v0, p0

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eq p0, v0, :cond_3

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p0, v0, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p0, v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getItemsToReview()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_4

    .line 28
    .line 29
    invoke-interface {p2}, Lcom/apple/android/music/mli/MLIViewModel$a;->j()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    invoke-static {p0}, Lja/Y;->t(Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2}, Lcom/apple/android/music/mli/MLIViewModel$a;->l()V

    .line 38
    .line 39
    .line 40
    invoke-direct {p1}, Lcom/apple/android/music/mli/MLIViewModel;->deleteSessionId()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mli/MLIViewModel;->reset()V

    .line 45
    .line 46
    .line 47
    invoke-interface {p2}, Lcom/apple/android/music/mli/MLIViewModel$a;->t()V

    .line 48
    .line 49
    .line 50
    :cond_4
    :goto_1
    iget-object p0, p1, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method

.method private static final showCompletionBanner$lambda$7(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->close:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/mli/MLIViewModel$a;->l()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p2}, Lcom/apple/android/music/mli/MLIViewModel;->deleteSessionId()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->start:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 13
    .line 14
    if-ne p0, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/music/mli/MLIViewModel;->reset()V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    invoke-static {}, Lja/Y;->p()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getDismissTitle()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->getDismissSubtitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-interface {p1, p0, p2}, Lcom/apple/android/music/mli/MLIViewModel$a;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object p0, p2, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method

.method private final startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Llb/a;->f()Lmb/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v1, Lmb/b;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Lcom/apple/android/music/mli/MLIViewModel$h;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct {v2, v0, p0, p1, v3}, Lcom/apple/android/music/mli/MLIViewModel$h;-><init>(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private static final startMliWithDelay$lambda$3$lambda$2(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStartBannerTimer:LNj/r0;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0, p2}, Lcom/apple/android/music/mli/MLIViewModel;->startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    if-eqz p3, :cond_1

    .line 10
    .line 11
    instance-of p0, p3, Ljava/util/concurrent/CancellationException;

    .line 12
    .line 13
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private static final startProgressBanner$lambda$12(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iput-object p1, p2, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 13
    .line 14
    iget-object p1, p2, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p0}, Lcom/apple/android/music/mli/MLIViewModel;->startMliWithDelay(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method private final whenLibraryReady(Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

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
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Lcom/apple/android/music/mli/MLIViewModel$j;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/android/music/mli/MLIViewModel$j;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x3

    .line 32
    invoke-static {p0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->isLifecycleStarted:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->callback:Lcom/apple/android/music/mli/MLIViewModel$c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/mli/MLIViewModel$c;->a()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, -0x1

    .line 13
    iput v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeReason:I

    .line 14
    .line 15
    return-void
.end method

.method public final evaluateResumeAction()Lcom/apple/android/music/mli/o;
    .locals 2

    .line 1
    invoke-static {}, Lja/Y;->k()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lja/Y;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/mli/o$c;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/apple/android/music/mli/o$c;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    sget-object p0, Lcom/apple/android/music/mli/o$a;->a:Lcom/apple/android/music/mli/o$a;

    .line 24
    .line 25
    return-object p0
.end method

.method public final evaluateStartupAction()Lcom/apple/android/music/mli/o;
    .locals 11

    .line 1
    invoke-static {}, Lja/Y;->k()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lja/Y;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sget-object v3, Lcom/apple/android/music/mli/o$a;->a:Lcom/apple/android/music/mli/o$a;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/mli/MLIViewModel;->shouldShowInitialTransferBanner()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_8

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/mli/o$b;->a:Lcom/apple/android/music/mli/o$b;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    if-nez v1, :cond_1

    .line 27
    .line 28
    new-instance p0, Lcom/apple/android/music/mli/o$c;

    .line 29
    .line 30
    invoke-direct {p0, v0}, Lcom/apple/android/music/mli/o$c;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    sget-object v1, Lja/Y;->a:Lja/Y;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sget-object v4, Lja/Y;->y:LO2/e$a;

    .line 44
    .line 45
    const-string v5, ""

    .line 46
    .line 47
    invoke-virtual {v2, v4, v5}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    if-nez v5, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :try_start_0
    sget-object v6, Ljava/time/temporal/ChronoUnit;->DAYS:Ljava/time/temporal/ChronoUnit;

    .line 68
    .line 69
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->h(Ljava/lang/String;)Ljava/time/LocalDate;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    const-string v8, "now(...)"

    .line 78
    .line 79
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6, v2, v7}, Ljava/time/temporal/ChronoUnit;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliReviewDays()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const/4 v8, 0x0

    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    move-object v5, v8

    .line 99
    :goto_0
    if-eqz v5, :cond_5

    .line 100
    .line 101
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    goto :goto_1

    .line 106
    :cond_5
    const/16 v2, 0x1e

    .line 107
    .line 108
    :goto_1
    int-to-long v9, v2

    .line 109
    cmp-long v2, v6, v9

    .line 110
    .line 111
    if-lez v2, :cond_6

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v1, v4, v8}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-static {v1}, Lja/Y;->v(Z)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->reset()V

    .line 130
    .line 131
    .line 132
    return-object v3

    .line 133
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 141
    .line 142
    sget-object v2, Lja/Y;->t:LO2/e$a;

    .line 143
    .line 144
    invoke-virtual {p0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_7

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_7
    new-instance p0, Lcom/apple/android/music/mli/o$c;

    .line 158
    .line 159
    invoke-direct {p0, v0}, Lcom/apple/android/music/mli/o$c;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return-object p0

    .line 163
    :catch_0
    :cond_8
    :goto_2
    return-object v3
.end method

.method public final getAlbums()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->albums:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCallLog()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->callLog:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCloseButtonWithAlert()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeButtonWithAlert:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getMetricsActionUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->metricsActionUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricsRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->metricsRefUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPostJsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->progress:F

    .line 2
    .line 3
    return p0
.end method

.method public final getProgressStatus()Lcom/apple/android/music/mli/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStatus:Lcom/apple/android/music/mli/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSessionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSongs()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->songs:I

    .line 2
    .line 3
    return p0
.end method

.method public final notifyLifecycleStarted(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->isLifecycleStarted:Z

    .line 2
    .line 3
    return-void
.end method

.method public final onNetworkRestarted(Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onNetworkStateChanged(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/mli/MLIViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mli/MLIViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mli/MLIViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->f:I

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
    iput v1, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mli/MLIViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mli/MLIViewModel$e;-><init>(Lcom/apple/android/music/mli/MLIViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->f:I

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
    iget-boolean p1, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->c:Z

    .line 37
    .line 38
    iget-object p2, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 41
    .line 42
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object p3, Lja/Y;->a:Lja/Y;

    .line 58
    .line 59
    iput-object p0, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 60
    .line 61
    iput-object p2, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 62
    .line 63
    iput-boolean p1, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->c:Z

    .line 64
    .line 65
    iput v3, v0, Lcom/apple/android/music/mli/MLIViewModel$e;->f:I

    .line 66
    .line 67
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    sget-object v2, Lja/Y;->z:LO2/e$a;

    .line 75
    .line 76
    const-string v3, ""

    .line 77
    .line 78
    invoke-virtual {p3, v2, v3, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    if-ne p3, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/CharSequence;

    .line 86
    .line 87
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    if-nez p3, :cond_4

    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :cond_4
    if-eqz p1, :cond_5

    .line 97
    .line 98
    invoke-virtual {p0, p2}, Lcom/apple/android/music/mli/MLIViewModel;->onNetworkRestarted(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->onNoNetwork()V

    .line 103
    .line 104
    .line 105
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method

.method public final onNoNetwork()V
    .locals 14

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    const v0, 0x7f1406f0

    .line 6
    .line 7
    .line 8
    const-string v1, "getString(...)"

    .line 9
    .line 10
    invoke-static {v0, v1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    const v0, 0x7f1406ef

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    new-instance v2, LQ7/e;

    .line 22
    .line 23
    sget-object v3, LQ7/e$a;->MLI_CONNECTIVITY:LQ7/e$a;

    .line 24
    .line 25
    const/4 v10, 0x0

    .line 26
    const/16 v13, 0x7f4

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    invoke-direct/range {v2 .. v13}, LQ7/e;-><init>(LQ7/e$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Loi/a;Loi/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final parseData(Ljava/lang/String;)V
    .locals 10

    .line 1
    new-instance v1, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v2, LB9/h;

    .line 10
    .line 11
    invoke-direct {v2}, LB9/h;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;-><init>(Landroid/content/Context;LB9/a;)V

    .line 15
    .line 16
    .line 17
    if-eqz p1, :cond_18

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_7

    .line 26
    .line 27
    :cond_0
    sget-object v0, Lcom/apple/android/music/mli/MLIViewModel;->parseJson:Lgk/c;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    sget-object v2, Lcom/apple/android/music/mli/f;->Companion:Lcom/apple/android/music/mli/f$c;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/apple/android/music/mli/f$c;->serializer()Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/apple/android/music/mli/f;

    .line 43
    .line 44
    iget-object v0, p1, Lcom/apple/android/music/mli/f;->a:Lcom/apple/android/music/mli/f$b;

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    iget-object v0, p1, Lcom/apple/android/music/mli/f;->a:Lcom/apple/android/music/mli/f$b;

    .line 50
    .line 51
    const/4 v2, -0x1

    .line 52
    if-nez v0, :cond_1

    .line 53
    .line 54
    move v0, v2

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    sget-object v3, Lcom/apple/android/music/mli/MLIViewModel$d;->a:[I

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    aget v0, v3, v0

    .line 63
    .line 64
    :goto_0
    iget-object v5, p1, Lcom/apple/android/music/mli/f;->c:Ljava/lang/String;

    .line 65
    .line 66
    const/4 v8, 0x3

    .line 67
    const/4 v3, 0x1

    .line 68
    if-eq v0, v3, :cond_17

    .line 69
    .line 70
    iget-object v1, p1, Lcom/apple/android/music/mli/f;->d:Ljava/lang/Integer;

    .line 71
    .line 72
    const/4 v4, 0x4

    .line 73
    const/4 v6, 0x2

    .line 74
    if-eq v0, v6, :cond_10

    .line 75
    .line 76
    if-eq v0, v8, :cond_f

    .line 77
    .line 78
    if-eq v0, v4, :cond_e

    .line 79
    .line 80
    const/4 p1, 0x5

    .line 81
    if-eq v0, p1, :cond_2

    .line 82
    .line 83
    goto/16 :goto_7

    .line 84
    .line 85
    :cond_2
    if-nez v1, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-ne v0, v3, :cond_4

    .line 93
    .line 94
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/mli/MLIViewModel;->presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    :goto_1
    if-nez v1, :cond_5

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-ne v0, v6, :cond_6

    .line 106
    .line 107
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/mli/MLIViewModel;->presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_6
    :goto_2
    if-nez v1, :cond_7

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-ne v0, v8, :cond_8

    .line 119
    .line 120
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/mli/MLIViewModel;->presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_8
    :goto_3
    if-nez v1, :cond_9

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-ne v0, v4, :cond_a

    .line 132
    .line 133
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/mli/MLIViewModel;->presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_a
    :goto_4
    if-nez v1, :cond_b

    .line 138
    .line 139
    goto :goto_5

    .line 140
    :cond_b
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-ne v0, p1, :cond_c

    .line 145
    .line 146
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/mli/MLIViewModel;->presentErrorAlert(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_c
    :goto_5
    if-nez v1, :cond_d

    .line 151
    .line 152
    goto/16 :goto_7

    .line 153
    .line 154
    :cond_d
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    const/16 v0, 0x14

    .line 159
    .line 160
    if-ne p1, v0, :cond_18

    .line 161
    .line 162
    iget-boolean p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->isLifecycleStarted:Z

    .line 163
    .line 164
    if-eqz p1, :cond_18

    .line 165
    .line 166
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIViewModel;->callback:Lcom/apple/android/music/mli/MLIViewModel$c;

    .line 167
    .line 168
    if-eqz p0, :cond_18

    .line 169
    .line 170
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {p0, v5}, Lcom/apple/android/music/mli/MLIViewModel$c;->g(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_e
    iput-object v5, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeButtonReplyId:Ljava/lang/String;

    .line 178
    .line 179
    return-void

    .line 180
    :cond_f
    iput-object v5, p0, Lcom/apple/android/music/mli/MLIViewModel;->authenticatonSessionFinishedReplyId:Ljava/lang/String;

    .line 181
    .line 182
    return-void

    .line 183
    :cond_10
    if-eqz v1, :cond_11

    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    :cond_11
    iput v2, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeReason:I

    .line 190
    .line 191
    iget-object p1, p1, Lcom/apple/android/music/mli/f;->b:Ljava/lang/String;

    .line 192
    .line 193
    if-nez p1, :cond_12

    .line 194
    .line 195
    const-string v0, "null"

    .line 196
    .line 197
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-nez v0, :cond_13

    .line 202
    .line 203
    :cond_12
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 204
    .line 205
    :cond_13
    iget p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeReason:I

    .line 206
    .line 207
    const/4 v0, 0x0

    .line 208
    if-eq p1, v3, :cond_16

    .line 209
    .line 210
    if-eq p1, v6, :cond_15

    .line 211
    .line 212
    if-eq p1, v4, :cond_14

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_14
    invoke-static {v0}, Lja/Y;->v(Z)V

    .line 216
    .line 217
    .line 218
    invoke-static {v3}, Lja/Y;->t(Z)V

    .line 219
    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_15
    sget-object p1, Lcom/apple/android/music/mli/n;->REVIEWED:Lcom/apple/android/music/mli/n;

    .line 223
    .line 224
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStatus:Lcom/apple/android/music/mli/n;

    .line 225
    .line 226
    invoke-static {v0}, Lja/Y;->v(Z)V

    .line 227
    .line 228
    .line 229
    invoke-static {v3}, Lja/Y;->t(Z)V

    .line 230
    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_16
    sget-object p1, Lcom/apple/android/music/mli/n;->REVIEWED:Lcom/apple/android/music/mli/n;

    .line 234
    .line 235
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStatus:Lcom/apple/android/music/mli/n;

    .line 236
    .line 237
    invoke-static {v0}, Lja/Y;->v(Z)V

    .line 238
    .line 239
    .line 240
    invoke-static {v3}, Lja/Y;->t(Z)V

    .line 241
    .line 242
    .line 243
    :goto_6
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->close()V

    .line 244
    .line 245
    .line 246
    return-void

    .line 247
    :cond_17
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    new-instance v0, Lcom/apple/android/music/mli/MLIViewModel$f;

    .line 252
    .line 253
    iget-object v2, p1, Lcom/apple/android/music/mli/f;->f:Ljava/lang/String;

    .line 254
    .line 255
    iget-object v3, p1, Lcom/apple/android/music/mli/f;->g:Ljava/lang/String;

    .line 256
    .line 257
    iget-object v4, p1, Lcom/apple/android/music/mli/f;->e:Ljava/lang/String;

    .line 258
    .line 259
    const/4 v7, 0x0

    .line 260
    move-object v6, p0

    .line 261
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/mli/MLIViewModel$f;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lkotlin/coroutines/Continuation;)V

    .line 262
    .line 263
    .line 264
    const/4 p0, 0x0

    .line 265
    invoke-static {v9, p0, p0, v0, v8}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 266
    .line 267
    .line 268
    :cond_18
    :goto_7
    return-void
.end method

.method public final postInitialTransferBanner(Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 2

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, LSa/a0;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {p1, v0, v1, p0}, LSa/a0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->whenLibraryReady(Loi/a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final reset()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    new-instance v3, Lcom/apple/android/music/mli/MLIViewModel$g;

    .line 11
    .line 12
    invoke-direct {v3, v0, p0, v1}, Lcom/apple/android/music/mli/MLIViewModel$g;-><init>(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v2, v1, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final sendCloseButtonClickNotification(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/mli/MLIViewModel;->setSimpleResponse(Ljava/lang/Integer;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setAlbums(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->albums:I

    .line 2
    .line 3
    return-void
.end method

.method public final setBannerHandler(Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LQ7/e;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->postBannerAction:Loi/l;

    .line 7
    .line 8
    return-void
.end method

.method public final setCallLog(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->callLog:I

    .line 2
    .line 3
    return-void
.end method

.method public final setCallbacks(Lcom/apple/android/music/mli/MLIViewModel$c;)V
    .locals 1

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->callback:Lcom/apple/android/music/mli/MLIViewModel$c;

    .line 7
    .line 8
    return-void
.end method

.method public final setCloseButtonWithAlert(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->closeButtonWithAlert:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setMetricsActionUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->metricsActionUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setMetricsRefUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->metricsRefUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setProgress(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->progress:F

    .line 2
    .line 3
    return-void
.end method

.method public final setProgressStatus(Lcom/apple/android/music/mli/n;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStatus:Lcom/apple/android/music/mli/n;

    .line 7
    .line 8
    return-void
.end method

.method public final setServiceAuthParams(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->authenticatonSessionFinishedReplyId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/mli/g;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/mli/g;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/mli/g$c;

    .line 11
    .line 12
    invoke-direct {v1}, Lcom/apple/android/music/mli/g$c;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

    .line 16
    .line 17
    const-string v2, "?"

    .line 18
    .line 19
    invoke-static {v2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, v1, Lcom/apple/android/music/mli/g$c;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->authenticatonSessionFinishedReplyId:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p1, v0, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->callBridgeReply(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final setSessionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSimpleResponse(Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mli/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mli/e;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    iput-object p1, v0, Lcom/apple/android/music/mli/e;->a:Ljava/lang/Integer;

    .line 14
    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    const-string p2, ""

    .line 18
    .line 19
    :cond_1
    iput-object p2, v0, Lcom/apple/android/music/mli/e;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->callBridgeReply(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setSongs(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mli/MLIViewModel;->songs:I

    .line 2
    .line 3
    return-void
.end method

.method public final startFlow(Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 3

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabled()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_4

    .line 26
    .line 27
    sget-object v1, LQb/a;->a:LQb/a;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, LQb/a;->h()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMliKBArticleLink()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, p0}, Lcom/apple/android/music/mli/MLIViewModel$a;->C(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/mli/MLIViewModel$a;->m()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-static {}, Lja/Y;->k()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    invoke-interface {p1}, Lcom/apple/android/music/mli/MLIViewModel$a;->t()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    invoke-static {}, Lja/Y;->p()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-interface {p1}, Lcom/apple/android/music/mli/MLIViewModel$a;->j()V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->startProgressBanner(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    invoke-interface {p1}, Lcom/apple/android/music/mli/MLIViewModel$a;->m()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final startMliWithDelay(Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 6

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mli/MLIViewModel;->sessionId:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    sget-object v2, Lja/Y;->t:LO2/e$a;

    .line 22
    .line 23
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    invoke-static {v1}, Lja/Y;->v(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStartBannerTimer:LNj/r0;

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Lcom/apple/android/music/mli/MLIViewModel$i;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-direct {v3, p0, v0, v4}, Lcom/apple/android/music/mli/MLIViewModel$i;-><init>(Lcom/apple/android/music/mli/MLIViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    const/4 v5, 0x3

    .line 54
    invoke-static {v2, v4, v4, v3, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    new-instance v3, Lcom/apple/android/music/mli/h;

    .line 59
    .line 60
    invoke-direct {v3, p0, v0, p1}, Lcom/apple/android/music/mli/h;-><init>(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v3}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 64
    .line 65
    .line 66
    iput-object v2, p0, Lcom/apple/android/music/mli/MLIViewModel;->progressStartBannerTimer:LNj/r0;

    .line 67
    .line 68
    :cond_1
    if-nez v0, :cond_2

    .line 69
    .line 70
    invoke-direct {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->startMli(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-static {v1}, Lja/Y;->t(Z)V

    .line 74
    .line 75
    .line 76
    :cond_3
    return-void
.end method

.method public final startProgressBanner(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 2

    .line 1
    const-string v0, "sessionId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance p2, LO/y;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {p2, v0, p1, p0, v1}, LO/y;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, p2}, Lcom/apple/android/music/mli/MLIViewModel;->whenLibraryReady(Loi/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
