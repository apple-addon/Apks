.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

    .line 7
    .line 8
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->c:I

    .line 9
    .line 10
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
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->b:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

    .line 11
    .line 12
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->c:I

    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/z;->a:J

    .line 15
    .line 16
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->g(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;ILz0/n;I)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
