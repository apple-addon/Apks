.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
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

.field final synthetic $modifier:LO0/i;

.field final synthetic $onBackPressed:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;LO0/i;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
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
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$onBackPressed:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$modifier:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$contents:Loi/p;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->invoke$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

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
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH/U;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->invoke(LH/U;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LH/U;Lz0/n;I)V
    .locals 5

    const-string p3, "$this$AnimatedVisibility"

    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const p1, 0x4c5de2

    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$onBackPressed:Loi/a;

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result p1

    .line 2
    iget-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$onBackPressed:Loi/a;

    .line 3
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_0

    .line 4
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v0, p1, :cond_1

    .line 5
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/f;

    invoke-direct {v0, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/f;-><init>(Loi/a;)V

    .line 6
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 7
    :cond_1
    check-cast v0, Loi/a;

    invoke-interface {p2}, Lz0/n;->J()V

    const/4 p1, 0x0

    const/4 p3, 0x1

    invoke-static {p1, v0, p2, p1, p3}, Lf/d;->a(ZLoi/a;Lz0/n;II)V

    .line 8
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    const/4 v0, 0x6

    invoke-static {p3, p2, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->access$amsModalBottomSheetModifier(LO0/i;Lz0/n;I)LO0/i;

    move-result-object p3

    .line 9
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    invoke-virtual {v1, p2, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getDialogShape()LV0/f0;

    move-result-object v2

    invoke-static {p3, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object p3

    .line 10
    invoke-virtual {v1, p2, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    move-result-wide v0

    .line 11
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    invoke-static {p3, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object p3

    .line 12
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$modifier:LO0/i;

    invoke-interface {p3, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object p3

    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt$BottomSheet$3;->$contents:Loi/p;

    .line 14
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 15
    invoke-static {v0, p1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v0

    .line 16
    invoke-interface {p2}, Lz0/n;->m()J

    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    .line 18
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    move-result-object v2

    .line 19
    invoke-static {p3, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p3

    .line 20
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 22
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 23
    invoke-interface {p2}, Lz0/n;->G()V

    .line 24
    invoke-interface {p2}, Lz0/n;->g()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 25
    invoke-interface {p2, v3}, Lz0/n;->H(Loi/a;)V

    goto :goto_0

    .line 26
    :cond_2
    invoke-interface {p2}, Lz0/n;->r()V

    .line 27
    :goto_0
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 28
    invoke-static {v0, v3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 30
    invoke-static {v2, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 32
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 33
    invoke-static {p2, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 34
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 35
    invoke-static {p2, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 36
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 37
    invoke-static {p3, v0, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p2, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    invoke-interface {p2}, Lz0/n;->u()V

    return-void

    .line 40
    :cond_3
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0
.end method
