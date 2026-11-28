.class final Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V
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
.field final synthetic $baseStyle:Lz1/X;

.field final synthetic $color:J

.field final synthetic $fontScale:F

.field final synthetic $linesBeforeScaling:I

.field final synthetic $modifier:LO0/i;

.field final synthetic $text:Ljava/lang/String;

.field final synthetic $textAlign:LK1/h;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz1/X;FILO0/i;JLK1/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$text:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$baseStyle:Lz1/X;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$fontScale:F

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$linesBeforeScaling:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$modifier:LO0/i;

    .line 10
    .line 11
    iput-wide p6, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$color:J

    .line 12
    .line 13
    iput-object p8, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$textAlign:LK1/h;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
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

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->invoke(LS/v;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/v;Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "$this$BoxWithConstraints"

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
    and-int/lit8 v3, v3, 0x13

    const/16 v4, 0x12

    if-ne v3, v4, :cond_3

    invoke-interface {v2}, Lz0/n;->j()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    invoke-static {v2}, Lz1/U;->a(Lz0/n;)Lz1/T;

    move-result-object v4

    const v3, -0x48fade91

    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 4
    iget-object v3, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$text:Ljava/lang/String;

    invoke-interface {v2, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v3

    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$baseStyle:Lz1/X;

    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    iget v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$fontScale:F

    invoke-interface {v2, v5}, Lz0/n;->d(F)Z

    move-result v5

    or-int/2addr v3, v5

    iget v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$linesBeforeScaling:I

    invoke-interface {v2, v5}, Lz0/n;->e(I)Z

    move-result v5

    or-int/2addr v3, v5

    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$modifier:LO0/i;

    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$text:Ljava/lang/String;

    iget-object v6, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$baseStyle:Lz1/X;

    iget v11, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$linesBeforeScaling:I

    iget v12, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$fontScale:F

    .line 5
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_4

    .line 6
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v7, v3, :cond_6

    .line 7
    :cond_4
    invoke-interface {v1}, LS/v;->c()J

    move-result-wide v8

    const/16 v10, 0x3dc

    const/4 v7, 0x0

    invoke-static/range {v4 .. v10}, Lz1/T;->a(Lz1/T;Ljava/lang/String;Lz1/X;IJI)Lz1/Q;

    move-result-object v1

    .line 8
    iget-object v1, v1, Lz1/Q;->b:Lz1/s;

    .line 9
    iget v1, v1, Lz1/s;->f:I

    if-le v1, v11, :cond_5

    .line 10
    invoke-static {v6, v12}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypographyKt;->scale(Lz1/X;F)Lz1/X;

    move-result-object v6

    .line 11
    :cond_5
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    move-object v7, v6

    .line 12
    :cond_6
    move-object/from16 v20, v7

    check-cast v20, Lz1/X;

    invoke-interface {v2}, Lz0/n;->J()V

    .line 13
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$text:Ljava/lang/String;

    move-object v3, v1

    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$modifier:LO0/i;

    move-object v4, v3

    iget-wide v2, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$color:J

    iget-object v12, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt$AutoSizeText$1;->$textAlign:LK1/h;

    const/16 v19, 0x0

    const/16 v22, 0x0

    move-object v0, v4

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

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    return-void
.end method
