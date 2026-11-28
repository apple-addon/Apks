.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Lw1/L;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;->invoke$lambda$1$lambda$0(Ljava/lang/String;Lw1/L;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Ljava/lang/String;Lw1/L;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 14

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const v0, -0x3f4ef517

    .line 3
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 4
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->access$getDoAnimate$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;)Lz0/t0;

    move-result-object v0

    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v11, 0x0

    if-eqz v0, :cond_6

    .line 5
    sget v0, Lcom/apple/applemediaservices/amsuikit/R$string;->loading:I

    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v0

    .line 6
    sget-object v2, LO0/c$a;->e:LO0/e;

    .line 7
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    const v4, 0x4c5de2

    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v4

    .line 8
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_2

    .line 9
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v5, v4, :cond_3

    .line 10
    :cond_2
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h;

    const/4 v4, 0x0

    invoke-direct {v5, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/h;-><init>(Ljava/lang/Object;I)V

    .line 11
    invoke-interface {p1, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 12
    :cond_3
    check-cast v5, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    .line 13
    invoke-static {v3, v11, v5}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v0

    .line 14
    invoke-static {v2, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v2

    .line 15
    invoke-interface {p1}, Lz0/n;->m()J

    move-result-wide v4

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 17
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 18
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 19
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 21
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    move-result-object v7

    if-eqz v7, :cond_5

    .line 22
    invoke-interface {p1}, Lz0/n;->G()V

    .line 23
    invoke-interface {p1}, Lz0/n;->g()Z

    move-result v7

    if-eqz v7, :cond_4

    .line 24
    invoke-interface {p1, v6}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 25
    :cond_4
    invoke-interface {p1}, Lz0/n;->r()V

    .line 26
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 27
    invoke-static {v2, v6, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 29
    invoke-static {v5, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 31
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 32
    invoke-static {p1, v2, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 33
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 34
    invoke-static {p1, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 35
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 36
    invoke-static {v0, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/16 v0, 0x18

    int-to-float v0, v0

    .line 37
    invoke-static {v3, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v0

    .line 38
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v3, 0x6

    invoke-virtual {v2, p1, v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v2

    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    move-result-wide v2

    int-to-float v1, v1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-wide/16 v4, 0x0

    const/16 v9, 0x186

    const/16 v10, 0x38

    move-wide v12, v2

    move v3, v1

    move-wide v1, v12

    move-object v8, p1

    .line 39
    invoke-static/range {v0 .. v10}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 40
    invoke-interface {p1}, Lz0/n;->u()V

    goto :goto_2

    .line 41
    :cond_5
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0

    .line 42
    :cond_6
    :goto_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 43
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-virtual {p0, p1, v11}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
