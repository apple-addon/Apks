.class final Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;Loi/p;Loi/p;LO0/i;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
        ">;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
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
.field final synthetic $onLegacyWebView:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Loi/p<",
            "-",
            "Ljava/net/URL;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->$onLegacyWebView:Loi/p;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LH/q;)LH/b0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->invoke$lambda$1$lambda$0(LH/q;)LH/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(LH/q;)LH/b0;
    .locals 2

    .line 1
    const-string v0, "$this$AnimatedContent"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-static {p0, v0}, LH/p0;->e(LI/E;I)LH/N0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {p0, v0}, LH/p0;->f(LI/E;I)LH/P0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget v0, LH/c;->b:I

    .line 17
    .line 18
    new-instance v0, LH/b0;

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    check-cast p3, Lz0/n;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->invoke(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string p4, "$this$NavigableModalBottomSheet"

    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "bottomSheetState"

    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->getDisplayPage()Lz0/D1;

    move-result-object p4

    invoke-interface {p4}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p4

    move-object v0, p4

    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    .line 3
    sget-object p4, LO0/i$a;->a:LO0/i$a;

    .line 4
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v2, 0x6

    invoke-virtual {v1, p3, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    move-result-wide v1

    .line 5
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    invoke-static {p4, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v1

    const p4, 0x6e3c21fe

    .line 6
    invoke-interface {p3, p4}, Lz0/n;->P(I)V

    .line 7
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p4

    .line 8
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p4, v2, :cond_0

    .line 9
    new-instance p4, Lcom/apple/mediaservices/amsuikit/pageview/e;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-interface {p3, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 11
    :cond_0
    move-object v2, p4

    check-cast v2, Loi/l;

    invoke-interface {p3}, Lz0/n;->J()V

    .line 12
    new-instance p4, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;

    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5;->$onLegacyWebView:Loi/p;

    invoke-direct {p4, p1, v3, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;)V

    const p0, -0x1f0ab140

    const/4 p1, 0x1

    invoke-static {p0, p1, p4, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    const v8, 0x180180

    const/16 v9, 0x38

    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    return-void
.end method
