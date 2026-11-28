.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V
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
.field final synthetic $contents:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $sheetState:LI/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/b0;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->$sheetState:LI/b0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->$contents:Loi/p;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Landroid/view/Window;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->invoke$lambda$2$lambda$1(Landroid/view/Window;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$2$lambda$1(Landroid/view/Window;)Lkotlin/Unit;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/Window;->setDimAmount(F)V

    .line 12
    .line 13
    .line 14
    const/16 v0, 0x200

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/Window;->addFlags(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3(Lz0/D1;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->invoke(Lz0/n;I)V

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

    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 3
    invoke-static {p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->access$getDialogWindow(Lz0/n;I)Landroid/view/Window;

    move-result-object v0

    const v1, 0x4c5de2

    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v1

    .line 4
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2

    .line 5
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, v1, :cond_3

    .line 6
    :cond_2
    new-instance v2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/g;

    invoke-direct {v2, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/g;-><init>(Landroid/view/Window;)V

    .line 7
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 8
    :cond_3
    check-cast v2, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 9
    invoke-interface {p1, v2}, Lz0/n;->D(Loi/a;)V

    const v0, 0x547194a1

    .line 10
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 11
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->$sheetState:LI/b0;

    .line 12
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->access$getLocalHasScrim$p()Lz0/O0;

    move-result-object v1

    .line 13
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_4

    .line 15
    sget-wide v0, LV0/y;->h:J

    move-object v6, p1

    goto :goto_3

    .line 16
    :cond_4
    iget-object v0, v0, LI/b0;->c:Lz0/C0;

    .line 17
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const v1, 0x5471b920

    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    if-ne v0, v2, :cond_5

    .line 19
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v1, 0x6

    invoke-virtual {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getBackgroundDimAmount()F

    move-result v0

    :goto_1
    move v3, v0

    goto :goto_2

    :cond_5
    if-nez v0, :cond_8

    const/4 v0, 0x0

    goto :goto_1

    .line 20
    :goto_2
    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x1e

    move-object v6, p1

    .line 21
    invoke-static/range {v3 .. v8}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    move-result-object p1

    .line 22
    sget-wide v0, LV0/y;->b:J

    .line 23
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->invoke$lambda$4$lambda$3(Lz0/D1;)F

    move-result p1

    invoke-static {v0, v1, p1}, LV0/y;->b(JF)J

    move-result-wide v0

    .line 24
    :goto_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 25
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 26
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    invoke-static {p1, v0, v1, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object p1

    const/high16 v0, 0x3f800000    # 1.0f

    .line 27
    invoke-static {p1, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object p1

    .line 28
    sget-object v0, LS/w1;->x:Ljava/util/WeakHashMap;

    invoke-static {v6}, LS/w1$a;->c(Lz0/n;)LS/w1;

    move-result-object v0

    .line 29
    invoke-static {v6}, LS/w1$a;->c(Lz0/n;)LS/w1;

    move-result-object v1

    .line 30
    new-instance v3, LS/H;

    iget-object v1, v1, LS/w1;->c:LS/b;

    iget-object v0, v0, LS/w1;->l:LS/k1;

    invoke-direct {v3, v0, v1}, LS/H;-><init>(LS/t1;LS/t1;)V

    .line 31
    invoke-static {p1, v3}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    move-result-object p1

    .line 32
    sget-object v0, LO0/c$a;->e:LO0/e;

    .line 33
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2;->$contents:Loi/p;

    .line 34
    invoke-static {v0, p2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object p2

    .line 35
    invoke-interface {v6}, Lz0/n;->m()J

    move-result-wide v0

    .line 36
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    .line 37
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    move-result-object v1

    .line 38
    invoke-static {p1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p1

    .line 39
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 41
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 42
    invoke-interface {v6}, Lz0/n;->G()V

    .line 43
    invoke-interface {v6}, Lz0/n;->g()Z

    move-result v4

    if-eqz v4, :cond_6

    .line 44
    invoke-interface {v6, v3}, Lz0/n;->H(Loi/a;)V

    goto :goto_4

    .line 45
    :cond_6
    invoke-interface {v6}, Lz0/n;->r()V

    .line 46
    :goto_4
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 47
    invoke-static {p2, v3, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 48
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 49
    invoke-static {v1, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    .line 51
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 52
    invoke-static {v6, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 53
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 54
    invoke-static {v6, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 55
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 56
    invoke-static {p1, p2, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 57
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->access$getLocalHasScrim$p()Lz0/O0;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 58
    invoke-virtual {p1, p2}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object p1

    .line 59
    new-instance p2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1;

    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$ModalDialogForBottomSheet$2$2$1;-><init>(Loi/p;)V

    const p0, -0x2a65a94b

    invoke-static {p0, v2, p2, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object p0

    const/16 p2, 0x38

    invoke-static {p1, p0, v6, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 60
    invoke-interface {v6}, Lz0/n;->u()V

    return-void

    .line 61
    :cond_7
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0

    .line 62
    :cond_8
    new-instance p0, Lai/n;

    .line 63
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 64
    throw p0
.end method
