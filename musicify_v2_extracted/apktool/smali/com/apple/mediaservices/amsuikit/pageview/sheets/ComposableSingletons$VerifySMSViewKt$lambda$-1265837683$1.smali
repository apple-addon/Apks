.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt$lambda$-1265837683$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 13

    and-int/lit8 p0, p2, 0x3

    const/4 p2, 0x2

    if-ne p0, p2, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v0, 0x6

    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getDialogShape()LV0/f0;

    move-result-object p2

    invoke-static {p0, p2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object v0

    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$VerifySMSViewKt;->getLambda$-64363630$AMSUIKit_release()Loi/p;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/high16 v11, 0xc00000

    const/16 v12, 0x7e

    move-object v10, p1

    invoke-static/range {v0 .. v12}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    return-void
.end method
