.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

.field public final synthetic b:I

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Loi/a;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->e:Loi/a;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->e:Loi/a;

    .line 11
    .line 12
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->f:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->a:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 15
    .line 16
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->b:I

    .line 17
    .line 18
    iget-boolean v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->c:Z

    .line 19
    .line 20
    iget-boolean v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/t;->d:Z

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;ILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
