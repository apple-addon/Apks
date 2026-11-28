.class final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;->invoke(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "TPageState;",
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
.field final synthetic $$dirty:I

.field final synthetic $pageContent:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "TPageState;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/q;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;->$pageContent:Loi/q;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;->$$dirty:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Comparable;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;->invoke(Ljava/lang/Comparable;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Comparable;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string v0, "page"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr p3, v0

    :cond_2
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_4

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_2

    .line 2
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_4
    :goto_2
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v0

    const/4 v1, 0x0

    .line 5
    invoke-static {p2, v1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->sheetImeOverlapInsets(Lz0/n;I)LS/t1;

    move-result-object v2

    invoke-static {v0, v2}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    move-result-object v0

    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;->$pageContent:Loi/q;

    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2$1;->$$dirty:I

    .line 6
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 7
    invoke-static {v3, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v1

    .line 8
    invoke-interface {p2}, Lz0/n;->m()J

    move-result-wide v3

    .line 9
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 10
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    move-result-object v4

    .line 11
    invoke-static {v0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 12
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    move-result-object v6

    if-eqz v6, :cond_6

    .line 15
    invoke-interface {p2}, Lz0/n;->G()V

    .line 16
    invoke-interface {p2}, Lz0/n;->g()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 17
    invoke-interface {p2, v5}, Lz0/n;->H(Loi/a;)V

    goto :goto_3

    .line 18
    :cond_5
    invoke-interface {p2}, Lz0/n;->r()V

    .line 19
    :goto_3
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v1, v5, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v4, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 24
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {p2, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {p2, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 28
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v0, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    shr-int/lit8 p0, p0, 0x3

    and-int/lit8 p0, p0, 0x8

    and-int/lit8 p3, p3, 0xe

    or-int/2addr p0, p3

    .line 30
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {v2, p1, p2, p0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-interface {p2}, Lz0/n;->u()V

    return-void

    .line 32
    :cond_6
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0
.end method
