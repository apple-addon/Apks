.class final Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt;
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;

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

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;->invoke$lambda$2$lambda$1$lambda$0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final invoke$lambda$2$lambda$1$lambda$0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 6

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

    .line 3
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v0, 0x6

    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;->getDialogShape()LV0/f0;

    move-result-object v1

    invoke-static {p0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    move-result-object p0

    .line 4
    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getWhite-0d7_KjU()J

    move-result-wide v0

    .line 5
    sget-object p2, LV0/a0;->a:LV0/a0$a;

    invoke-static {p0, v0, v1, p2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object p0

    .line 6
    sget-object p2, LS/e;->c:LS/e$l;

    .line 7
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    const/4 v1, 0x0

    .line 8
    invoke-static {p2, v0, p1, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object p2

    .line 9
    invoke-interface {p1}, Lz0/n;->m()J

    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    .line 11
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    move-result-object v1

    .line 12
    invoke-static {p0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p0

    .line 13
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 15
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 16
    invoke-interface {p1}, Lz0/n;->G()V

    .line 17
    invoke-interface {p1}, Lz0/n;->g()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 18
    invoke-interface {p1, v2}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 19
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 20
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 21
    invoke-static {p2, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 23
    invoke-static {v1, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    .line 25
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 26
    invoke-static {p1, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 27
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 28
    invoke-static {p1, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 29
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 30
    invoke-static {p0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const p0, 0x6e3c21fe

    .line 31
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 32
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p0

    .line 33
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p0, p2, :cond_3

    .line 34
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 36
    :cond_3
    move-object v2, p0

    check-cast v2, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v5, 0x1

    const-wide/16 v0, 0x0

    const/16 v4, 0x30

    move-object v3, p1

    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBar-3J-VO9M(JLoi/a;Lz0/n;II)V

    .line 37
    invoke-interface {v3}, Lz0/n;->u()V

    return-void

    .line 38
    :cond_4
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0
.end method
