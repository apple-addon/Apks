.class final Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialogPreviewTextFields(Lz0/n;I)V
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
.field final synthetic $dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

.field final synthetic $resultDisplay:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $showDialog:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$showDialog:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$resultDisplay:Lz0/t0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->invoke$lambda$5$lambda$2$lambda$1$lambda$0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->invoke$lambda$5$lambda$4$lambda$3(Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lz0/t0;Lz0/t0;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->invoke$lambda$5$lambda$2$lambda$1(Lz0/t0;Lz0/t0;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$2$lambda$1(Lz0/t0;Lz0/t0;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;
    .locals 8

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->getSelectedAction()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;->getTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v0

    .line 27
    :goto_0
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->getTextFields()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    move-object v2, p2

    .line 36
    check-cast v2, Ljava/lang/Iterable;

    .line 37
    .line 38
    new-instance v6, Lcom/apple/mediaservices/amsuikit/ui/components/l;

    .line 39
    .line 40
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const-string v3, "\n"

    .line 46
    .line 47
    const/16 v7, 0x1e

    .line 48
    .line 49
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v2, "button="

    .line 56
    .line 57
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, "\nfields:\n"

    .line 64
    .line 65
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-interface {p0, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-interface {p1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$2$lambda$1$lambda$0(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "\""

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 p0, 0x22

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private static final invoke$lambda$5$lambda$4$lambda$3(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v3, p1

    and-int/lit8 v1, p2, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-interface {v3}, Lz0/n;->j()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$showDialog:Lz0/t0;

    iget-object v2, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$dialogRequest:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    iget-object v13, v0, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt$AppleDialogPreviewTextFields$1;->$resultDisplay:Lz0/t0;

    .line 4
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 5
    sget-object v4, LS/e;->c:LS/e$l;

    .line 6
    sget-object v5, LO0/c$a;->m:LO0/e$a;

    const/4 v6, 0x0

    .line 7
    invoke-static {v4, v5, v3, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v4

    .line 8
    invoke-interface {v3}, Lz0/n;->m()J

    move-result-wide v5

    .line 9
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 10
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    move-result-object v6

    .line 11
    invoke-static {v0, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 12
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 14
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    move-result-object v8

    if-eqz v8, :cond_8

    .line 15
    invoke-interface {v3}, Lz0/n;->G()V

    .line 16
    invoke-interface {v3}, Lz0/n;->g()Z

    move-result v8

    if-eqz v8, :cond_2

    .line 17
    invoke-interface {v3, v7}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-interface {v3}, Lz0/n;->r()V

    .line 19
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 20
    invoke-static {v4, v7, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 22
    invoke-static {v6, v4, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 23
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 24
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 25
    invoke-static {v3, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 26
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 27
    invoke-static {v3, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 28
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 29
    invoke-static {v0, v4, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-eqz v0, :cond_5

    const v0, -0x62c0b29a

    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    const v0, -0x615d173a

    .line 31
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    invoke-interface {v3, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    .line 32
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_3

    if-ne v5, v4, :cond_4

    .line 33
    :cond_3
    new-instance v5, Lcom/apple/mediaservices/amsuikit/ui/components/m;

    invoke-direct {v5, v13, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/m;-><init>(Lz0/t0;Lz0/t0;)V

    .line 34
    invoke-interface {v3, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    :cond_4
    move-object v1, v5

    check-cast v1, Loi/l;

    invoke-interface {v3}, Lz0/n;->J()V

    const/4 v5, 0x4

    move-object v0, v2

    const/4 v2, 0x0

    const/4 v4, 0x0

    .line 36
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->AppleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Loi/l;LO0/i;Lz0/n;II)V

    .line 37
    invoke-interface {v3}, Lz0/n;->J()V

    goto :goto_2

    :cond_5
    const v0, -0x62b8ff70

    .line 38
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    const v0, 0x4c5de2

    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    invoke-interface {v3, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    .line 39
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_6

    if-ne v2, v4, :cond_7

    .line 40
    :cond_6
    new-instance v2, Lcom/apple/mediaservices/amsuikit/ui/components/n;

    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/n;-><init>(Lz0/t0;)V

    .line 41
    invoke-interface {v3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 42
    :cond_7
    move-object v0, v2

    check-cast v0, Loi/a;

    invoke-interface {v3}, Lz0/n;->J()V

    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AppleDialogKt;->getLambda$99587204$AMSUIKit_release()Loi/q;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/high16 v11, 0x30000000

    const/16 v12, 0x1fe

    move-object/from16 v10, p1

    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 43
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 44
    :goto_2
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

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

    const/16 v19, 0x0

    const/16 v23, 0x0

    const v24, 0x3fffe

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 45
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 46
    :cond_8
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
