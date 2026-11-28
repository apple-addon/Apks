.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt;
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 48

    move-object/from16 v4, p1

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v4}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    move-result-object v1

    const/16 v2, 0x18

    int-to-float v2, v2

    .line 5
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v1

    .line 6
    sget-object v2, LO0/c$a;->n:LO0/e$a;

    const/16 v3, 0x20

    int-to-float v3, v3

    .line 7
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    move-result-object v3

    const/16 v5, 0x36

    .line 8
    invoke-static {v3, v2, v4, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 9
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v5

    .line 10
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 11
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 12
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 13
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 15
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v7

    const/16 v25, 0x0

    if-eqz v7, :cond_9

    .line 16
    invoke-interface {v4}, Lz0/n;->G()V

    .line 17
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v7

    if-eqz v7, :cond_2

    .line 18
    invoke-interface {v4, v6}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 19
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 20
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 21
    invoke-static {v2, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 23
    invoke-static {v5, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 25
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 26
    invoke-static {v4, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 27
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 28
    invoke-static {v4, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 29
    sget-object v8, Lo1/g$a;->d:Lo1/g$a$d;

    .line 30
    invoke-static {v1, v8, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/16 v1, 0x12

    .line 31
    invoke-static {v1}, LO1/q;->k(I)J

    move-result-wide v9

    const/16 v20, 0x0

    const/16 v22, 0x6006

    move-object v1, v0

    const-string v0, "IActivityIndicatorView"

    move-object v11, v1

    const/4 v1, 0x0

    move-object v12, v2

    move-object v13, v3

    const-wide/16 v2, 0x0

    move-object v14, v6

    const/4 v6, 0x0

    move-object v15, v7

    const/4 v7, 0x0

    move-object/from16 v16, v8

    const/4 v8, 0x0

    move-object/from16 v17, v5

    move-wide v4, v9

    const-wide/16 v9, 0x0

    move-object/from16 v18, v11

    const/4 v11, 0x0

    move-object/from16 v19, v12

    const/4 v12, 0x0

    move-object/from16 v23, v13

    move-object/from16 v21, v14

    const-wide/16 v13, 0x0

    move-object/from16 v24, v15

    const/4 v15, 0x0

    move-object/from16 v26, v16

    const/16 v16, 0x0

    move-object/from16 v27, v17

    const/16 v17, 0x0

    move-object/from16 v28, v18

    const/16 v18, 0x0

    move-object/from16 v29, v19

    const/16 v19, 0x0

    move-object/from16 v30, v23

    const/16 v23, 0x0

    move-object/from16 v31, v24

    const v24, 0x3ffee

    move-object/from16 v33, v21

    move-object/from16 v38, v26

    move-object/from16 v36, v27

    move-object/from16 v32, v28

    move-object/from16 v35, v29

    move-object/from16 v37, v30

    move-object/from16 v34, v31

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    const/4 v1, 0x0

    const/4 v0, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x7

    move-object/from16 v4, p1

    .line 32
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    const/16 v26, 0xe

    .line 33
    invoke-static/range {v26 .. v26}, LO1/q;->k(I)J

    move-result-wide v4

    .line 34
    sget-wide v2, LV0/y;->c:J

    const/16 v20, 0x0

    const/16 v22, 0x6186

    .line 35
    const-string v0, "Animating"

    const/4 v1, 0x0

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

    const v24, 0x3ffea

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-wide v7, v2

    move-object/from16 v4, v21

    .line 36
    sget-object v9, LO0/c$a;->e:LO0/e;

    const/4 v10, 0x0

    .line 37
    invoke-static {v9, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v0

    .line 38
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v1

    .line 39
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    .line 40
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v2

    move-object/from16 v11, v32

    .line 41
    invoke-static {v11, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v3

    .line 42
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v5

    if-eqz v5, :cond_8

    .line 43
    invoke-interface {v4}, Lz0/n;->G()V

    .line 44
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v5

    if-eqz v5, :cond_3

    move-object/from16 v12, v33

    .line 45
    invoke-interface {v4, v12}, Lz0/n;->H(Loi/a;)V

    :goto_2
    move-object/from16 v13, v34

    goto :goto_3

    :cond_3
    move-object/from16 v12, v33

    .line 46
    invoke-interface {v4}, Lz0/n;->r()V

    goto :goto_2

    .line 47
    :goto_3
    invoke-static {v0, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v14, v35

    .line 48
    invoke-static {v2, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v15, v36

    move-object/from16 v0, v37

    .line 49
    invoke-static {v1, v4, v15, v4, v0}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    move-object/from16 v1, v38

    .line 50
    invoke-static {v3, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v2, 0x6e3c21fe

    .line 51
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 52
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v3

    .line 53
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v3, v5, :cond_4

    .line 54
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-direct {v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;-><init>()V

    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->startAnimating()V

    .line 55
    invoke-interface {v4, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 56
    :cond_4
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-interface {v4}, Lz0/n;->J()V

    .line 57
    invoke-virtual {v3, v4, v10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->Render(Lz0/n;I)V

    .line 58
    invoke-interface {v4}, Lz0/n;->u()V

    move-object/from16 v16, v1

    const/4 v1, 0x0

    move v6, v2

    const-wide/16 v2, 0x0

    move-object/from16 v30, v0

    const/4 v0, 0x0

    move-object/from16 v17, v5

    const/4 v5, 0x0

    move/from16 v18, v6

    const/4 v6, 0x7

    move-object/from16 v40, v16

    move-object/from16 v41, v17

    move-object/from16 v39, v30

    .line 59
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 60
    invoke-static/range {v26 .. v26}, LO1/q;->k(I)J

    move-result-wide v4

    const/16 v20, 0x0

    const/16 v22, 0x6186

    const-string v0, "Stopped (hidden)"

    const/4 v1, 0x0

    const/4 v6, 0x0

    move-wide v2, v7

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v16, v9

    move/from16 v17, v10

    const-wide/16 v9, 0x0

    move-object/from16 v32, v11

    const/4 v11, 0x0

    move-object/from16 v33, v12

    const/4 v12, 0x0

    move-object/from16 v31, v13

    move-object/from16 v29, v14

    const-wide/16 v13, 0x0

    move-object/from16 v36, v15

    const/4 v15, 0x0

    move-object/from16 v18, v16

    const/16 v16, 0x0

    move/from16 v19, v17

    const/16 v17, 0x0

    move-object/from16 v21, v18

    const/16 v18, 0x0

    move/from16 v23, v19

    const/16 v19, 0x0

    move/from16 v24, v23

    const/16 v23, 0x0

    move/from16 v26, v24

    const v24, 0x3ffea

    move-object/from16 v47, v21

    move-object/from16 v45, v29

    move-object/from16 v44, v31

    move-object/from16 v42, v32

    move-object/from16 v43, v33

    move-object/from16 v46, v36

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v4, v21

    .line 61
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorViewPreviewKt;->access$getPreviewBackgroundLight$p()J

    move-result-wide v0

    .line 62
    sget-object v2, LV0/a0;->a:LV0/a0$a;

    move-object/from16 v11, v42

    invoke-static {v11, v0, v1, v2}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    move-result-object v0

    const/16 v1, 0x10

    int-to-float v1, v1

    .line 63
    invoke-static {v0, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v0

    move-object/from16 v1, v47

    const/4 v2, 0x0

    .line 64
    invoke-static {v1, v2}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v1

    .line 65
    invoke-interface {v4}, Lz0/n;->m()J

    move-result-wide v5

    .line 66
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 67
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    move-result-object v5

    .line 68
    invoke-static {v0, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v0

    .line 69
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    move-result-object v6

    if-eqz v6, :cond_7

    .line 70
    invoke-interface {v4}, Lz0/n;->G()V

    .line 71
    invoke-interface {v4}, Lz0/n;->g()Z

    move-result v6

    if-eqz v6, :cond_5

    move-object/from16 v14, v43

    .line 72
    invoke-interface {v4, v14}, Lz0/n;->H(Loi/a;)V

    :goto_4
    move-object/from16 v13, v44

    goto :goto_5

    .line 73
    :cond_5
    invoke-interface {v4}, Lz0/n;->r()V

    goto :goto_4

    .line 74
    :goto_5
    invoke-static {v1, v13, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v14, v45

    .line 75
    invoke-static {v5, v14, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    move-object/from16 v13, v39

    move-object/from16 v15, v46

    .line 76
    invoke-static {v3, v4, v15, v4, v13}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    move-object/from16 v1, v40

    .line 77
    invoke-static {v0, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v6, 0x6e3c21fe

    .line 78
    invoke-interface {v4, v6}, Lz0/n;->P(I)V

    .line 79
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v41

    if-ne v0, v1, :cond_6

    .line 80
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;-><init>()V

    .line 81
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 82
    :cond_6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;

    invoke-interface {v4}, Lz0/n;->J()V

    .line 83
    invoke-virtual {v0, v4, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;->Render(Lz0/n;I)V

    const/16 v0, 0xa

    .line 84
    invoke-static {v0}, LO1/q;->k(I)J

    move-result-wide v0

    .line 85
    sget-wide v2, LV0/y;->d:J

    const/16 v20, 0x0

    const/16 v22, 0x6186

    move-wide v4, v0

    .line 86
    const-string v0, "(empty \u2014 indicator hidden when not animating)"

    const/4 v1, 0x0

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

    const v24, 0x3ffea

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 87
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    .line 88
    invoke-interface/range {p1 .. p1}, Lz0/n;->u()V

    return-void

    .line 89
    :cond_7
    invoke-static {}, LNj/K;->g()V

    throw v25

    .line 90
    :cond_8
    invoke-static {}, LNj/K;->g()V

    throw v25

    .line 91
    :cond_9
    invoke-static {}, LNj/K;->g()V

    throw v25
.end method
