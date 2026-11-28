.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->BarButtonItemContent(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V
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
.field final synthetic $description:Ljava/lang/String;

.field final synthetic $icon:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

.field final synthetic $iconColor:J

.field final synthetic $makeText:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "LO0/i;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $textColor:J

.field final synthetic $title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;JLjava/lang/String;Loi/q;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "LO0/i;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;J)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$icon:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$title:Ljava/lang/String;

    .line 4
    .line 5
    iput-wide p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$textColor:J

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$description:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$makeText:Loi/q;

    .line 10
    .line 11
    iput-wide p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$iconColor:J

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v4, p1

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-interface {v4}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->getPlatterSize-D9Ej5fM()F

    move-result v1

    invoke-static {v6, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v1

    .line 4
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 5
    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$icon:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

    iget-object v7, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$title:Ljava/lang/String;

    iget-wide v8, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$textColor:J

    iget-object v10, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$description:Ljava/lang/String;

    iget-object v11, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$makeText:Loi/q;

    iget-wide v12, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt$BarButtonItemContent$1;->$iconColor:J

    .line 6
    sget-object v0, LS/e;->a:LS/e$k;

    const/16 v14, 0x30

    .line 7
    invoke-static {v0, v3, v4, v14}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v0

    .line 8
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v14

    .line 9
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 10
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v14

    .line 11
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 12
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v16

    if-eqz v16, :cond_9

    .line 15
    invoke-interface {v4}, Lz0/n;->G()V

    .line 16
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v16

    if-eqz v16, :cond_2

    .line 17
    invoke-interface {v4, v15}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 19
    :goto_1
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v0, v15, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v14, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 24
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {v4, v0, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {v4, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 28
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v1, v0, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz v5, :cond_3

    move v3, v1

    goto :goto_2

    :cond_3
    move v3, v0

    .line 30
    :goto_2
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_4

    move v0, v1

    :cond_4
    if-nez v3, :cond_5

    if-nez v0, :cond_5

    const v0, -0x517d2979

    .line 31
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    invoke-interface {v4}, Lz0/n;->J()V

    move-object v1, v4

    goto/16 :goto_3

    :cond_5
    const/16 v14, 0x36

    if-eqz v3, :cond_6

    if-eqz v0, :cond_6

    const v0, 0x21d999f3

    .line 32
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    move-object v0, v5

    const/4 v5, 0x0

    move-wide v1, v8

    move-object v3, v10

    .line 33
    invoke-interface/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;->Render-Iv8Zu3U(JLjava/lang/String;Lz0/n;I)V

    move-object v1, v4

    .line 34
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$getIconTitleSpacing$p()F

    move-result v4

    move-object v3, v6

    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$getTitleSpacing$p()F

    move-result v6

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xa

    invoke-static/range {v3 .. v8}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    move-result-object v0

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v11, v0, v1, v2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    invoke-interface {v1}, Lz0/n;->J()V

    goto :goto_3

    :cond_6
    move-object v1, v4

    move-object v4, v6

    move v6, v0

    move-object v0, v5

    move v5, v3

    move-object v3, v10

    if-eqz v5, :cond_7

    const v2, -0x517d037b

    .line 36
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    const/4 v5, 0x0

    move-object v4, v1

    move-wide v1, v12

    invoke-interface/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;->Render-Iv8Zu3U(JLjava/lang/String;Lz0/n;I)V

    move-object v1, v4

    invoke-interface {v1}, Lz0/n;->J()V

    goto :goto_3

    :cond_7
    if-eqz v6, :cond_8

    const v0, 0x21dd805e

    .line 37
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    .line 38
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$getTitleSpacing$p()F

    move-result v0

    const/4 v3, 0x0

    invoke-static {v4, v0, v3, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    move-result-object v0

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v11, v0, v1, v2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    invoke-interface {v1}, Lz0/n;->J()V

    goto :goto_3

    :cond_8
    const v0, 0x21df13bb

    .line 40
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    invoke-interface {v1}, Lz0/n;->J()V

    .line 41
    :goto_3
    invoke-interface {v1}, Lz0/n;->u()V

    return-void

    .line 42
    :cond_9
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
