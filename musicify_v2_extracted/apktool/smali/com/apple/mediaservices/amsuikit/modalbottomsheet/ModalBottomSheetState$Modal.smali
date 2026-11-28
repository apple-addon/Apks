.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Modal"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<PageState:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000*\u0004\u0008\u0002\u0010\u0001*\u0004\u0008\u0003\u0010\u00022\u00020\u0003BG\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\u0008\u0012\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0003H\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\t2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00028\u00030\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0019R\u001c\u0010\u000c\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u001aR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u001d\u001a\u0004\u0008#\u0010\u001f\"\u0004\u0008$\u0010!R\u001a\u0010&\u001a\u0008\u0012\u0004\u0012\u00028\u00020%8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R \u0010*\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020)0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010\u001dR\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010\u001dR \u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R\u001a\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u00050(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u0010\u001dR \u00105\u001a\u0008\u0012\u0004\u0012\u00020\u00050/8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00085\u00101\u001a\u0004\u00086\u00103R \u00108\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020)0/8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u00103R\u0011\u0010<\u001a\u0002098F\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;\u00a8\u0006="
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "PageState",
        "R",
        "",
        "page",
        "",
        "allowDismiss",
        "enableBackButton",
        "Lkotlin/Function1;",
        "",
        "onClose",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;",
        "beforeModalClose",
        "<init>",
        "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V",
        "result",
        "startClosing",
        "(Ljava/lang/Object;)V",
        "requestClose$AMSUIKit_release",
        "requestClose",
        "addPage",
        "Lkotlin/Function0;",
        "onModalDismiss",
        "popPage",
        "(Loi/a;)V",
        "Loi/l;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;",
        "<set-?>",
        "allowDismiss$delegate",
        "Lz0/t0;",
        "getAllowDismiss",
        "()Z",
        "setAllowDismiss",
        "(Z)V",
        "enableBackButton$delegate",
        "getEnableBackButton",
        "setEnableBackButton",
        "Lbi/l;",
        "backStack",
        "Lbi/l;",
        "Lz0/t0;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;",
        "_currentPage",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "closeRequested",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "_isCloseRequested",
        "Lz0/D1;",
        "isCloseRequested",
        "Lz0/D1;",
        "isCloseRequested$AMSUIKit_release",
        "()Lz0/D1;",
        "_isClosing",
        "isClosing",
        "isClosing$AMSUIKit_release",
        "getCurrentPage$AMSUIKit_release",
        "currentPage",
        "",
        "getNumberOfPages",
        "()I",
        "numberOfPages",
        "AMSUIKit_release"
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


# instance fields
.field private final _currentPage:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
            "TPageState;>;>;"
        }
    .end annotation
.end field

.field private final _isCloseRequested:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isClosing:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final allowDismiss$delegate:Lz0/t0;

.field private final backStack:Lbi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbi/l<",
            "TPageState;>;"
        }
    .end annotation
.end field

.field private final beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose<",
            "TR;>;"
        }
    .end annotation
.end field

.field private final closeRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final enableBackButton$delegate:Lz0/t0;

.field private final isCloseRequested:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isClosing:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final onClose:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TR;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;ZZ",
            "Loi/l<",
            "-TR;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose<",
            "TR;>;)V"
        }
    .end annotation

    const-string v0, "onClose"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->onClose:Loi/l;

    .line 3
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    .line 4
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->allowDismiss$delegate:Lz0/t0;

    .line 5
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->enableBackButton$delegate:Lz0/t0;

    .line 6
    new-instance p2, Lbi/l;

    invoke-direct {p2}, Lbi/l;-><init>()V

    .line 7
    invoke-virtual {p2, p1}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 8
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 9
    new-instance p2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;-><init>(Ljava/lang/Object;I)V

    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_currentPage:Lz0/t0;

    .line 10
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->closeRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_isCloseRequested:Lz0/t0;

    .line 12
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isCloseRequested:Lz0/D1;

    .line 13
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_isClosing:Lz0/t0;

    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isClosing:Lz0/D1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;-><init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->startClosing$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final startClosing(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->beforeModalClose:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_isClosing:Lz0/t0;

    .line 6
    .line 7
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;->getScope()LNj/G;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, v0, p1, v3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal$startClosing$1;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x3

    .line 24
    invoke-static {v1, v3, v3, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, LR4/i;

    .line 29
    .line 30
    const/16 v1, 0xa

    .line 31
    .line 32
    invoke-direct {v0, p0, v1}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final startClosing$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_isClosing:Lz0/t0;

    .line 2
    .line 3
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method


# virtual methods
.method public final addPage(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 4
    .line 5
    invoke-virtual {v1}, Lbi/l;->d()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_currentPage:Lz0/t0;

    .line 18
    .line 19
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final getAllowDismiss()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->allowDismiss$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getCurrentPage$AMSUIKit_release()Lz0/D1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
            "TPageState;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_currentPage:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEnableBackButton()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->enableBackButton$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getNumberOfPages()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbi/l;->d()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isCloseRequested$AMSUIKit_release()Lz0/D1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isCloseRequested:Lz0/D1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isClosing$AMSUIKit_release()Lz0/D1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isClosing:Lz0/D1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final popPage(Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+TR;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onModalDismiss"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 7
    .line 8
    invoke-virtual {v0}, Lbi/l;->d()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-gt v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->requestClose$AMSUIKit_release(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 24
    .line 25
    invoke-virtual {p1}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_currentPage:Lz0/t0;

    .line 29
    .line 30
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 33
    .line 34
    invoke-virtual {v2}, Lbi/l;->last()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->backStack:Lbi/l;

    .line 39
    .line 40
    invoke-virtual {p0}, Lbi/l;->d()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    sub-int/2addr p0, v1

    .line 45
    invoke-direct {v0, v2, p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final requestClose$AMSUIKit_release(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->closeRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->_isCloseRequested:Lz0/t0;

    .line 15
    .line 16
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    :try_start_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->onClose:Loi/l;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->startClosing(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->startClosing(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final setAllowDismiss(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->allowDismiss$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setEnableBackButton(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->enableBackButton$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
