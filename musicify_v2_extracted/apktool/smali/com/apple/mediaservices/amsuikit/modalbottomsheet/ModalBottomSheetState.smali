.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;,
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;,
        Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;
    }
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
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0007\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u00022\u00020\u0003:\u0003%&\'B;\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JK\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J]\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0016\u001a\u00028\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\u0014\u0008\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u00082\u0010\u0008\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ!\u0010\u0017\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\u00a2\u0006\u0004\u0008\u0017\u0010\u001dR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R#\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r0!8F\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\u00a8\u0006("
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "PageState",
        "R",
        "",
        "initialPage",
        "",
        "allowDismiss",
        "enableBackButton",
        "Lkotlin/Function1;",
        "",
        "onClose",
        "<init>",
        "(Ljava/lang/Object;ZZLoi/l;)V",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "modal",
        "remove$AMSUIKit_release",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z",
        "remove",
        "isLastPage",
        "()Z",
        "currentModal",
        "()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "page",
        "addModal",
        "(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;",
        "beforeModalClose",
        "createModal",
        "(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V",
        "LM0/q;",
        "_modals",
        "LM0/q;",
        "",
        "getModals",
        "()Ljava/util/List;",
        "modals",
        "PageWithState",
        "BeforeModalClose",
        "Modal",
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
.field public static final $stable:I


# instance fields
.field private final _modals:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;ZZLoi/l;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;ZZ",
            "Loi/l<",
            "-TR;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "onClose"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 2
    new-instance p1, LM0/q;

    invoke-direct {p1}, LM0/q;-><init>()V

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    const/4 v7, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x10

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;-><init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;ILkotlin/jvm/internal/g;)V

    filled-new-array {v0}, [Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    move-result-object p1

    .line 4
    new-instance p2, LM0/q;

    invoke-direct {p2}, LM0/q;-><init>()V

    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    invoke-virtual {p2, p1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    move-object p1, p2

    .line 5
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZZLoi/l;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x1

    if-eqz p6, :cond_0

    move p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 6
    new-instance p4, LCk/o;

    const/4 p5, 0x5

    invoke-direct {p4, p5}, LCk/o;-><init>(I)V

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;-><init>(Ljava/lang/Object;ZZLoi/l;)V

    return-void
.end method

.method private static final _init_$lambda$0(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic a(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->addModal$lambda$2(Ljava/lang/Object;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic addModal$default(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Ljava/lang/Object;ZZLoi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 13
    .line 14
    if-eqz p5, :cond_2

    .line 15
    .line 16
    new-instance p4, LAa/g;

    .line 17
    .line 18
    const/4 p5, 0x6

    .line 19
    invoke-direct {p4, p5}, LAa/g;-><init>(I)V

    .line 20
    .line 21
    .line 22
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->addModal(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method private static final addModal$lambda$2(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->createModal$lambda$3(Ljava/lang/Object;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_init_$lambda$0(Ljava/lang/Object;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic createModal$default(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 1

    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p7, :cond_0

    .line 5
    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    move p3, v0

    .line 12
    :cond_1
    and-int/lit8 p7, p6, 0x8

    .line 13
    .line 14
    if-eqz p7, :cond_2

    .line 15
    .line 16
    new-instance p4, LI/a1;

    .line 17
    .line 18
    const/4 p7, 0x7

    .line 19
    invoke-direct {p4, p7}, LI/a1;-><init>(I)V

    .line 20
    .line 21
    .line 22
    :cond_2
    and-int/lit8 p6, p6, 0x10

    .line 23
    .line 24
    if-eqz p6, :cond_3

    .line 25
    .line 26
    const/4 p5, 0x0

    .line 27
    :cond_3
    invoke-virtual/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->createModal(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method private static final createModal$lambda$3(Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final addModal(Ljava/lang/Object;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;ZZ",
            "Loi/l<",
            "-TR;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation

    const-string v0, "onClose"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v2, p1

    move v3, p2

    move v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;-><init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;ILkotlin/jvm/internal/g;)V

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    invoke-virtual {p0, v1}, LM0/q;->add(Ljava/lang/Object;)Z

    return-object v1
.end method

.method public final addModal(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;)V"
        }
    .end annotation

    const-string v0, "modal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    invoke-virtual {p0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final createModal(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;ZZ",
            "Loi/l<",
            "-TR;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose<",
            "TR;>;)",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation

    .line 1
    const-string p0, "onClose"

    .line 2
    .line 3
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;-><init>(Ljava/lang/Object;ZZLoi/l;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$BeforeModalClose;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final currentModal()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 2
    .line 3
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getModals()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isLastPage()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LM0/q;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-gtz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, LM0/q;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-le v0, v1, :cond_1

    .line 19
    .line 20
    return v2

    .line 21
    :cond_1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 22
    .line 23
    invoke-virtual {p0, v2}, LM0/q;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->getNumberOfPages()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-le p0, v1, :cond_2

    .line 34
    .line 35
    return v2

    .line 36
    :cond_2
    return v1
.end method

.method public final remove$AMSUIKit_release(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "modal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, LM0/q;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-le v0, v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return v2

    .line 22
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->_modals:LM0/q;

    .line 23
    .line 24
    invoke-virtual {p0, v2}, LM0/q;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method
