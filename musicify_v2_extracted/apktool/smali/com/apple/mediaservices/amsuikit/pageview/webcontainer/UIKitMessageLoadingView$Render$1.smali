.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;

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
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->invoke$lambda$1$lambda$0(Ljava/lang/String;Lw1/L;)Lkotlin/Unit;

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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    and-int/lit8 v2, p2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-interface {v1}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const v2, 0x2391c3c7

    .line 3
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 4
    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;

    invoke-static {v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->access$getDoAnimate$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lz0/t0;

    move-result-object v2

    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_7

    .line 5
    sget v2, Lcom/apple/applemediaservices/amsuikit/R$string;->loading:I

    invoke-static {v1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    move-result-object v2

    .line 6
    sget-object v4, LO0/c$a;->n:LO0/e$a;

    .line 7
    sget-object v5, LS/e;->e:LS/e$c;

    .line 8
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    const v7, 0x4c5de2

    invoke-interface {v1, v7}, Lz0/n;->P(I)V

    invoke-interface {v1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v7

    .line 9
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_2

    .line 10
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v8, v7, :cond_3

    .line 11
    :cond_2
    new-instance v8, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/x;

    invoke-direct {v8, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/x;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-interface {v1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 13
    :cond_3
    check-cast v8, Loi/l;

    invoke-interface {v1}, Lz0/n;->J()V

    .line 14
    invoke-static {v6, v3, v8}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    move-result-object v2

    .line 15
    iget-object v6, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;

    const/16 v7, 0x36

    .line 16
    invoke-static {v5, v4, v1, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v4

    .line 17
    invoke-interface {v1}, Lz0/n;->m()J

    move-result-wide v7

    .line 18
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 19
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    move-result-object v7

    .line 20
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 21
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 23
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    move-result-object v9

    if-eqz v9, :cond_6

    .line 24
    invoke-interface {v1}, Lz0/n;->G()V

    .line 25
    invoke-interface {v1}, Lz0/n;->g()Z

    move-result v9

    if-eqz v9, :cond_4

    .line 26
    invoke-interface {v1, v8}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 27
    :cond_4
    invoke-interface {v1}, Lz0/n;->r()V

    .line 28
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 29
    invoke-static {v4, v8, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 31
    invoke-static {v7, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 32
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 33
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 34
    invoke-static {v1, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 35
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 36
    invoke-static {v1, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 37
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 38
    invoke-static {v2, v4, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 39
    invoke-static {v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->access$getActivityIndicatorView$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    move-result-object v2

    invoke-virtual {v2, v1, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->Render(Lz0/n;I)V

    .line 40
    invoke-static {v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;->access$get_message$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;)Lz0/t0;

    move-result-object v2

    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const v4, 0x40f1a81f

    invoke-interface {v1, v4}, Lz0/n;->P(I)V

    .line 41
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_5

    const/16 v21, 0x0

    const/16 v23, 0x0

    move-object v1, v2

    const/4 v2, 0x0

    move v5, v3

    const-wide/16 v3, 0x0

    move v7, v5

    const-wide/16 v5, 0x0

    move v8, v7

    const/4 v7, 0x0

    move v9, v8

    const/4 v8, 0x0

    move v10, v9

    const/4 v9, 0x0

    move v12, v10

    const-wide/16 v10, 0x0

    move v13, v12

    const/4 v12, 0x0

    move v14, v13

    const/4 v13, 0x0

    move/from16 v16, v14

    const-wide/16 v14, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v18, v17

    const/16 v17, 0x0

    move/from16 v19, v18

    const/16 v18, 0x0

    move/from16 v20, v19

    const/16 v19, 0x0

    move/from16 v22, v20

    const/16 v20, 0x0

    const/16 v24, 0x0

    const v25, 0x3fffe

    move-object/from16 v22, p1

    .line 42
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v1, v22

    :cond_5
    invoke-interface {v1}, Lz0/n;->J()V

    .line 43
    invoke-interface {v1}, Lz0/n;->u()V

    goto :goto_2

    .line 44
    :cond_6
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0

    .line 45
    :cond_7
    :goto_2
    invoke-interface {v1}, Lz0/n;->J()V

    .line 46
    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;

    const/4 v5, 0x0

    invoke-virtual {v0, v1, v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
