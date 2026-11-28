.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;->invoke(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
        "TPageState;>;",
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
.field final synthetic $modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;"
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

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Loi/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal<",
            "TPageState;TR;>;",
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
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$pageView:Loi/r;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->invoke(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;Lz0/n;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
            "TPageState;>;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string v0, "page"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr p3, v0

    :cond_2
    and-int/lit8 p3, p3, 0x13

    const/16 v0, 0x12

    if-ne p3, v0, :cond_4

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p3

    if-nez p3, :cond_3

    goto :goto_2

    .line 2
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    :cond_4
    :goto_2
    new-instance p3, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$state:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;

    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$modal:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;

    invoke-direct {p3, v0, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;)V

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$4;->$pageView:Loi/r;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->getState()Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p0, p3, p1, p2, v0}, Loi/r;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
