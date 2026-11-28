.class public final Lo0/h;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/r;
.implements Lo1/t;


# instance fields
.field public Q:Lo0/i;

.field public final T:Lo0/o;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;)V
    .locals 14

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    move-object/from16 v11, p11

    .line 2
    iput-object v11, p0, Lo0/h;->Q:Lo0/i;

    .line 3
    new-instance v0, Lo0/o;

    const/4 v13, 0x0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v12, p12

    invoke-direct/range {v0 .. v13}, Lo0/o;-><init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)V

    .line 4
    invoke-virtual {p0, v0}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    iput-object v0, p0, Lo0/h;->T:Lo0/o;

    .line 5
    iget-object p0, p0, Lo0/h;->Q:Lo0/i;

    if-eqz p0, :cond_0

    return-void

    .line 6
    :cond_0
    const-string p0, "Do not use SelectionCapableStaticTextModifier unless selectionController != null"

    .line 7
    invoke-static {p0}, LR/d;->b(Ljava/lang/String;)Ljava/lang/Void;

    new-instance p0, Lai/h;

    .line 8
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 9
    throw p0
.end method


# virtual methods
.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lo0/o;->h(Lo1/L;Lm1/u;I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo0/o;->i(Lo1/H;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lo0/o;->k(Lo1/L;Lm1/u;I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final m(Lo1/d0;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lo0/h;->Q:Lo0/i;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo0/i;->d:Lo0/m;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-static {v0, p1, v1, v2}, Lo0/m;->a(Lo0/m;Lo1/d0;Lz1/Q;I)Lo0/m;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lo0/i;->d:Lo0/m;

    .line 14
    .line 15
    iget-object p0, p0, Lo0/i;->b:Lp0/Z;

    .line 16
    .line 17
    invoke-interface {p0}, Lp0/Z;->f()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final n(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lo0/o;->n(Lo1/L;Lm1/u;I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lo0/o;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final s(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/h;->T:Lo0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lo0/o;->s(Lo1/L;Lm1/u;I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
