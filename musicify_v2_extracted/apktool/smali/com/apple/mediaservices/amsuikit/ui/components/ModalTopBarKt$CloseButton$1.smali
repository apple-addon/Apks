.class final Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->CloseButton-3IgeMak(LO0/i;JLoi/a;Lz0/n;II)V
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
.field final synthetic $onClick:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $tint:J


# direct methods
.method public constructor <init>(Loi/a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;J)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->$onClick:Loi/a;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->$tint:J

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->invoke$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 9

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
    sget-object p2, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->getXmark()I

    move-result p2

    const/16 v0, 0x36

    invoke-static {p2, p1, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    move-result-object v1

    .line 4
    sget p2, Lcom/apple/applemediaservices/amsuikit/R$string;->ax_sign_in_close:I

    invoke-static {p1, p2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v2

    .line 5
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    const p2, 0x4c5de2

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->$onClick:Loi/a;

    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result p2

    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->$onClick:Loi/a;

    .line 6
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez p2, :cond_2

    .line 7
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v4, p2, :cond_3

    .line 8
    :cond_2
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/G;

    invoke-direct {v4, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/G;-><init>(Loi/a;)V

    .line 9
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_3
    move-object v7, v4

    check-cast v7, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v4, 0x0

    const/16 v8, 0xf

    invoke-static/range {v3 .. v8}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    move-result-object p2

    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->getIconSize-D9Ej5fM()F

    move-result v0

    invoke-static {p2, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v3

    .line 11
    iget-wide v4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;->$tint:J

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v6, p1

    .line 12
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    return-void
.end method
