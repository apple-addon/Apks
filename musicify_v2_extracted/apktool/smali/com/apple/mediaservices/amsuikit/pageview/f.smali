.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/f;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/f;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/f;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/f;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->h(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)Lkotlin/Unit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
