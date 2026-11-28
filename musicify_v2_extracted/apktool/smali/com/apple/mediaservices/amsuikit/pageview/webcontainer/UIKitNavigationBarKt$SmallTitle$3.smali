.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$SmallTitle$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->SmallTitle(Ljava/lang/String;ZLO0/i;Lz0/n;II)V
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
.field final synthetic $title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$SmallTitle$3;->$title:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$SmallTitle$3;->invoke(LH/U;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LH/U;Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p2

    const-string v1, "$this$AnimatedVisibility"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v1, LO0/c$a;->e:LO0/e;

    move-object/from16 v2, p0

    iget-object v2, v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$SmallTitle$3;->$title:Ljava/lang/String;

    .line 3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    const/4 v4, 0x0

    .line 4
    invoke-static {v1, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v1

    .line 5
    invoke-interface {v0}, Lz0/n;->m()J

    move-result-wide v4

    .line 6
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 7
    invoke-interface {v0}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 8
    invoke-static {v3, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v6

    .line 9
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 11
    invoke-interface {v0}, Lz0/n;->k()Lz0/c;

    move-result-object v8

    if-eqz v8, :cond_1

    .line 12
    invoke-interface {v0}, Lz0/n;->G()V

    .line 13
    invoke-interface {v0}, Lz0/n;->g()Z

    move-result v8

    if-eqz v8, :cond_0

    .line 14
    invoke-interface {v0, v7}, Lz0/n;->H(Loi/a;)V

    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {v0}, Lz0/n;->r()V

    .line 16
    :goto_0
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 17
    invoke-static {v1, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 18
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 19
    invoke-static {v5, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 21
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 22
    invoke-static {v0, v1, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 23
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 24
    invoke-static {v0, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 25
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 26
    invoke-static {v6, v1, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 27
    const-string v1, "UIKitNavigationBar.Title"

    invoke-static {v3, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v1

    .line 28
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v4, 0x6

    invoke-virtual {v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v5

    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getHeadline()Lz1/X;

    move-result-object v20

    .line 29
    invoke-virtual {v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    move-result-wide v3

    const/16 v19, 0x0

    const/16 v22, 0x30

    move-object v0, v2

    move-wide v2, v3

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v23, 0x0

    const v24, 0x1fff8

    move-object/from16 v21, p2

    .line 30
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 31
    invoke-interface/range {p2 .. p2}, Lz0/n;->u()V

    return-void

    .line 32
    :cond_1
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
