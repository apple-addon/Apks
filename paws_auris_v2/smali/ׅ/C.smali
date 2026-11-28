.class public final Lׅ/C;
.super Lׅ/P;
.source "_"


# instance fields
.field public final synthetic b0:Lׅ/С;


# direct methods
.method public constructor <init>(Lׅ/С;IFIIIIIIIIIIIIFZFZFZFFFFLׅ/nk0;)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iput-object v1, v0, Lׅ/C;->b0:Lׅ/С;

    move/from16 v1, p2

    move/from16 v2, p3

    move/from16 v3, p4

    move/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    move/from16 v7, p8

    move/from16 v8, p9

    move/from16 v9, p10

    move/from16 v10, p11

    move/from16 v11, p12

    move/from16 v12, p13

    move/from16 v13, p14

    move/from16 v14, p15

    move/from16 v15, p16

    move/from16 v16, p17

    move/from16 v17, p18

    move/from16 v18, p19

    move/from16 v19, p20

    move/from16 v20, p21

    move/from16 v21, p22

    move/from16 v22, p23

    move/from16 v23, p24

    move/from16 v24, p25

    move-object/from16 v25, p26

    .line 1
    invoke-direct/range {v0 .. v25}, Lׅ/P;-><init>(IFIIIIIIIIIIIIFZFZFZFFFFLׅ/nk0;)V

    return-void
.end method


# virtual methods
.method public final m()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/P;->m()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/C;->b0:Lׅ/С;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/С;->b:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/С;->B0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
