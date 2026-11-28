.class public final LV/A;
.super LI/Q0;
.source "MusicApp"


# instance fields
.field public final b:LV/o;

.field public final c:LW/X;

.field public final d:I

.field public final synthetic e:LW/X;

.field public final synthetic f:LV/Z;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:J


# direct methods
.method public constructor <init>(LV/o;LW/X;ILV/Z;IIJ)V
    .locals 0

    .line 1
    iput-object p2, p0, LV/A;->e:LW/X;

    .line 2
    .line 3
    iput-object p4, p0, LV/A;->f:LV/Z;

    .line 4
    .line 5
    iput p5, p0, LV/A;->g:I

    .line 6
    .line 7
    iput p6, p0, LV/A;->h:I

    .line 8
    .line 9
    iput-wide p7, p0, LV/A;->j:J

    .line 10
    .line 11
    const/4 p4, 0x2

    .line 12
    invoke-direct {p0, p4}, LI/Q0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LV/A;->b:LV/o;

    .line 16
    .line 17
    iput-object p2, p0, LV/A;->c:LW/X;

    .line 18
    .line 19
    iput p3, p0, LV/A;->d:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final C(IIIIJ)LV/I;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LV/A;->b:LV/o;

    .line 6
    .line 7
    invoke-interface {v2, v1}, LW/L;->f(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-interface {v2, v1}, LW/L;->d(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v11

    .line 15
    iget-object v2, v0, LV/A;->c:LW/X;

    .line 16
    .line 17
    move-wide/from16 v13, p5

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1, v13, v14}, LI/Q0;->u(LW/X;IJ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    invoke-static {v13, v14}, LO1/a;->f(J)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-static {v13, v14}, LO1/a;->j(J)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {v13, v14}, LO1/a;->e(J)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    const-string v2, "does not have fixed height"

    .line 41
    .line 42
    invoke-static {v2}, LR/d;->a(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-static {v13, v14}, LO1/a;->i(J)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    :goto_0
    iget-object v4, v0, LV/A;->e:LW/X;

    .line 50
    .line 51
    iget-object v4, v4, LW/X;->b:Lm1/N0;

    .line 52
    .line 53
    invoke-interface {v4}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    iget-object v4, v0, LV/A;->f:LV/Z;

    .line 58
    .line 59
    iget-object v12, v4, LV/Z;->m:LW/A;

    .line 60
    .line 61
    new-instance v4, LV/I;

    .line 62
    .line 63
    iget v6, v0, LV/A;->g:I

    .line 64
    .line 65
    iget v7, v0, LV/A;->h:I

    .line 66
    .line 67
    iget-wide v9, v0, LV/A;->j:J

    .line 68
    .line 69
    move-object v0, v3

    .line 70
    move v3, v2

    .line 71
    move-object v2, v0

    .line 72
    move/from16 v15, p2

    .line 73
    .line 74
    move/from16 v16, p3

    .line 75
    .line 76
    move-object v0, v4

    .line 77
    move/from16 v4, p4

    .line 78
    .line 79
    invoke-direct/range {v0 .. v16}, LV/I;-><init>(ILjava/lang/Object;IILO1/n;IILjava/util/List;JLjava/lang/Object;LW/A;JII)V

    .line 80
    .line 81
    .line 82
    return-object v0
.end method

.method public final s(IIJI)LW/Y;
    .locals 7

    .line 1
    iget v4, p0, LV/A;->d:I

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move-wide v5, p3

    .line 7
    move v3, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, LV/A;->C(IIIIJ)LV/I;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
