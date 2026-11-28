.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Ljava/lang/String;Loi/a;LO0/i;Lz0/n;II)V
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
.field final synthetic $onDismiss:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;->$onDismiss:Loi/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;->invoke$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 11

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const p2, 0x4c5de2

    .line 3
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;->$onDismiss:Loi/a;

    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result p2

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$2;->$onDismiss:Loi/a;

    .line 5
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_2

    .line 6
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v0, p2, :cond_3

    .line 7
    :cond_2
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/h;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/h;-><init>(Loi/a;)V

    .line 8
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 9
    :cond_3
    move-object v1, v0

    check-cast v1, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->getLambda$-238106383$AMSUIKit_release()Loi/q;

    move-result-object v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/high16 v9, 0x30000000

    const/16 v10, 0x1fe

    move-object v8, p1

    invoke-static/range {v1 .. v10}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    return-void
.end method
