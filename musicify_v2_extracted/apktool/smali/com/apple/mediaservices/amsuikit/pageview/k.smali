.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field public final synthetic b:Loi/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/k;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/k;->b:Loi/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/k;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/k;->b:Loi/p;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt$PageView$5$2;->b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/p;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
