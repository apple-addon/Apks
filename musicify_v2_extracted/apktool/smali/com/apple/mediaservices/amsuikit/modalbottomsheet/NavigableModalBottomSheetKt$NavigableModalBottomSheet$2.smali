.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $modifier:LO0/i;

.field final synthetic $onClose:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $onModalDismiss:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "TR;>;"
        }
    .end annotation
.end field

.field final synthetic $pageView:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "TPageState;TR;>;TPageState;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $rootSheetState:LI/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;LI/b0;Loi/a;LO0/i;Loi/a;Loi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Loi/a<",
            "+TR;>;",
            "Loi/r<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "TPageState;TR;>;-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$rootSheetState:LI/b0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$onClose:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$modifier:LO0/i;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$onModalDismiss:Loi/a;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$pageView:Loi/r;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->invoke$lambda$4$lambda$3$lambda$2(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3$lambda$2(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->getEnableBackButton()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->getAllowDismiss()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->isLastPage()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->currentModal()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->popPage(Loi/a;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v5, p1

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-interface {v5}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->getModals()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    iget-object v8, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$rootSheetState:LI/b0;

    iget-object v12, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    iget-object v13, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$onClose:Loi/a;

    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$modifier:LO0/i;

    iget-object v15, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$onModalDismiss:Loi/a;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->$pageView:Loi/r;

    .line 4
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v1, 0x0

    move v3, v1

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v17, v3, 0x1

    if-ltz v3, :cond_9

    move-object v10, v4

    check-cast v10, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 5
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->getCurrentPage$AMSUIKit_release()Lz0/D1;

    move-result-object v4

    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    const v7, -0x1c6df81d

    invoke-interface {v5, v7}, Lz0/n;->P(I)V

    if-nez v3, :cond_2

    move-object v11, v8

    goto :goto_2

    .line 6
    :cond_2
    invoke-static {v5, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->makeSheetState(Lz0/n;I)LI/b0;

    move-result-object v3

    move-object v11, v3

    .line 7
    :goto_2
    invoke-interface {v5}, Lz0/n;->J()V

    .line 8
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isClosing$AMSUIKit_release()Lz0/D1;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    .line 9
    iget-object v7, v11, LI/b0;->c:Lz0/C0;

    .line 10
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v7

    .line 11
    iget-object v9, v11, LI/b0;->b:Lz0/C0;

    .line 12
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v9

    const v14, -0x48fade91

    .line 13
    invoke-interface {v5, v14}, Lz0/n;->P(I)V

    invoke-interface {v5, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v14

    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v18

    or-int v14, v14, v18

    invoke-interface {v5, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v18

    or-int v14, v14, v18

    invoke-interface {v5, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v18

    or-int v14, v14, v18

    .line 14
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v1

    .line 15
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v14, :cond_3

    if-ne v1, v6, :cond_4

    :cond_3
    move-object v1, v9

    goto :goto_3

    :cond_4
    move-object/from16 v19, v9

    move-object v9, v1

    move-object/from16 v1, v19

    goto :goto_4

    .line 16
    :goto_3
    new-instance v9, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;

    const/4 v14, 0x0

    invoke-direct/range {v9 .. v14}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;LI/b0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 17
    invoke-interface {v5, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 18
    :goto_4
    check-cast v9, Loi/p;

    invoke-interface {v5}, Lz0/n;->J()V

    invoke-static {v3, v7, v1, v9, v5}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;->isClosing$AMSUIKit_release()Lz0/D1;

    move-result-object v1

    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v1

    const v3, -0x615d173a

    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    invoke-interface {v5, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v3

    invoke-interface {v5, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v3, v7

    .line 20
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_5

    if-ne v7, v6, :cond_6

    .line 21
    :cond_5
    new-instance v7, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1;

    const/4 v3, 0x0

    invoke-direct {v7, v10, v11, v3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$2$1;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;LI/b0;Lkotlin/coroutines/Continuation;)V

    .line 22
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 23
    :cond_6
    check-cast v7, Loi/p;

    invoke-interface {v5}, Lz0/n;->J()V

    invoke-static {v1, v7, v5}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v1, -0x6815fd56

    .line 24
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    invoke-interface {v5, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {v5, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-interface {v5, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    .line 25
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_7

    if-ne v3, v6, :cond_8

    .line 26
    :cond_7
    new-instance v3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/m;

    invoke-direct {v3, v10, v12, v15}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/m;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;)V

    .line 27
    invoke-interface {v5, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 28
    :cond_8
    check-cast v3, Loi/a;

    invoke-interface {v5}, Lz0/n;->J()V

    .line 29
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;

    invoke-direct {v1, v12, v10, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Loi/r;)V

    const v6, -0x77135495

    const/4 v7, 0x1

    invoke-static {v6, v7, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v1

    const/16 v6, 0x6000

    const/4 v7, 0x0

    move-object v9, v4

    move-object v4, v1

    move-object v1, v9

    move-object v9, v0

    move-object v0, v11

    const/4 v10, 0x0

    .line 30
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->ModalBottomSheetNavigation(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V

    move-object/from16 v5, p1

    move-object v0, v9

    move v1, v10

    move/from16 v3, v17

    goto/16 :goto_1

    .line 31
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    const/4 v3, 0x0

    throw v3

    :cond_a
    return-void
.end method
