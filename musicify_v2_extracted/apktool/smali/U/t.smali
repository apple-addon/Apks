.class public final LU/t;
.super LU/B;
.source "MusicApp"


# instance fields
.field public final synthetic H:LU/L;

.field public final synthetic e:Z

.field public final synthetic f:LW/X;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:LO0/e$a;

.field public final synthetic k:LO0/e$b;

.field public final synthetic l:I

.field public final synthetic x:I

.field public final synthetic y:J


# direct methods
.method public constructor <init>(JZLU/m;LW/X;IILO0/e$a;LO0/e$b;IIJLU/L;)V
    .locals 0

    .line 1
    iput-boolean p3, p0, LU/t;->e:Z

    .line 2
    .line 3
    iput-object p5, p0, LU/t;->f:LW/X;

    .line 4
    .line 5
    iput p6, p0, LU/t;->g:I

    .line 6
    .line 7
    iput p7, p0, LU/t;->h:I

    .line 8
    .line 9
    iput-object p8, p0, LU/t;->j:LO0/e$a;

    .line 10
    .line 11
    iput-object p9, p0, LU/t;->k:LO0/e$b;

    .line 12
    .line 13
    iput p10, p0, LU/t;->l:I

    .line 14
    .line 15
    iput p11, p0, LU/t;->x:I

    .line 16
    .line 17
    iput-wide p12, p0, LU/t;->y:J

    .line 18
    .line 19
    iput-object p14, p0, LU/t;->H:LU/L;

    .line 20
    .line 21
    invoke-direct/range {p0 .. p5}, LU/B;-><init>(JZLU/m;LW/X;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final C(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)LU/A;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "+",
            "Lm1/y0;",
            ">;J)",
            "LU/A;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LU/t;->g:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    move/from16 v3, p1

    .line 8
    .line 9
    if-ne v3, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    move v11, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v1, v0, LU/t;->h:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :goto_1
    new-instance v2, LU/A;

    .line 18
    .line 19
    iget-object v1, v0, LU/t;->f:LW/X;

    .line 20
    .line 21
    iget-object v1, v1, LW/X;->b:Lm1/N0;

    .line 22
    .line 23
    invoke-interface {v1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    iget-object v1, v0, LU/t;->H:LU/L;

    .line 28
    .line 29
    iget-object v1, v1, LU/L;->n:LW/A;

    .line 30
    .line 31
    iget v10, v0, LU/t;->x:I

    .line 32
    .line 33
    iget-wide v12, v0, LU/t;->y:J

    .line 34
    .line 35
    iget-boolean v5, v0, LU/t;->e:Z

    .line 36
    .line 37
    iget-object v6, v0, LU/t;->j:LO0/e$a;

    .line 38
    .line 39
    iget-object v7, v0, LU/t;->k:LO0/e$b;

    .line 40
    .line 41
    iget v9, v0, LU/t;->l:I

    .line 42
    .line 43
    move-object/from16 v14, p2

    .line 44
    .line 45
    move-object/from16 v15, p3

    .line 46
    .line 47
    move-object/from16 v4, p4

    .line 48
    .line 49
    move-wide/from16 v17, p5

    .line 50
    .line 51
    move-object/from16 v16, v1

    .line 52
    .line 53
    invoke-direct/range {v2 .. v18}, LU/A;-><init>(ILjava/util/List;ZLO0/e$a;LO0/e$b;LO1/n;IIIJLjava/lang/Object;Ljava/lang/Object;LW/A;J)V

    .line 54
    .line 55
    .line 56
    return-object v2
.end method
