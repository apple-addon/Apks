.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field public final synthetic c:LNj/G;

.field public final synthetic d:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

.field public final synthetic e:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->d:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->d:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->e:Loi/l;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/r;->c:LNj/G;

    .line 10
    .line 11
    invoke-static {v2, v3, p0, v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->h(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
