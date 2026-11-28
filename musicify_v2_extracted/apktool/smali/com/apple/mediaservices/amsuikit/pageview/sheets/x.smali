.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Loi/l;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->c:Loi/l;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v5

    .line 10
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->c:Loi/l;

    .line 11
    .line 12
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->d:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/x;->b:Loi/a;

    .line 17
    .line 18
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;Loi/a;Loi/l;ILz0/n;I)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
