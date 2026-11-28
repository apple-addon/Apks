.class public Lׅ/z62;
.super Lׅ/w62;
.source "_"


# instance fields
.field public L:I


# direct methods
.method public constructor <init>(ILׅ/el;IIFI)V
    .locals 10

    .line 1
    sget-object v0, Lׅ/c40;->c0:Lׅ/av1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v9, 0x1

    .line 9
    :goto_0
    move-object v2, p0

    .line 10
    move v3, p1

    .line 11
    move-object v4, p2

    .line 12
    move v5, p3

    .line 13
    move v6, p4

    .line 14
    move v7, p5

    .line 15
    move/from16 v8, p6

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    invoke-direct/range {v2 .. v9}, Lׅ/w62;-><init>(ILׅ/el;IIFIZ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public W(Lׅ/x61;IILׅ/sj0;I)V
    .locals 0

    .line 1
    iget-object p1, p1, Lׅ/x61;->х:Lׅ/oy;

    .line 2
    .line 3
    iget p2, p1, Lׅ/oy;->A:I

    .line 4
    .line 5
    if-lez p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    aget-object p1, p1, p2

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    sget-object p2, Lׅ/xc;->i:Ljava/lang/Object;

    .line 15
    .line 16
    if-ne p1, p2, :cond_1

    .line 17
    .line 18
    iget p5, p0, Lׅ/z62;->L:I

    .line 19
    .line 20
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 21
    .line 22
    iget p2, p0, Lׅ/h0;->o:F

    .line 23
    .line 24
    invoke-virtual {p4, p1, p2, p5}, Lׅ/sj0;->y(FFI)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
