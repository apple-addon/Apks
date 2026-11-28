.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

.field public final synthetic c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->d:Loi/l;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/l;->c:Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 10
    .line 11
    invoke-static {v1, v2, p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->f(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Loi/l;Ljava/lang/String;)Lkotlin/Unit;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
