.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreview(Lz0/n;I)V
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
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 6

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreview$1;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    const p0, 0x6e3c21fe

    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 3
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p0

    .line 4
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p0, p2, :cond_2

    .line 5
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 7
    :cond_2
    move-object v1, p0

    check-cast v1, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v5, 0x4

    const/4 v2, 0x0

    const/16 v4, 0x30

    move-object v3, p1

    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V

    return-void
.end method
