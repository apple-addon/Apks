.class final Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$7$lambda$6$lambda$5(ILz0/t0;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic b(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$7$lambda$4$lambda$3(ILz0/t0;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final invoke$lambda$1(Lz0/t0;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Integer;",
            ">;)I"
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
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final invoke$lambda$2(Lz0/t0;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Integer;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static final invoke$lambda$7$lambda$4$lambda$3(ILz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$1(Lz0/t0;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    rem-int/2addr v0, p0

    .line 8
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$2(Lz0/t0;I)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final invoke$lambda$7$lambda$6$lambda$5(ILz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$1(Lz0/t0;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p0

    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    rem-int/2addr v0, p0

    .line 9
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$2(Lz0/t0;I)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 32

    move-object/from16 v10, p1

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v10}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const v0, 0x6e3c21fe

    .line 3
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 4
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    .line 5
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v0, v11, :cond_2

    const/16 v0, 0x8

    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v0

    .line 7
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 8
    :cond_2
    move-object v12, v0

    check-cast v12, Lz0/t0;

    invoke-interface {v10}, Lz0/n;->J()V

    .line 9
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 10
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v2, 0x6

    invoke-virtual {v1, v10, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object v3

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    move-result-wide v3

    .line 11
    sget-object v5, LV0/a0;->a:LV0/a0$a;

    invoke-static {v0, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v0

    .line 12
    sget-object v3, LS/e;->c:LS/e$l;

    .line 13
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    const/4 v5, 0x0

    .line 14
    invoke-static {v3, v4, v10, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 15
    invoke-interface {v10}, Lz0/n;->m()J

    move-result-wide v4

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 17
    invoke-interface {v10}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 18
    invoke-static {v0, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 19
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 21
    invoke-interface {v10}, Lz0/n;->k()Lz0/c;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_6

    .line 22
    invoke-interface {v10}, Lz0/n;->G()V

    .line 23
    invoke-interface {v10}, Lz0/n;->g()Z

    move-result v7

    if-eqz v7, :cond_3

    .line 24
    invoke-interface {v10, v6}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 25
    :cond_3
    invoke-interface {v10}, Lz0/n;->r()V

    .line 26
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 27
    invoke-static {v3, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 29
    invoke-static {v5, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 30
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 31
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 32
    invoke-static {v10, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 33
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 34
    invoke-static {v10, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 35
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 36
    invoke-static {v0, v3, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 37
    invoke-static {v12}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$1(Lz0/t0;)I

    move-result v0

    .line 38
    new-instance v3, Lkotlin/jvm/internal/D;

    invoke-direct {v3}, Lkotlin/jvm/internal/D;-><init>()V

    .line 39
    sget-object v4, LN1/b;->a:Ljava/util/List;

    .line 40
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    .line 41
    new-instance v5, LN1/a;

    invoke-direct {v5, v3, v4}, LN1/a;-><init>(Lkotlin/jvm/internal/D;I)V

    invoke-static {v5}, LFj/p;->w(Loi/a;)LFj/i;

    move-result-object v3

    .line 42
    invoke-static {v3, v0}, LFj/t;->L(LFj/i;I)LFj/i;

    move-result-object v0

    const/16 v3, 0x3e

    .line 43
    const-string v4, " "

    invoke-static {v0, v4, v8, v3}, LFj/t;->F(LFj/i;Ljava/lang/String;Lcom/apple/android/music/data/emoji/db/dao/d;I)Ljava/lang/String;

    move-result-object v0

    .line 44
    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    .line 45
    invoke-static {v0}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    move-result-object v0

    const/16 v3, 0x3f

    .line 46
    invoke-static {v0, v8, v8, v3}, LFj/t;->F(LFj/i;Ljava/lang/String;Lcom/apple/android/music/data/emoji/db/dao/d;I)Ljava/lang/String;

    move-result-object v0

    .line 47
    invoke-virtual {v1, v10, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    move-result-object v1

    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getTitle1Emph()Lz1/X;

    move-result-object v13

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x3

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const v29, 0xff7fff

    invoke-static/range {v13 .. v29}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    move-result-object v1

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    const v2, 0x3f451eb8    # 0.77f

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/16 v9, 0xd80

    const/16 v10, 0x70

    move-object/from16 v8, p1

    .line 48
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/AutoSizeTextKt;->AutoSizeText-Xh_q3k0(Ljava/lang/String;Lz1/X;FILO0/i;LK1/h;JLz0/n;II)V

    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "size = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v12}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1;->invoke$lambda$1(Lz0/t0;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    move-object v13, v11

    const/4 v11, 0x0

    move-object v14, v12

    const/4 v12, 0x0

    move-object v15, v13

    move-object/from16 v16, v14

    const-wide/16 v13, 0x0

    move-object/from16 v17, v15

    const/4 v15, 0x0

    move-object/from16 v18, v16

    const/16 v16, 0x0

    move-object/from16 v19, v17

    const/16 v17, 0x0

    move-object/from16 v21, v18

    const/16 v18, 0x0

    move-object/from16 v23, v19

    const/16 v19, 0x0

    move-object/from16 v24, v23

    const/16 v23, 0x0

    move-object/from16 v25, v24

    const v24, 0x3fffe

    move-object/from16 v31, v21

    move-object/from16 v30, v25

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v10, v21

    const v13, -0x615d173a

    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 50
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v15, v30

    if-ne v0, v15, :cond_4

    .line 51
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/q;

    move-object/from16 v14, v31

    invoke-direct {v0, v14}, Lcom/apple/mediaservices/amsuikit/ui/components/q;-><init>(Lz0/t0;)V

    .line 52
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    move-object/from16 v14, v31

    .line 53
    :goto_2
    check-cast v0, Loi/a;

    invoke-interface {v10}, Lz0/n;->J()V

    sget-object v16, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;

    invoke-virtual/range {v16 .. v16}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;->getLambda$-1499632618$AMSUIKit_release()Loi/q;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const v11, 0x30000006

    const/16 v12, 0x1fe

    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    invoke-interface {v10, v13}, Lz0/n;->P(I)V

    .line 54
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v15, :cond_5

    .line 55
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/r;

    invoke-direct {v0, v14}, Lcom/apple/mediaservices/amsuikit/ui/components/r;-><init>(Lz0/t0;)V

    .line 56
    invoke-interface {v10, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 57
    :cond_5
    check-cast v0, Loi/a;

    invoke-interface {v10}, Lz0/n;->J()V

    invoke-virtual/range {v16 .. v16}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$AutoSizeTextKt;->getLambda$-641038721$AMSUIKit_release()Loi/q;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const v11, 0x30000006

    const/16 v12, 0x1fe

    invoke-static/range {v0 .. v12}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 58
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 59
    :cond_6
    invoke-static {}, LNj/K;->g()V

    throw v8
.end method
