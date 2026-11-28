.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->ServiceProductView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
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
.field final synthetic $onAction:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->$onAction:Loi/l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/v;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->invoke(LS/v;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/v;Lz0/n;I)V
    .locals 15

    move-object/from16 v0, p1

    move-object/from16 v12, p2

    const-string v1, "$this$BoxWithConstraints"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v1, p3, 0x6

    if-nez v1, :cond_1

    invoke-interface {v12, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int v1, p3, v1

    goto :goto_1

    :cond_1
    move/from16 v1, p3

    :goto_1
    and-int/lit8 v1, v1, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_3

    invoke-interface {v12}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    invoke-interface {v0}, LS/v;->d()F

    move-result v1

    invoke-interface {v0}, LS/v;->e()F

    move-result v0

    const v2, 0x3ee147ae    # 0.44f

    mul-float/2addr v0, v2

    invoke-static {v1, v0}, LEi/k0;->b(FF)J

    move-result-wide v6

    .line 4
    invoke-static {v12}, LK/i1;->b(Lz0/n;)LK/p1;

    move-result-object v5

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v1, 0x6

    invoke-virtual {v0, v12, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    move-result-wide v3

    .line 6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;

    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->$onAction:Loi/l;

    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$1;-><init>(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/l;)V

    const v1, 0x4f31a42

    const/4 v9, 0x1

    invoke-static {v1, v9, v0, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    .line 7
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;

    iget-object v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;-><init>(JLK/p1;JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)V

    const p0, -0x5f100f48

    invoke-static {p0, v9, v2, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v11

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    move-object v2, v0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    const v13, 0x30000180

    const/16 v14, 0x1fb

    .line 8
    invoke-static/range {v0 .. v14}, Lw0/P3;->a(LO0/i;LH0/h;LH0/h;LH0/h;LH0/h;IJJLS/k1;LH0/h;Lz0/n;II)V

    return-void
.end method
