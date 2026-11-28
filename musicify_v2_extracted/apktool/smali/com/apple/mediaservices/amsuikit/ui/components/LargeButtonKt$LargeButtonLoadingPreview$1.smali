.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview(Lz0/n;I)V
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
.field final synthetic $withSubText$delegate:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;->$withSubText$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lz0/t0;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;->invoke$lambda$2$lambda$1$lambda$0(Lz0/t0;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$2$lambda$1$lambda$0(Lz0/t0;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->access$LargeButtonLoadingPreview$lambda$11(Lz0/t0;Z)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 25

    move-object/from16 v5, p1

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v5}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    move-object/from16 v1, p0

    iget-object v1, v1, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;->$withSubText$delegate:Lz0/t0;

    .line 4
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 5
    sget-object v3, LS/e;->a:LS/e$k;

    const/16 v4, 0x30

    .line 6
    invoke-static {v3, v0, v5, v4}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v0

    .line 7
    invoke-interface {v5}, Lz0/n;->m()J

    move-result-wide v3

    .line 8
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 9
    invoke-interface {v5}, Lz0/n;->q()Lz0/J0;

    move-result-object v4

    .line 10
    invoke-static {v2, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 11
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 13
    invoke-interface {v5}, Lz0/n;->k()Lz0/c;

    move-result-object v7

    if-eqz v7, :cond_4

    .line 14
    invoke-interface {v5}, Lz0/n;->G()V

    .line 15
    invoke-interface {v5}, Lz0/n;->g()Z

    move-result v7

    if-eqz v7, :cond_2

    .line 16
    invoke-interface {v5, v6}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 17
    :cond_2
    invoke-interface {v5}, Lz0/n;->r()V

    .line 18
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 19
    invoke-static {v0, v6, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 21
    invoke-static {v4, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 23
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 24
    invoke-static {v5, v0, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 25
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 26
    invoke-static {v5, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 27
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 28
    invoke-static {v2, v0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 29
    invoke-static {v1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->access$LargeButtonLoadingPreview$lambda$10(Lz0/t0;)Z

    move-result v0

    const v2, 0x4c5de2

    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 30
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    .line 31
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, v3, :cond_3

    .line 32
    new-instance v2, Lcom/apple/mediaservices/amsuikit/ui/components/B;

    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/B;-><init>(Lz0/t0;)V

    .line 33
    invoke-interface {v5, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 34
    :cond_3
    move-object v1, v2

    check-cast v1, Loi/l;

    invoke-interface {v5}, Lz0/n;->J()V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v2, 0x0

    const/16 v6, 0x30

    const/16 v7, 0x7c

    invoke-static/range {v0 .. v7}, Lw0/t5;->a(ZLoi/l;LO0/i;ZLw0/p5;Lz0/n;II)V

    const/16 v20, 0x0

    const/16 v22, 0x6

    .line 35
    const-string v0, "With subtext"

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

    .line 36
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 37
    :cond_4
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
