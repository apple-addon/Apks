.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LS1/H;LO0/i;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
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
.field final synthetic $dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p1

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    invoke-interface {v0}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    move-object/from16 v1, p0

    goto :goto_0

    .line 2
    :cond_1
    invoke-interface {v0}, Lz0/n;->I()V

    return-void

    .line 3
    :goto_0
    iget-object v1, v1, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$10;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;->getTitle()Ljava/lang/String;

    move-result-object v1

    .line 4
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    const-string v3, "apple-dialog-title"

    invoke-static {v2, v3}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v2

    .line 5
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v4, 0x6

    invoke-virtual {v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v5

    .line 6
    invoke-virtual {v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getSubhead()Lz1/X;

    move-result-object v20

    const/16 v19, 0x0

    const/16 v22, 0x30

    move-object v0, v1

    move-object v1, v2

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

    const/16 v18, 0x0

    const/16 v23, 0x0

    const v24, 0x1fff8

    move-object/from16 v21, p1

    .line 7
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    return-void
.end method
