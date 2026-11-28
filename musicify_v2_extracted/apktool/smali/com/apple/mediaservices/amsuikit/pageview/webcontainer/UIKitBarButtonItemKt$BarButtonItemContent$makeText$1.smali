.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->BarButtonItemContent(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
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
.field final synthetic $isBold:Z

.field final synthetic $textColor:J

.field final synthetic $title:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLjava/lang/String;J)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$isBold:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$title:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$textColor:J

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
    check-cast p1, LO0/i;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->invoke(LO0/i;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LO0/i;Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "modifier"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v3, p3, 0x6

    if-nez v3, :cond_1

    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p3, v3

    goto :goto_1

    :cond_1
    move/from16 v3, p3

    :goto_1
    and-int/lit8 v4, v3, 0x13

    const/16 v5, 0x12

    if-ne v4, v5, :cond_3

    invoke-interface {v2}, Lz0/n;->j()Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    iget-boolean v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$isBold:Z

    const/4 v5, 0x6

    if-eqz v4, :cond_4

    const v4, -0x40a62a46

    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 4
    sget-object v4, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    invoke-virtual {v4, v2, v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v4

    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getBodyEmph()Lz1/X;

    move-result-object v4

    .line 5
    invoke-interface {v2}, Lz0/n;->J()V

    :goto_3
    move-object/from16 v20, v4

    goto :goto_4

    :cond_4
    const v4, -0x40a4f8a2

    .line 6
    invoke-interface {v2, v4}, Lz0/n;->P(I)V

    .line 7
    sget-object v4, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    invoke-virtual {v4, v2, v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v4

    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getBody()Lz1/X;

    move-result-object v4

    .line 8
    invoke-interface {v2}, Lz0/n;->J()V

    goto :goto_3

    .line 9
    :goto_4
    iget-object v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$title:Ljava/lang/String;

    iget-wide v5, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$makeText$1;->$textColor:J

    shl-int/lit8 v0, v3, 0x3

    and-int/lit8 v22, v0, 0x70

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object v0, v4

    move-wide v2, v5

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0x1fff8

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    return-void
.end method
