.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;->RenderFrame(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;Lz0/n;I)V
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
.field final synthetic $block:Loi/p;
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

.field final synthetic $view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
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
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$modifier:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$block:Loi/p;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(JLw1/L;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->invoke$lambda$5$lambda$4(JLw1/L;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;LO1/c;)LO1/j;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->invoke$lambda$3$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;LO1/c;)LO1/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1(Lz0/D1;)F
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

.method private static final invoke$lambda$3$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;LO1/c;)LO1/j;
    .locals 4

    .line 1
    const-string v0, "$this$offset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;->getX-D9Ej5fM()F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;->getY-D9Ej5fM()F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    int-to-long v0, v0

    .line 23
    const/16 p1, 0x20

    .line 24
    .line 25
    shl-long/2addr v0, p1

    .line 26
    int-to-long p0, p0

    .line 27
    const-wide v2, 0xffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr p0, v2

    .line 33
    or-long/2addr p0, v0

    .line 34
    new-instance v0, LO1/j;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 37
    .line 38
    .line 39
    return-object v0
.end method

.method private static final invoke$lambda$5$lambda$4(JLw1/L;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->setAmsViewBackgroundColor-4WTKRHQ(Lw1/L;J)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 10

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
    const p2, 0x1029c11e

    .line 3
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 4
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->access$get_alphaAnimation$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 5
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->getAlpha()D

    move-result-wide v0

    double-to-float v2, v0

    .line 6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;->getTime-UwyO8pc()J

    move-result-wide v0

    invoke-static {v0, v1}, LHj/a;->n(J)J

    move-result-wide v0

    long-to-int p2, v0

    const/4 v0, 0x6

    const/4 v1, 0x0

    const/4 v8, 0x0

    invoke-static {p2, v1, v8, v0}, LI/m;->f(IILI/B;I)LI/R0;

    move-result-object v3

    const/16 v7, 0x1c

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v5, p1

    .line 7
    invoke-static/range {v2 .. v7}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    move-result-object p1

    .line 8
    invoke-interface {v5}, Lz0/n;->J()V

    .line 9
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->access$get_frame$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->access$get_backgroundColor$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;

    move-result-object v0

    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    invoke-interface {v0, v5, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;->toAndroidColor-WaAFU9c(Lz0/n;I)J

    move-result-wide v2

    .line 11
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const v4, 0x4c5de2

    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    invoke-interface {v5, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v6

    .line 12
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v7

    .line 13
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    if-nez v6, :cond_2

    if-ne v7, v9, :cond_3

    .line 14
    :cond_2
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/N;

    invoke-direct {v7, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/N;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;)V

    .line 15
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 16
    :cond_3
    check-cast v7, Loi/l;

    invoke-interface {v5}, Lz0/n;->J()V

    invoke-static {v0, v7}, LS/D0;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object p2

    .line 17
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->invoke$lambda$1(Lz0/D1;)F

    move-result p1

    invoke-static {p2, p1}, LR6/b;->d(LO0/i;F)LO0/i;

    move-result-object p1

    .line 18
    sget-object p2, LV0/a0;->a:LV0/a0$a;

    invoke-static {p1, v2, v3, p2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object p1

    .line 19
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    invoke-interface {v5, v2, v3}, Lz0/n;->f(J)Z

    move-result p2

    .line 20
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_4

    if-ne v0, v9, :cond_5

    .line 21
    :cond_4
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/O;

    invoke-direct {v0, v2, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/O;-><init>(J)V

    .line 22
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 23
    :cond_5
    check-cast v0, Loi/l;

    invoke-interface {v5}, Lz0/n;->J()V

    .line 24
    invoke-static {p1, v1, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object p1

    .line 25
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$modifier:LO0/i;

    invoke-interface {p1, p2}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->$block:Loi/p;

    .line 27
    sget-object p2, LO0/c$a;->a:LO0/e;

    const/4 v0, 0x1

    .line 28
    invoke-static {p2, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object p2

    .line 29
    invoke-interface {v5}, Lz0/n;->m()J

    move-result-wide v2

    .line 30
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    .line 31
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    move-result-object v2

    .line 32
    invoke-static {p1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p1

    .line 33
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 35
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 36
    invoke-interface {v5}, Lz0/n;->G()V

    .line 37
    invoke-interface {v5}, Lz0/n;->g()Z

    move-result v4

    if-eqz v4, :cond_6

    .line 38
    invoke-interface {v5, v3}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 39
    :cond_6
    invoke-interface {v5}, Lz0/n;->r()V

    .line 40
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 41
    invoke-static {p2, v3, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 42
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 43
    invoke-static {v2, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    .line 45
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 46
    invoke-static {v5, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 47
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 48
    invoke-static {v5, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 49
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 50
    invoke-static {p1, p2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 51
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, v5, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    invoke-interface {v5}, Lz0/n;->u()V

    return-void

    .line 53
    :cond_7
    invoke-static {}, LNj/K;->g()V

    throw v8
.end method
