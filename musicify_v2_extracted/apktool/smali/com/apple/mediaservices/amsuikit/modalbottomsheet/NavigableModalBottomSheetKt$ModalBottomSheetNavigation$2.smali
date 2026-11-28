.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->ModalBottomSheetNavigation(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V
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
.field final synthetic $$dirty:I

.field final synthetic $currentPage:Ljava/lang/Comparable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TPageState;"
        }
    .end annotation
.end field

.field final synthetic $pageContent:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "TPageState;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Comparable;ILoi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;I",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$currentPage:Ljava/lang/Comparable;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$$dirty:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$pageContent:Loi/q;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 3

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$currentPage:Ljava/lang/Comparable;

    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;

    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$pageContent:Loi/q;

    iget v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$$dirty:I

    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;-><init>(Loi/q;I)V

    const v1, -0x1164cfa8

    const/4 v2, 0x1

    invoke-static {v1, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->$$dirty:I

    shr-int/lit8 p0, p0, 0x3

    and-int/lit8 p0, p0, 0x8

    or-int/lit8 p0, p0, 0x30

    invoke-static {p2, v0, p1, p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigationSheet(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V

    return-void
.end method
