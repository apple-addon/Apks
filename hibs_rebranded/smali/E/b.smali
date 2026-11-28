.class public LE/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE/b$a;,
        LE/b$c;,
        LE/b$b;
    }
.end annotation


# static fields
.field public static final d:Z = false

.field public static final e:I = 0x1e

.field public static final f:I = 0x0

.field public static final g:I = 0x40000000

.field public static final h:I = -0x80000000

.field public static final i:I = -0x1

.field public static final j:I = -0x2

.field public static final k:I = -0x3


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LD/e;",
            ">;"
        }
    .end annotation
.end field

.field public b:LE/b$a;

.field public c:LD/f;


# direct methods
.method public constructor <init>(LD/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LE/b;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LE/b$a;

    .line 12
    .line 13
    invoke-direct {v0}, LE/b$a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LE/b;->b:LE/b$a;

    .line 17
    .line 18
    iput-object p1, p0, LE/b;->c:LD/f;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(LE/b$c;LD/e;Z)Z
    .locals 5

    .line 1
    iget-object v0, p0, LE/b;->b:LE/b$a;

    .line 2
    .line 3
    invoke-virtual {p2}, LD/e;->E()LD/e$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, v0, LE/b$a;->a:LD/e$b;

    .line 8
    .line 9
    iget-object v0, p0, LE/b;->b:LE/b$a;

    .line 10
    .line 11
    invoke-virtual {p2}, LD/e;->b0()LD/e$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, v0, LE/b$a;->b:LD/e$b;

    .line 16
    .line 17
    iget-object v0, p0, LE/b;->b:LE/b$a;

    .line 18
    .line 19
    invoke-virtual {p2}, LD/e;->e0()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iput v1, v0, LE/b$a;->c:I

    .line 24
    .line 25
    iget-object v0, p0, LE/b;->b:LE/b$a;

    .line 26
    .line 27
    invoke-virtual {p2}, LD/e;->A()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, v0, LE/b$a;->d:I

    .line 32
    .line 33
    iget-object v0, p0, LE/b;->b:LE/b$a;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, v0, LE/b$a;->i:Z

    .line 37
    .line 38
    iput-boolean p3, v0, LE/b$a;->j:Z

    .line 39
    .line 40
    iget-object p3, v0, LE/b$a;->a:LD/e$b;

    .line 41
    .line 42
    sget-object v2, LD/e$b;->c:LD/e$b;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne p3, v2, :cond_0

    .line 46
    .line 47
    const/4 p3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p3, 0x0

    .line 50
    :goto_0
    iget-object v4, v0, LE/b$a;->b:LD/e$b;

    .line 51
    .line 52
    if-ne v4, v2, :cond_1

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 v2, 0x0

    .line 57
    :goto_1
    const/4 v4, 0x0

    .line 58
    if-eqz p3, :cond_2

    .line 59
    .line 60
    iget p3, p2, LD/e;->S:F

    .line 61
    .line 62
    cmpl-float p3, p3, v4

    .line 63
    .line 64
    if-lez p3, :cond_2

    .line 65
    .line 66
    const/4 p3, 0x1

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/4 p3, 0x0

    .line 69
    :goto_2
    if-eqz v2, :cond_3

    .line 70
    .line 71
    iget v2, p2, LD/e;->S:F

    .line 72
    .line 73
    cmpl-float v2, v2, v4

    .line 74
    .line 75
    if-lez v2, :cond_3

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const/4 v2, 0x0

    .line 80
    :goto_3
    const/4 v4, 0x4

    .line 81
    if-eqz p3, :cond_4

    .line 82
    .line 83
    iget-object p3, p2, LD/e;->n:[I

    .line 84
    .line 85
    aget p3, p3, v1

    .line 86
    .line 87
    if-ne p3, v4, :cond_4

    .line 88
    .line 89
    sget-object p3, LD/e$b;->a:LD/e$b;

    .line 90
    .line 91
    iput-object p3, v0, LE/b$a;->a:LD/e$b;

    .line 92
    .line 93
    :cond_4
    if-eqz v2, :cond_5

    .line 94
    .line 95
    iget-object p3, p2, LD/e;->n:[I

    .line 96
    .line 97
    aget p3, p3, v3

    .line 98
    .line 99
    if-ne p3, v4, :cond_5

    .line 100
    .line 101
    sget-object p3, LD/e$b;->a:LD/e$b;

    .line 102
    .line 103
    iput-object p3, v0, LE/b$a;->b:LD/e$b;

    .line 104
    .line 105
    :cond_5
    invoke-interface {p1, p2, v0}, LE/b$c;->b(LD/e;LE/b$a;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, LE/b;->b:LE/b$a;

    .line 109
    .line 110
    iget p1, p1, LE/b$a;->e:I

    .line 111
    .line 112
    invoke-virtual {p2, p1}, LD/e;->m1(I)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, LE/b;->b:LE/b$a;

    .line 116
    .line 117
    iget p1, p1, LE/b$a;->f:I

    .line 118
    .line 119
    invoke-virtual {p2, p1}, LD/e;->K0(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, LE/b;->b:LE/b$a;

    .line 123
    .line 124
    iget-boolean p1, p1, LE/b$a;->h:Z

    .line 125
    .line 126
    invoke-virtual {p2, p1}, LD/e;->J0(Z)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p0, LE/b;->b:LE/b$a;

    .line 130
    .line 131
    iget p1, p1, LE/b$a;->g:I

    .line 132
    .line 133
    invoke-virtual {p2, p1}, LD/e;->y0(I)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, LE/b;->b:LE/b$a;

    .line 137
    .line 138
    iput-boolean v1, p1, LE/b$a;->j:Z

    .line 139
    .line 140
    iget-boolean p1, p1, LE/b$a;->i:Z

    .line 141
    .line 142
    return p1
.end method

.method public final b(LD/f;)V
    .locals 9

    .line 1
    iget-object v0, p1, LD/n;->g1:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, LD/f;->J1()LE/b$c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v0, :cond_4

    .line 14
    .line 15
    iget-object v4, p1, LD/n;->g1:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, LD/e;

    .line 22
    .line 23
    instance-of v5, v4, LD/h;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-object v5, v4, LD/e;->e:LE/j;

    .line 29
    .line 30
    iget-object v5, v5, LE/m;->e:LE/g;

    .line 31
    .line 32
    iget-boolean v5, v5, LE/f;->j:Z

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    iget-object v5, v4, LD/e;->f:LE/l;

    .line 37
    .line 38
    iget-object v5, v5, LE/m;->e:LE/g;

    .line 39
    .line 40
    iget-boolean v5, v5, LE/f;->j:Z

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-virtual {v4, v2}, LD/e;->w(I)LD/e$b;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const/4 v6, 0x1

    .line 50
    invoke-virtual {v4, v6}, LD/e;->w(I)LD/e$b;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    sget-object v8, LD/e$b;->c:LD/e$b;

    .line 55
    .line 56
    if-ne v5, v8, :cond_2

    .line 57
    .line 58
    iget v5, v4, LD/e;->l:I

    .line 59
    .line 60
    if-eq v5, v6, :cond_2

    .line 61
    .line 62
    if-ne v7, v8, :cond_2

    .line 63
    .line 64
    iget v5, v4, LD/e;->m:I

    .line 65
    .line 66
    if-eq v5, v6, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {p0, v1, v4, v2}, LE/b;->a(LE/b$c;LD/e;Z)Z

    .line 70
    .line 71
    .line 72
    iget-object v4, p1, LD/f;->l1:LA/f;

    .line 73
    .line 74
    if-eqz v4, :cond_3

    .line 75
    .line 76
    iget-wide v5, v4, LA/f;->c:J

    .line 77
    .line 78
    const-wide/16 v7, 0x1

    .line 79
    .line 80
    add-long/2addr v5, v7

    .line 81
    iput-wide v5, v4, LA/f;->c:J

    .line 82
    .line 83
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    invoke-interface {v1}, LE/b$c;->a()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final c(LD/f;Ljava/lang/String;II)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LD/e;->L()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1}, LD/e;->K()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v1}, LD/e;->Z0(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, LD/e;->Y0(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p3}, LD/e;->m1(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p4}, LD/e;->K0(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, LD/e;->Z0(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, LD/e;->Y0(I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LE/b;->c:LD/f;

    .line 29
    .line 30
    invoke-virtual {p1}, LD/f;->w1()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public d(LD/f;IIIIIIIII)J
    .locals 21

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p5

    move/from16 v4, p7

    .line 2
    invoke-virtual/range {p1 .. p1}, LD/f;->J1()LE/b$c;

    move-result-object v5

    .line 3
    iget-object v6, v1, LD/n;->g1:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v6

    .line 4
    invoke-virtual/range {p1 .. p1}, LD/e;->e0()I

    move-result v7

    .line 5
    invoke-virtual/range {p1 .. p1}, LD/e;->A()I

    move-result v8

    const/16 v9, 0x80

    .line 6
    invoke-static {v2, v9}, LD/k;->b(II)Z

    move-result v9

    const/4 v10, 0x0

    if-nez v9, :cond_1

    const/16 v12, 0x40

    .line 7
    invoke-static {v2, v12}, LD/k;->b(II)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    :goto_1
    if-eqz v2, :cond_a

    const/4 v12, 0x0

    :goto_2
    if-ge v12, v6, :cond_a

    .line 8
    iget-object v13, v1, LD/n;->g1:Ljava/util/ArrayList;

    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LD/e;

    .line 9
    invoke-virtual {v13}, LD/e;->E()LD/e$b;

    move-result-object v14

    sget-object v15, LD/e$b;->c:LD/e$b;

    if-ne v14, v15, :cond_2

    const/4 v14, 0x1

    goto :goto_3

    :cond_2
    const/4 v14, 0x0

    .line 10
    :goto_3
    invoke-virtual {v13}, LD/e;->b0()LD/e$b;

    move-result-object v11

    if-ne v11, v15, :cond_3

    const/4 v11, 0x1

    goto :goto_4

    :cond_3
    const/4 v11, 0x0

    :goto_4
    if-eqz v14, :cond_4

    if-eqz v11, :cond_4

    .line 11
    invoke-virtual {v13}, LD/e;->x()F

    move-result v11

    const/4 v14, 0x0

    cmpl-float v11, v11, v14

    if-lez v11, :cond_4

    const/4 v11, 0x1

    goto :goto_5

    :cond_4
    const/4 v11, 0x0

    .line 12
    :goto_5
    invoke-virtual {v13}, LD/e;->l0()Z

    move-result v14

    if-eqz v14, :cond_6

    if-eqz v11, :cond_6

    :cond_5
    :goto_6
    const/4 v2, 0x0

    goto :goto_7

    .line 13
    :cond_6
    invoke-virtual {v13}, LD/e;->n0()Z

    move-result v14

    if-eqz v14, :cond_7

    if-eqz v11, :cond_7

    goto :goto_6

    .line 14
    :cond_7
    instance-of v11, v13, LD/m;

    if-eqz v11, :cond_8

    goto :goto_6

    .line 15
    :cond_8
    invoke-virtual {v13}, LD/e;->l0()Z

    move-result v11

    if-nez v11, :cond_5

    .line 16
    invoke-virtual {v13}, LD/e;->n0()Z

    move-result v11

    if-eqz v11, :cond_9

    goto :goto_6

    :cond_9
    add-int/lit8 v12, v12, 0x1

    goto :goto_2

    :cond_a
    :goto_7
    const-wide/16 v11, 0x1

    if-eqz v2, :cond_b

    .line 17
    sget-object v13, LA/e;->x:LA/f;

    if-eqz v13, :cond_b

    .line 18
    iget-wide v14, v13, LA/f;->e:J

    add-long/2addr v14, v11

    iput-wide v14, v13, LA/f;->e:J

    :cond_b
    const/high16 v13, 0x40000000    # 2.0f

    if-ne v3, v13, :cond_c

    if-eq v4, v13, :cond_d

    :cond_c
    if-eqz v9, :cond_e

    :cond_d
    const/4 v14, 0x1

    goto :goto_8

    :cond_e
    const/4 v14, 0x0

    :goto_8
    and-int/2addr v2, v14

    const/4 v14, 0x2

    if-eqz v2, :cond_16

    .line 19
    invoke-virtual/range {p1 .. p1}, LD/e;->J()I

    move-result v2

    move/from16 v15, p6

    invoke-static {v2, v15}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 20
    invoke-virtual/range {p1 .. p1}, LD/e;->I()I

    move-result v15

    move/from16 v11, p8

    invoke-static {v15, v11}, Ljava/lang/Math;->min(II)I

    move-result v11

    if-ne v3, v13, :cond_f

    .line 21
    invoke-virtual/range {p1 .. p1}, LD/e;->e0()I

    move-result v12

    if-eq v12, v2, :cond_f

    .line 22
    invoke-virtual {v1, v2}, LD/e;->m1(I)V

    .line 23
    invoke-virtual/range {p1 .. p1}, LD/f;->O1()V

    :cond_f
    if-ne v4, v13, :cond_10

    .line 24
    invoke-virtual/range {p1 .. p1}, LD/e;->A()I

    move-result v2

    if-eq v2, v11, :cond_10

    .line 25
    invoke-virtual {v1, v11}, LD/e;->K0(I)V

    .line 26
    invoke-virtual/range {p1 .. p1}, LD/f;->O1()V

    :cond_10
    if-ne v3, v13, :cond_11

    if-ne v4, v13, :cond_11

    .line 27
    invoke-virtual {v1, v9}, LD/f;->E1(Z)Z

    move-result v2

    const/4 v9, 0x2

    goto :goto_a

    .line 28
    :cond_11
    invoke-virtual {v1, v9}, LD/f;->F1(Z)Z

    move-result v2

    if-ne v3, v13, :cond_12

    .line 29
    invoke-virtual {v1, v9, v10}, LD/f;->G1(ZI)Z

    move-result v11

    and-int/2addr v2, v11

    move v11, v2

    const/4 v2, 0x1

    goto :goto_9

    :cond_12
    move v11, v2

    const/4 v2, 0x0

    :goto_9
    if-ne v4, v13, :cond_13

    const/4 v12, 0x1

    .line 30
    invoke-virtual {v1, v9, v12}, LD/f;->G1(ZI)Z

    move-result v9

    and-int/2addr v9, v11

    add-int/lit8 v2, v2, 0x1

    move/from16 v20, v9

    move v9, v2

    move/from16 v2, v20

    goto :goto_a

    :cond_13
    move v9, v2

    move v2, v11

    :goto_a
    if-eqz v2, :cond_17

    if-ne v3, v13, :cond_14

    const/4 v3, 0x1

    goto :goto_b

    :cond_14
    const/4 v3, 0x0

    :goto_b
    if-ne v4, v13, :cond_15

    const/4 v4, 0x1

    goto :goto_c

    :cond_15
    const/4 v4, 0x0

    .line 31
    :goto_c
    invoke-virtual {v1, v3, v4}, LD/f;->r1(ZZ)V

    goto :goto_d

    :cond_16
    const/4 v2, 0x0

    const/4 v9, 0x0

    :cond_17
    :goto_d
    if-eqz v2, :cond_19

    if-eq v9, v14, :cond_18

    goto :goto_e

    :cond_18
    move-object v1, v0

    goto/16 :goto_1d

    :cond_19
    :goto_e
    if-lez v6, :cond_1a

    .line 32
    invoke-virtual/range {p0 .. p1}, LE/b;->b(LD/f;)V

    .line 33
    :cond_1a
    invoke-virtual/range {p1 .. p1}, LD/f;->K1()I

    move-result v2

    .line 34
    iget-object v3, v0, LE/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v6, :cond_1b

    .line 35
    const-string v4, "First pass"

    invoke-virtual {v0, v1, v4, v7, v8}, LE/b;->c(LD/f;Ljava/lang/String;II)V

    :cond_1b
    if-lez v3, :cond_37

    .line 36
    invoke-virtual/range {p1 .. p1}, LD/e;->E()LD/e$b;

    move-result-object v4

    sget-object v6, LD/e$b;->b:LD/e$b;

    if-ne v4, v6, :cond_1c

    const/4 v12, 0x1

    goto :goto_f

    :cond_1c
    const/4 v12, 0x0

    .line 37
    :goto_f
    invoke-virtual/range {p1 .. p1}, LD/e;->b0()LD/e$b;

    move-result-object v4

    if-ne v4, v6, :cond_1d

    const/4 v4, 0x1

    goto :goto_10

    :cond_1d
    const/4 v4, 0x0

    .line 38
    :goto_10
    invoke-virtual/range {p1 .. p1}, LD/e;->e0()I

    move-result v6

    iget-object v9, v0, LE/b;->c:LD/f;

    invoke-virtual {v9}, LD/e;->L()I

    move-result v9

    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    .line 39
    invoke-virtual/range {p1 .. p1}, LD/e;->A()I

    move-result v9

    iget-object v11, v0, LE/b;->c:LD/f;

    invoke-virtual {v11}, LD/e;->K()I

    move-result v11

    invoke-static {v9, v11}, Ljava/lang/Math;->max(II)I

    move-result v9

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_11
    if-ge v11, v3, :cond_24

    .line 40
    iget-object v15, v0, LE/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LD/e;

    .line 41
    instance-of v10, v15, LD/m;

    if-nez v10, :cond_1e

    move/from16 p5, v2

    move/from16 v16, v7

    move/from16 v17, v8

    goto/16 :goto_12

    .line 42
    :cond_1e
    invoke-virtual {v15}, LD/e;->e0()I

    move-result v10

    .line 43
    invoke-virtual {v15}, LD/e;->A()I

    move-result v14

    move/from16 p5, v2

    const/4 v2, 0x1

    .line 44
    invoke-virtual {v0, v5, v15, v2}, LE/b;->a(LE/b$c;LD/e;Z)Z

    move-result v16

    or-int v2, v13, v16

    .line 45
    iget-object v13, v1, LD/f;->l1:LA/f;

    move/from16 v16, v7

    move/from16 v17, v8

    if-eqz v13, :cond_1f

    .line 46
    iget-wide v7, v13, LA/f;->d:J

    const-wide/16 v18, 0x1

    add-long v7, v7, v18

    iput-wide v7, v13, LA/f;->d:J

    .line 47
    :cond_1f
    invoke-virtual {v15}, LD/e;->e0()I

    move-result v7

    .line 48
    invoke-virtual {v15}, LD/e;->A()I

    move-result v8

    if-eq v7, v10, :cond_21

    .line 49
    invoke-virtual {v15, v7}, LD/e;->m1(I)V

    if-eqz v12, :cond_20

    .line 50
    invoke-virtual {v15}, LD/e;->S()I

    move-result v2

    if-le v2, v6, :cond_20

    .line 51
    invoke-virtual {v15}, LD/e;->S()I

    move-result v2

    sget-object v7, LD/d$b;->d:LD/d$b;

    .line 52
    invoke-virtual {v15, v7}, LD/e;->o(LD/d$b;)LD/d;

    move-result-object v7

    invoke-virtual {v7}, LD/d;->d()I

    move-result v7

    add-int/2addr v2, v7

    .line 53
    invoke-static {v6, v2}, Ljava/lang/Math;->max(II)I

    move-result v6

    :cond_20
    const/4 v2, 0x1

    :cond_21
    if-eq v8, v14, :cond_23

    .line 54
    invoke-virtual {v15, v8}, LD/e;->K0(I)V

    if-eqz v4, :cond_22

    .line 55
    invoke-virtual {v15}, LD/e;->s()I

    move-result v2

    if-le v2, v9, :cond_22

    .line 56
    invoke-virtual {v15}, LD/e;->s()I

    move-result v2

    sget-object v7, LD/d$b;->e:LD/d$b;

    .line 57
    invoke-virtual {v15, v7}, LD/e;->o(LD/d$b;)LD/d;

    move-result-object v7

    invoke-virtual {v7}, LD/d;->d()I

    move-result v7

    add-int/2addr v2, v7

    .line 58
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    move-result v9

    :cond_22
    const/4 v2, 0x1

    .line 59
    :cond_23
    check-cast v15, LD/m;

    .line 60
    invoke-virtual {v15}, LD/m;->E1()Z

    move-result v7

    or-int v13, v2, v7

    :goto_12
    add-int/lit8 v11, v11, 0x1

    move/from16 v2, p5

    move/from16 v7, v16

    move/from16 v8, v17

    const/4 v10, 0x0

    const/4 v14, 0x2

    goto/16 :goto_11

    :cond_24
    move/from16 p5, v2

    move/from16 v16, v7

    move/from16 v17, v8

    const/4 v2, 0x2

    const/4 v7, 0x0

    :goto_13
    if-ge v7, v2, :cond_33

    const/4 v8, 0x0

    :goto_14
    if-ge v8, v3, :cond_31

    .line 61
    iget-object v10, v0, LE/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LD/e;

    .line 62
    instance-of v11, v10, LD/i;

    if-eqz v11, :cond_25

    instance-of v11, v10, LD/m;

    if-eqz v11, :cond_29

    :cond_25
    instance-of v11, v10, LD/h;

    if-eqz v11, :cond_26

    goto :goto_15

    .line 63
    :cond_26
    invoke-virtual {v10}, LD/e;->d0()I

    move-result v11

    const/16 v14, 0x8

    if-ne v11, v14, :cond_27

    goto :goto_15

    .line 64
    :cond_27
    iget-object v11, v10, LD/e;->e:LE/j;

    iget-object v11, v11, LE/m;->e:LE/g;

    iget-boolean v11, v11, LE/f;->j:Z

    if-eqz v11, :cond_28

    iget-object v11, v10, LD/e;->f:LE/l;

    iget-object v11, v11, LE/m;->e:LE/g;

    iget-boolean v11, v11, LE/f;->j:Z

    if-eqz v11, :cond_28

    goto :goto_15

    .line 65
    :cond_28
    instance-of v11, v10, LD/m;

    if-eqz v11, :cond_2a

    :cond_29
    :goto_15
    const-wide/16 v18, 0x1

    goto/16 :goto_17

    .line 66
    :cond_2a
    invoke-virtual {v10}, LD/e;->e0()I

    move-result v11

    .line 67
    invoke-virtual {v10}, LD/e;->A()I

    move-result v14

    .line 68
    invoke-virtual {v10}, LD/e;->q()I

    move-result v15

    const/4 v2, 0x1

    .line 69
    invoke-virtual {v0, v5, v10, v2}, LE/b;->a(LE/b$c;LD/e;Z)Z

    move-result v18

    or-int v13, v13, v18

    .line 70
    iget-object v2, v1, LD/f;->l1:LA/f;

    if-eqz v2, :cond_2b

    .line 71
    iget-wide v0, v2, LA/f;->d:J

    const-wide/16 v18, 0x1

    add-long v0, v0, v18

    iput-wide v0, v2, LA/f;->d:J

    goto :goto_16

    :cond_2b
    const-wide/16 v18, 0x1

    .line 72
    :goto_16
    invoke-virtual {v10}, LD/e;->e0()I

    move-result v0

    .line 73
    invoke-virtual {v10}, LD/e;->A()I

    move-result v1

    if-eq v0, v11, :cond_2d

    .line 74
    invoke-virtual {v10, v0}, LD/e;->m1(I)V

    if-eqz v12, :cond_2c

    .line 75
    invoke-virtual {v10}, LD/e;->S()I

    move-result v0

    if-le v0, v6, :cond_2c

    .line 76
    invoke-virtual {v10}, LD/e;->S()I

    move-result v0

    sget-object v2, LD/d$b;->d:LD/d$b;

    .line 77
    invoke-virtual {v10, v2}, LD/e;->o(LD/d$b;)LD/d;

    move-result-object v2

    invoke-virtual {v2}, LD/d;->d()I

    move-result v2

    add-int/2addr v0, v2

    .line 78
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    move-result v6

    :cond_2c
    const/4 v13, 0x1

    :cond_2d
    if-eq v1, v14, :cond_2f

    .line 79
    invoke-virtual {v10, v1}, LD/e;->K0(I)V

    if-eqz v4, :cond_2e

    .line 80
    invoke-virtual {v10}, LD/e;->s()I

    move-result v0

    if-le v0, v9, :cond_2e

    .line 81
    invoke-virtual {v10}, LD/e;->s()I

    move-result v0

    sget-object v1, LD/d$b;->e:LD/d$b;

    .line 82
    invoke-virtual {v10, v1}, LD/e;->o(LD/d$b;)LD/d;

    move-result-object v1

    invoke-virtual {v1}, LD/d;->d()I

    move-result v1

    add-int/2addr v0, v1

    .line 83
    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    move-result v9

    :cond_2e
    const/4 v13, 0x1

    .line 84
    :cond_2f
    invoke-virtual {v10}, LD/e;->h0()Z

    move-result v0

    if-eqz v0, :cond_30

    invoke-virtual {v10}, LD/e;->q()I

    move-result v0

    if-eq v15, v0, :cond_30

    const/4 v13, 0x1

    :cond_30
    :goto_17
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x2

    goto/16 :goto_14

    :cond_31
    const-wide/16 v18, 0x1

    if-eqz v13, :cond_32

    .line 85
    const-string v0, "intermediate pass"

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v8, v16

    move/from16 v10, v17

    invoke-virtual {v1, v2, v0, v8, v10}, LE/b;->c(LD/f;Ljava/lang/String;II)V

    const/4 v13, 0x0

    goto :goto_18

    :cond_32
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v8, v16

    move/from16 v10, v17

    :goto_18
    add-int/lit8 v7, v7, 0x1

    move-object v0, v1

    move-object v1, v2

    move/from16 v16, v8

    move/from16 v17, v10

    const/4 v2, 0x2

    goto/16 :goto_13

    :cond_33
    move-object v2, v1

    move/from16 v8, v16

    move/from16 v10, v17

    move-object v1, v0

    if-eqz v13, :cond_36

    .line 86
    const-string v0, "2nd pass"

    invoke-virtual {v1, v2, v0, v8, v10}, LE/b;->c(LD/f;Ljava/lang/String;II)V

    .line 87
    invoke-virtual/range {p1 .. p1}, LD/e;->e0()I

    move-result v0

    if-ge v0, v6, :cond_34

    .line 88
    invoke-virtual {v2, v6}, LD/e;->m1(I)V

    const/4 v0, 0x1

    goto :goto_19

    :cond_34
    const/4 v0, 0x0

    .line 89
    :goto_19
    invoke-virtual/range {p1 .. p1}, LD/e;->A()I

    move-result v3

    if-ge v3, v9, :cond_35

    .line 90
    invoke-virtual {v2, v9}, LD/e;->K0(I)V

    goto :goto_1a

    :cond_35
    if-eqz v0, :cond_36

    .line 91
    :goto_1a
    const-string v0, "3rd pass"

    invoke-virtual {v1, v2, v0, v8, v10}, LE/b;->c(LD/f;Ljava/lang/String;II)V

    :cond_36
    :goto_1b
    move/from16 v0, p5

    goto :goto_1c

    :cond_37
    move/from16 p5, v2

    move-object v2, v1

    move-object v1, v0

    goto :goto_1b

    .line 92
    :goto_1c
    invoke-virtual {v2, v0}, LD/f;->X1(I)V

    :goto_1d
    const-wide/16 v2, 0x0

    return-wide v2
.end method

.method public e(LD/f;)V
    .locals 6

    .line 1
    iget-object v0, p0, LE/b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LD/n;->g1:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_2

    .line 14
    .line 15
    iget-object v2, p1, LD/n;->g1:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LD/e;

    .line 22
    .line 23
    invoke-virtual {v2}, LD/e;->E()LD/e$b;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, LD/e$b;->c:LD/e$b;

    .line 28
    .line 29
    if-eq v3, v4, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, LD/e;->E()LD/e$b;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v5, LD/e$b;->d:LD/e$b;

    .line 36
    .line 37
    if-eq v3, v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2}, LD/e;->b0()LD/e$b;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eq v3, v4, :cond_0

    .line 44
    .line 45
    invoke-virtual {v2}, LD/e;->b0()LD/e$b;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    if-ne v3, v5, :cond_1

    .line 50
    .line 51
    :cond_0
    iget-object v3, p0, LE/b;->a:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {p1}, LD/f;->O1()V

    .line 60
    .line 61
    .line 62
    return-void
.end method
