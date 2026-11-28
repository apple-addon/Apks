.class final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->ServiceMultiPlatterView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/a;Loi/l;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/R0;",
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
.field final synthetic $background:J

.field final synthetic $onSelectPlan:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

.field final synthetic $verticalScroll:LK/p1;


# direct methods
.method public constructor <init>(JLK/p1;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LK/p1;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$background:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$verticalScroll:LK/p1;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$onSelectPlan:Loi/l;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Loi/l;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Loi/l;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/R0;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->invoke(LS/R0;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/R0;Lz0/n;I)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v5, p2

    const-string v2, "padding"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v2, p3, 0x6

    const/4 v3, 0x2

    if-nez v2, :cond_1

    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int v2, p3, v2

    goto :goto_1

    :cond_1
    move/from16 v2, p3

    :goto_1
    and-int/lit8 v2, v2, 0x13

    const/16 v4, 0x12

    if-ne v2, v4, :cond_3

    invoke-interface {v5}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-interface {v5}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_2
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v7, v2}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v2

    .line 5
    iget-wide v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$background:J

    .line 6
    sget-object v4, LV0/a0;->a:LV0/a0$a;

    invoke-static {v2, v8, v9, v4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v2

    .line 7
    iget-object v4, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$verticalScroll:LK/p1;

    const/4 v8, 0x1

    .line 8
    invoke-static {v2, v4, v8, v8}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    move-result-object v2

    .line 9
    invoke-static {v2, v1}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    move-result-object v1

    .line 10
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->access$getSHEET_MARGIN$p()F

    move-result v2

    const/4 v4, 0x0

    invoke-static {v1, v2, v4, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v1

    .line 11
    iget-object v9, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$page:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    iget-object v10, v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt$ServiceMultiPlatterView$6;->$onSelectPlan:Loi/l;

    .line 12
    sget-object v0, LS/e;->c:LS/e$l;

    .line 13
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    const/4 v11, 0x0

    .line 14
    invoke-static {v0, v2, v5, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 15
    invoke-interface {v5}, Lz0/n;->m()J

    move-result-wide v12

    .line 16
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 17
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    move-result-object v6

    .line 18
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 19
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 21
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    move-result-object v13

    const/4 v14, 0x0

    if-eqz v13, :cond_c

    .line 22
    invoke-interface {v5}, Lz0/n;->G()V

    .line 23
    invoke-interface {v5}, Lz0/n;->g()Z

    move-result v13

    if-eqz v13, :cond_4

    .line 24
    invoke-interface {v5, v12}, Lz0/n;->H(Loi/a;)V

    goto :goto_3

    .line 25
    :cond_4
    invoke-interface {v5}, Lz0/n;->r()V

    .line 26
    :goto_3
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 27
    invoke-static {v3, v13, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 29
    invoke-static {v6, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 31
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 32
    invoke-static {v5, v4, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 33
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 34
    invoke-static {v5, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 35
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 36
    invoke-static {v1, v15, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 37
    invoke-static {v9, v5, v11}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->access$HeaderView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lz0/n;I)V

    .line 38
    invoke-static {v7}, LBh/b;->g(LO0/i;)LO0/i;

    move-result-object v1

    .line 39
    invoke-static {v0, v2, v5, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v0

    .line 40
    invoke-interface {v5}, Lz0/n;->m()J

    move-result-wide v16

    .line 41
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    move/from16 p3, v8

    .line 42
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    move-result-object v8

    .line 43
    invoke-static {v1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 44
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    move-result-object v16

    if-eqz v16, :cond_b

    .line 45
    invoke-interface {v5}, Lz0/n;->G()V

    .line 46
    invoke-interface {v5}, Lz0/n;->g()Z

    move-result v16

    if-eqz v16, :cond_5

    .line 47
    invoke-interface {v5, v12}, Lz0/n;->H(Loi/a;)V

    goto :goto_4

    .line 48
    :cond_5
    invoke-interface {v5}, Lz0/n;->r()V

    .line 49
    :goto_4
    invoke-static {v0, v13, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 50
    invoke-static {v8, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 51
    invoke-static {v2, v5, v6, v5, v4}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 52
    invoke-static {v1, v15, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v0, -0x7cc97072

    .line 53
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    invoke-virtual {v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->getPlans()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 54
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    move v1, v11

    :goto_5
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v12, v1, 0x1

    if-ltz v1, :cond_9

    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;

    .line 55
    invoke-virtual {v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->getSelectedPlanIndex()Lz0/r0;

    move-result-object v2

    invoke-interface {v2}, Lz0/r0;->p()I

    move-result v2

    if-ne v1, v2, :cond_6

    move/from16 v2, p3

    goto :goto_6

    :cond_6
    move v2, v11

    .line 56
    :goto_6
    invoke-virtual {v9}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;->isLoading()Lz0/t0;

    move-result-object v3

    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    xor-int/lit8 v3, v3, 0x1

    const v4, -0x615d173a

    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    invoke-interface {v5, v10}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    invoke-interface {v5, v1}, Lz0/n;->e(I)Z

    move-result v6

    or-int/2addr v4, v6

    .line 57
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_7

    .line 58
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v6, v4, :cond_8

    .line 59
    :cond_7
    new-instance v6, Lcom/apple/mediaservices/amsuikit/pageview/sheets/v;

    invoke-direct {v6, v10, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/v;-><init>(Loi/l;I)V

    .line 60
    invoke-interface {v5, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    :cond_8
    move-object v4, v6

    check-cast v4, Loi/a;

    invoke-interface {v5}, Lz0/n;->J()V

    const/4 v6, 0x0

    .line 62
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->access$PlatterView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;IZZLoi/a;Lz0/n;I)V

    const/16 v0, 0xa

    int-to-float v0, v0

    .line 63
    invoke-static {v7, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    move v1, v12

    goto :goto_5

    .line 64
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    throw v14

    .line 65
    :cond_a
    invoke-interface {v5}, Lz0/n;->J()V

    .line 66
    invoke-interface {v5}, Lz0/n;->u()V

    .line 67
    invoke-interface {v5}, Lz0/n;->u()V

    return-void

    .line 68
    :cond_b
    invoke-static {}, LNj/K;->g()V

    throw v14

    .line 69
    :cond_c
    invoke-static {}, LNj/K;->g()V

    throw v14
.end method
