.class public LE4/j;
.super LE4/e;
.source "SourceFile"


# instance fields
.field public m:F

.field public n:F

.field public o:F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, LE4/e;-><init>()V

    return-void
.end method

.method public constructor <init>(IFF)V
    .locals 0

    .line 7
    invoke-direct {p0}, LE4/e;-><init>()V

    int-to-float p1, p1

    .line 8
    iput p1, p0, LE4/j;->m:F

    .line 9
    iput p2, p0, LE4/j;->n:F

    .line 10
    iput p3, p0, LE4/j;->o:F

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFFFLjava/lang/String;ZLjava/lang/String;)V
    .locals 14

    .line 1
    move-object v13, p0

    move-object v0, p0

    move-object v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    move/from16 v9, p9

    move-object/from16 v10, p13

    move/from16 v11, p14

    move-object/from16 v12, p15

    .line 2
    invoke-direct/range {v0 .. v12}, LE4/e;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V

    move/from16 v0, p10

    .line 3
    iput v0, v13, LE4/j;->m:F

    move/from16 v0, p11

    .line 4
    iput v0, v13, LE4/j;->n:F

    move/from16 v0, p12

    .line 5
    iput v0, v13, LE4/j;->o:F

    return-void
.end method


# virtual methods
.method public A()F
    .locals 1

    .line 1
    iget v0, p0, LE4/j;->m:F

    .line 2
    .line 3
    return v0
.end method

.method public B(F)V
    .locals 0

    .line 1
    iput p1, p0, LE4/j;->n:F

    .line 2
    .line 3
    return-void
.end method

.method public C(F)V
    .locals 0

    .line 1
    iput p1, p0, LE4/j;->o:F

    .line 2
    .line 3
    return-void
.end method

.method public D(F)V
    .locals 0

    .line 1
    iput p1, p0, LE4/j;->m:F

    .line 2
    .line 3
    return-void
.end method

.method public y()F
    .locals 1

    .line 1
    iget v0, p0, LE4/j;->n:F

    .line 2
    .line 3
    return v0
.end method

.method public z()F
    .locals 1

    .line 1
    iget v0, p0, LE4/j;->o:F

    .line 2
    .line 3
    return v0
.end method
