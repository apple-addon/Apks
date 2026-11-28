.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

.field public final synthetic c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->d:Loi/l;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/I;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 8
    .line 9
    invoke-static {v2, p0, v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->k(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
