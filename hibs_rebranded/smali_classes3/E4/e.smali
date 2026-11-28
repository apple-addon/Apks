.class public LE4/e;
.super LE4/k;
.source "SourceFile"


# instance fields
.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, LE4/k;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V
    .locals 11

    .line 1
    move-object v10, p0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move-object v4, p4

    move/from16 v5, p8

    move/from16 v6, p9

    move-object/from16 v7, p7

    move/from16 v8, p11

    move-object/from16 v9, p12

    .line 2
    invoke-direct/range {v0 .. v9}, LE4/k;-><init>(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V

    move-object/from16 v0, p5

    .line 3
    iput-object v0, v10, LE4/e;->j:Ljava/lang/String;

    move-object/from16 v0, p6

    .line 4
    iput-object v0, v10, LE4/e;->k:Ljava/lang/String;

    move-object/from16 v0, p10

    .line 5
    iput-object v0, v10, LE4/e;->l:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/e;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/e;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LE4/e;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public v(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE4/e;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public w(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE4/e;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE4/e;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
