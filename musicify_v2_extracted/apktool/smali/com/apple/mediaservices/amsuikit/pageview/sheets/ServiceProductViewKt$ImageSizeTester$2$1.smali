.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2;->invoke(Lz0/n;I)V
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
.field final synthetic $artwork:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

.field final synthetic $boxAspectRatio$delegate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $size:J


# direct methods
.method public constructor <init>(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;",
            "Lz0/t0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$size:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$artwork:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$boxAspectRatio$delegate:Lz0/t0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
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

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->invoke(LS/v;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/v;Lz0/n;I)V
    .locals 3

    const-string v0, "$this$BoxWithConstraints"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 p3, p3, 0x13

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p3

    if-nez p3, :cond_2

    goto :goto_1

    .line 2
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_1
    iget-wide v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$size:J

    iget-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$artwork:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

    const/4 v2, 0x0

    invoke-static {v0, v1, p3, p2, v2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->access$ArtworkView-UBP6k7g(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/n;I)V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ImageSizeTester$2$1;->$boxAspectRatio$delegate:Lz0/t0;

    invoke-interface {p1}, LS/v;->d()F

    move-result p2

    invoke-interface {p1}, LS/v;->e()F

    move-result p1

    div-float/2addr p2, p1

    invoke-static {p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->access$ImageSizeTester$lambda$30(Lz0/t0;F)V

    return-void
.end method
