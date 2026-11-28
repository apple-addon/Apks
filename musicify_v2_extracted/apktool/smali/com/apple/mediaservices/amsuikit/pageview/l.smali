.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

.field public final synthetic c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->a:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/l;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->i(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
