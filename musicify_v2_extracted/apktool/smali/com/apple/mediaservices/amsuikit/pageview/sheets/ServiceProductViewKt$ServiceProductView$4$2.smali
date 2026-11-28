.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4;->invoke(LS/v;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/R0;",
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
.field final synthetic $artworkSize:J

.field final synthetic $background:J

.field final synthetic $serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

.field final synthetic $verticalScroll:LK/p1;


# direct methods
.method public constructor <init>(JLK/p1;JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$background:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$verticalScroll:LK/p1;

    .line 4
    .line 5
    iput-wide p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$artworkSize:J

    .line 6
    .line 7
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/R0;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->invoke(LS/R0;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/R0;Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v8, p2

    const-string v2, "padding"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x6

    if-nez v2, :cond_1

    invoke-interface {v8, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v2, v2, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_3

    invoke-interface {v8}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    const/high16 v12, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v11, v12}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v2

    .line 5
    iget-wide v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$background:J

    .line 6
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    invoke-static {v2, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v2

    .line 7
    iget-object v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$verticalScroll:LK/p1;

    const/4 v4, 0x1

    .line 8
    invoke-static {v2, v3, v4, v4}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    move-result-object v2

    .line 9
    invoke-static {v2, v1}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    move-result-object v1

    .line 10
    iget-wide v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$artworkSize:J

    iget-object v13, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt$ServiceProductView$4$2;->$serviceProduct:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;

    .line 11
    sget-object v0, LS/e;->c:LS/e$l;

    .line 12
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    const/4 v5, 0x0

    .line 13
    invoke-static {v0, v4, v8, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v6

    .line 14
    invoke-interface {v8}, Lz0/n;->m()J

    move-result-wide v9

    .line 15
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 16
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    move-result-object v9

    .line 17
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 18
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 20
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    move-result-object v14

    if-eqz v14, :cond_8

    .line 21
    invoke-interface {v8}, Lz0/n;->G()V

    .line 22
    invoke-interface {v8}, Lz0/n;->g()Z

    move-result v14

    if-eqz v14, :cond_4

    .line 23
    invoke-interface {v8, v10}, Lz0/n;->H(Loi/a;)V

    goto :goto_3

    .line 24
    :cond_4
    invoke-interface {v8}, Lz0/n;->r()V

    .line 25
    :goto_3
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 26
    invoke-static {v6, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 27
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 28
    invoke-static {v9, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    .line 30
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 31
    invoke-static {v8, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 32
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 33
    invoke-static {v8, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    const/16 p0, 0x0

    .line 34
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 35
    invoke-static {v1, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 36
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getArtwork()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;

    move-result-object v1

    invoke-static {v2, v3, v1, v8, v5}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceProductViewKt;->access$ArtworkView-UBP6k7g(JLcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Lz0/n;I)V

    const/16 v1, 0x2c

    int-to-float v1, v1

    const/16 v2, 0xf

    int-to-float v2, v2

    const/16 v3, 0x10

    int-to-float v3, v3

    .line 37
    invoke-static {v11, v1, v2, v1, v3}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    move-result-object v1

    .line 38
    invoke-static {v0, v4, v8, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v0

    .line 39
    invoke-interface {v8}, Lz0/n;->m()J

    move-result-wide v3

    .line 40
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 41
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    move-result-object v4

    .line 42
    invoke-static {v1, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 43
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    move-result-object v5

    if-eqz v5, :cond_7

    .line 44
    invoke-interface {v8}, Lz0/n;->G()V

    .line 45
    invoke-interface {v8}, Lz0/n;->g()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 46
    invoke-interface {v8, v10}, Lz0/n;->H(Loi/a;)V

    goto :goto_4

    .line 47
    :cond_5
    invoke-interface {v8}, Lz0/n;->r()V

    .line 48
    :goto_4
    invoke-static {v0, v14, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 49
    invoke-static {v4, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v3, v8, v9, v8, v7}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 51
    invoke-static {v1, v15, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 52
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getTitle()Ljava/lang/String;

    move-result-object v0

    .line 53
    sget-object v14, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v15, 0x6

    invoke-virtual {v14, v8, v15}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getLargeTitleEmph()Lz1/X;

    move-result-object v1

    .line 54
    invoke-static {v11, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v4

    .line 55
    new-instance v5, LK1/h;

    const/4 v3, 0x3

    invoke-direct {v5, v3}, LK1/h;-><init>(I)V

    .line 56
    invoke-virtual {v14, v8, v15}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v6

    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v6

    move v9, v2

    const v2, 0x3f451eb8    # 0.77f

    move v10, v3

    const/4 v3, 0x2

    move/from16 v16, v9

    const/16 v9, 0x6d80

    move/from16 v17, v10

    const/4 v10, 0x0

    move/from16 v12, v16

    .line 57
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V

    .line 58
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;->getSubtitle()Ljava/lang/String;

    move-result-object v0

    const v1, -0x33d67567    # -4.444426E7f

    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    if-nez v0, :cond_6

    goto :goto_5

    .line 59
    :cond_6
    invoke-static {v11, v12}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    invoke-static {v1, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 60
    invoke-virtual {v14, v8, v15}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getBody()Lz1/X;

    move-result-object v20

    .line 61
    invoke-virtual {v14, v8, v15}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v2

    .line 62
    const-string v1, "subtitle"

    invoke-static {v11, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v1

    const/high16 v4, 0x3f800000    # 1.0f

    .line 63
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v1

    .line 64
    new-instance v12, LK1/h;

    const/4 v10, 0x3

    invoke-direct {v12, v10}, LK1/h;-><init>(I)V

    const/16 v19, 0x0

    const/16 v22, 0x30

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v23, 0x0

    const v24, 0x1fbf8

    move-object/from16 v21, p2

    .line 65
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 66
    :goto_5
    invoke-interface/range {p2 .. p2}, Lz0/n;->J()V

    .line 67
    invoke-interface/range {p2 .. p2}, Lz0/n;->u()V

    .line 68
    invoke-interface/range {p2 .. p2}, Lz0/n;->u()V

    return-void

    .line 69
    :cond_7
    invoke-static {}, LNj/K;->g()V

    throw p0

    :cond_8
    const/16 p0, 0x0

    .line 70
    invoke-static {}, LNj/K;->g()V

    throw p0
.end method
