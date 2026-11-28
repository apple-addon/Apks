.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2$WhenMappings;
    }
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
.field final synthetic $buttonContent:Loi/q;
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

.field final synthetic $buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

.field final synthetic $isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/q;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
            "Loi/q<",
            "-",
            "LO0/i;",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonContent:Loi/q;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lz0/r0;Lm1/A;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->invoke$lambda$4$lambda$3$lambda$2(Lz0/r0;Lm1/A;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lz0/r0;Lm1/A;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->invoke$lambda$7$lambda$6$lambda$5(Lz0/r0;Lm1/A;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$4$lambda$3$lambda$2(Lz0/r0;Lm1/A;)Lkotlin/Unit;
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lm1/A;->a()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v0, v2

    .line 16
    long-to-int p1, v0

    .line 17
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method private static final invoke$lambda$7$lambda$6$lambda$5(Lz0/r0;Lm1/A;)Lkotlin/Unit;
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lm1/A;->a()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v0, v2

    .line 16
    long-to-int p1, v0

    .line 17
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    const/4 v1, 0x3

    and-int/lit8 v2, p2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-interface {v8}, Lz0/n;->j()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const v2, 0x6e3c21fe

    .line 3
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 4
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    .line 5
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v4, 0x0

    if-ne v2, v11, :cond_2

    .line 6
    new-instance v2, Lz0/A0;

    invoke-direct {v2, v4}, Lz0/A0;-><init>(I)V

    .line 7
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 8
    :cond_2
    move-object v12, v2

    check-cast v12, Lz0/r0;

    invoke-interface {v8}, Lz0/n;->J()V

    .line 9
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 10
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 11
    check-cast v2, LO1/c;

    invoke-interface {v12}, Lz0/r0;->p()I

    move-result v5

    invoke-interface {v2, v5}, LO1/c;->q1(I)F

    move-result v2

    .line 12
    iget-object v5, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    sget-object v6, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    sget-object v13, LO0/i$a;->a:LO0/i$a;

    const/4 v6, 0x1

    if-eq v5, v6, :cond_b

    const/4 v6, 0x0

    const v15, 0x4c5de2

    if-eq v5, v3, :cond_7

    if-ne v5, v1, :cond_6

    const v1, 0x534f7bd5

    .line 13
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 14
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    iget-object v3, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonContent:Loi/q;

    .line 15
    sget-object v5, LS/e;->a:LS/e$k;

    const/16 v7, 0x30

    .line 16
    invoke-static {v5, v1, v8, v7}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object v1

    .line 17
    invoke-interface {v8}, Lz0/n;->m()J

    move-result-wide v9

    .line 18
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    .line 19
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    move-result-object v7

    .line 20
    invoke-static {v13, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v9

    .line 21
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 23
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    move-result-object v16

    if-eqz v16, :cond_5

    .line 24
    invoke-interface {v8}, Lz0/n;->G()V

    .line 25
    invoke-interface {v8}, Lz0/n;->g()Z

    move-result v6

    if-eqz v6, :cond_3

    .line 26
    invoke-interface {v8, v10}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 27
    :cond_3
    invoke-interface {v8}, Lz0/n;->r()V

    .line 28
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 29
    invoke-static {v1, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 31
    invoke-static {v7, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 32
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 33
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 34
    invoke-static {v8, v1, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 35
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 36
    invoke-static {v8, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 37
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 38
    invoke-static {v9, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object v1, v0

    .line 39
    invoke-static {v13, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v0

    .line 40
    invoke-interface {v3, v8, v4}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;->getTextColor(Lz0/n;I)J

    move-result-wide v2

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v4, v1

    move-wide v1, v2

    const/4 v3, 0x0

    move-object v9, v4

    const-wide/16 v4, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    move-object/from16 v16, v10

    const/16 v10, 0x3c

    move-object/from16 v14, v16

    const/16 p2, 0x36

    .line 41
    invoke-static/range {v0 .. v10}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    const/16 v0, 0xa

    int-to-float v0, v0

    .line 42
    invoke-static {v13, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 43
    invoke-interface {v8, v15}, Lz0/n;->P(I)V

    .line 44
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_4

    .line 45
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/A;

    invoke-direct {v0, v12}, Lcom/apple/mediaservices/amsuikit/ui/components/A;-><init>(Lz0/r0;)V

    .line 46
    invoke-interface {v8, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 47
    :cond_4
    check-cast v0, Loi/l;

    invoke-interface {v8}, Lz0/n;->J()V

    invoke-static {v13, v0}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v0

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v14, v0, v8, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-interface {v8}, Lz0/n;->u()V

    .line 49
    invoke-interface {v8}, Lz0/n;->J()V

    return-void

    .line 50
    :cond_5
    invoke-static {}, LNj/K;->g()V

    throw v6

    :cond_6
    const v0, 0x23b7e03c

    .line 51
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    invoke-interface {v8}, Lz0/n;->J()V

    new-instance v0, Lai/n;

    .line 52
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 53
    throw v0

    :cond_7
    const/16 p2, 0x36

    const v1, 0x5345d27e

    .line 54
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 55
    sget-object v1, LO0/c$a;->e:LO0/e;

    iget-object v3, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    iget-object v14, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonContent:Loi/q;

    .line 56
    invoke-static {v1, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v0

    .line 57
    invoke-interface {v8}, Lz0/n;->m()J

    move-result-wide v9

    .line 58
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    .line 59
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 60
    invoke-static {v13, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v7

    .line 61
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 63
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    move-result-object v10

    if-eqz v10, :cond_a

    .line 64
    invoke-interface {v8}, Lz0/n;->G()V

    .line 65
    invoke-interface {v8}, Lz0/n;->g()Z

    move-result v6

    if-eqz v6, :cond_8

    .line 66
    invoke-interface {v8, v9}, Lz0/n;->H(Loi/a;)V

    goto :goto_2

    .line 67
    :cond_8
    invoke-interface {v8}, Lz0/n;->r()V

    .line 68
    :goto_2
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 69
    invoke-static {v0, v6, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 70
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 71
    invoke-static {v5, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 72
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 73
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 74
    invoke-static {v8, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 75
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 76
    invoke-static {v8, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 77
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 78
    invoke-static {v7, v0, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 79
    invoke-static {v13, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    move-result-object v0

    const-string v1, "loading-spinner"

    invoke-static {v0, v1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    move-result-object v0

    .line 80
    invoke-interface {v3, v8, v4}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;->getTextColor(Lz0/n;I)J

    move-result-wide v1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x3c

    .line 81
    invoke-static/range {v0 .. v10}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 82
    invoke-interface {v8, v15}, Lz0/n;->P(I)V

    .line 83
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_9

    .line 84
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/z;

    invoke-direct {v0, v12}, Lcom/apple/mediaservices/amsuikit/ui/components/z;-><init>(Lz0/r0;)V

    .line 85
    invoke-interface {v8, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 86
    :cond_9
    check-cast v0, Loi/l;

    invoke-interface {v8}, Lz0/n;->J()V

    invoke-static {v13, v0}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LR6/b;->d(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 87
    invoke-interface {v14, v0, v8, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    invoke-interface {v8}, Lz0/n;->u()V

    .line 89
    invoke-interface {v8}, Lz0/n;->J()V

    return-void

    .line 90
    :cond_a
    invoke-static {}, LNj/K;->g()V

    throw v6

    :cond_b
    const/16 p2, 0x36

    const v1, 0x23b7e389

    .line 91
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;->$buttonContent:Loi/q;

    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v13, v8, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v8}, Lz0/n;->J()V

    return-void
.end method
