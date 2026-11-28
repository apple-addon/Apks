.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;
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
.field final synthetic $doComplete:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $normalButtons:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->$normalButtons:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->$doComplete:Loi/l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->invoke$lambda$1$lambda$0(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 4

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

    .line 3
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->$normalButtons:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    const v1, -0x615d173a

    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->$doComplete:Loi/l;

    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v1

    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialog$8;->$doComplete:Loi/l;

    .line 5
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_2

    .line 6
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v1, :cond_3

    .line 7
    :cond_2
    new-instance v3, Lcom/apple/mediaservices/amsuikit/ui/components/i;

    invoke-direct {v3, v2, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/i;-><init>(Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;)V

    .line 8
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 9
    :cond_3
    check-cast v3, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v1, 0x0

    invoke-static {v0, v3, p1, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->access$DialogActionButton(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;Lz0/n;I)V

    goto :goto_1

    :cond_4
    return-void
.end method
