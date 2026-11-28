.class public Lcom/auraudio/music/peq/view/LineView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final h:[I


# instance fields
.field public a:Lcom/auraudio/music/achart/GraphicalView;

.field public b:LN4/g;

.field public c:LN4/f;

.field public d:Landroid/content/Context;

.field public e:LN4/h;

.field public f:LO4/e;

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const/16 v0, 0x64

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    const v10, -0x80dc

    .line 9
    .line 10
    .line 11
    const v11, -0x8100

    .line 12
    .line 13
    .line 14
    const/high16 v2, -0x1000000

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    const v5, -0x7fff80

    .line 18
    .line 19
    .line 20
    const v6, -0xff0100

    .line 21
    .line 22
    .line 23
    const v7, -0x777778

    .line 24
    .line 25
    .line 26
    const/16 v8, -0x6800

    .line 27
    .line 28
    const v9, -0x6f1170

    .line 29
    .line 30
    .line 31
    filled-new-array/range {v2 .. v11}, [I

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/auraudio/music/peq/view/LineView;->h:[I

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/peq/view/LineView;->g:I

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->d:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    sget-object p1, Lcom/auraudio/music/peq/view/LineView;->h:[I

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const v1, -0x1bb8a

    .line 20
    .line 21
    .line 22
    aput v1, p1, v0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    const v1, 0x55fe4476

    .line 26
    .line 27
    .line 28
    aput v1, p1, v0

    .line 29
    .line 30
    :cond_0
    return-void
.end method


# virtual methods
.method public a(LN4/g;[Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/g;",
            "[",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "[D>;",
            "Ljava/util/List<",
            "[D>;I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    array-length v1, v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_2

    .line 20
    .line 21
    new-instance v4, LN4/h;

    .line 22
    .line 23
    aget-object v5, v0, v3

    .line 24
    .line 25
    move/from16 v6, p5

    .line 26
    .line 27
    invoke-direct {v4, v5, v6}, LN4/h;-><init>(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    move-object/from16 v5, p3

    .line 31
    .line 32
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    check-cast v7, [D

    .line 37
    .line 38
    move-object/from16 v8, p4

    .line 39
    .line 40
    invoke-interface {v8, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    check-cast v9, [D

    .line 45
    .line 46
    array-length v10, v7

    .line 47
    const/4 v11, 0x0

    .line 48
    :goto_1
    if-ge v11, v10, :cond_1

    .line 49
    .line 50
    aget-wide v12, v7, v11

    .line 51
    .line 52
    aget-wide v14, v9, v11

    .line 53
    .line 54
    invoke-virtual {v4, v12, v13, v14, v15}, LN4/h;->a(DD)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v11, v11, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object/from16 v11, p1

    .line 61
    .line 62
    invoke-virtual {v11, v4}, LN4/g;->c(LN4/h;)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    :goto_2
    return-void
.end method

.method public b()LN4/g;
    .locals 1

    .line 1
    new-instance v0, LN4/g;

    .line 2
    .line 3
    invoke-direct {v0}, LN4/g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->b()LN4/g;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iput-object v4, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    new-array v6, v1, [D

    .line 16
    .line 17
    aput-wide v2, v6, v0

    .line 18
    .line 19
    new-array v7, v1, [D

    .line 20
    .line 21
    aput-wide v2, v7, v0

    .line 22
    .line 23
    const-string v5, ""

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    move-object v3, p0

    .line 27
    invoke-virtual/range {v3 .. v8}, Lcom/auraudio/music/peq/view/LineView;->g(LN4/g;Ljava/lang/String;[D[DI)LN4/h;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->e:LN4/h;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, LN4/g;->c(LN4/h;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/peq/view/LineView;->e(Ljava/lang/String;Ljava/lang/String;)LO4/e;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, LM4/i;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 45
    .line 46
    invoke-direct {p2, v0, p1}, LM4/i;-><init>(LN4/g;LO4/e;)V

    .line 47
    .line 48
    .line 49
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->d:Landroid/content/Context;

    .line 52
    .line 53
    invoke-direct {p1, v0, p2}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 57
    .line 58
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 59
    .line 60
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->b()LN4/g;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iput-object v4, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    new-array v6, v1, [D

    .line 16
    .line 17
    aput-wide v2, v6, v0

    .line 18
    .line 19
    new-array v7, v1, [D

    .line 20
    .line 21
    aput-wide v2, v7, v0

    .line 22
    .line 23
    const-string v5, ""

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    move-object v3, p0

    .line 27
    invoke-virtual/range {v3 .. v8}, Lcom/auraudio/music/peq/view/LineView;->g(LN4/g;Ljava/lang/String;[D[DI)LN4/h;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->e:LN4/h;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, LN4/g;->c(LN4/h;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/peq/view/LineView;->f(Ljava/lang/String;Ljava/lang/String;)LO4/e;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 43
    .line 44
    new-instance p2, LM4/i;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 47
    .line 48
    invoke-direct {p2, v0, p1}, LM4/i;-><init>(LN4/g;LO4/e;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->d:Landroid/content/Context;

    .line 54
    .line 55
    invoke-direct {p1, v0, p2}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 59
    .line 60
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 61
    .line 62
    return-object p1
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)LO4/e;
    .locals 4

    .line 1
    new-instance v0, LO4/e;

    .line 2
    .line 3
    invoke-direct {v0}, LO4/e;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, LO4/b;->W(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, LO4/e;->X2(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, LO4/e;->m3(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/high16 p1, 0x41a00000    # 20.0f

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LO4/b;->c0(F)V

    .line 19
    .line 20
    .line 21
    const/high16 p1, 0x41f00000    # 30.0f

    .line 22
    .line 23
    invoke-virtual {v0, p1}, LO4/e;->t2(F)V

    .line 24
    .line 25
    .line 26
    const/high16 p1, -0x1000000

    .line 27
    .line 28
    invoke-virtual {v0, p1}, LO4/b;->Y(I)V

    .line 29
    .line 30
    .line 31
    const/high16 p2, 0x41c80000    # 25.0f

    .line 32
    .line 33
    invoke-virtual {v0, p2}, LO4/b;->k0(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, LO4/b;->j0(I)V

    .line 37
    .line 38
    .line 39
    const/high16 p2, 0x41700000    # 15.0f

    .line 40
    .line 41
    invoke-virtual {v0, p2}, LO4/b;->m0(F)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, LO4/e;->U2(I)V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {v0, v2, p1}, LO4/e;->j3(II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v2}, LO4/b;->D0(Z)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, LO4/e;->g3(Landroid/graphics/Paint$Align;)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x5

    .line 60
    filled-new-array {p1, p1, v2, p1}, [I

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, LO4/b;->n0([I)V

    .line 65
    .line 66
    .line 67
    new-instance p1, LO4/f;

    .line 68
    .line 69
    invoke-direct {p1}, LO4/f;-><init>()V

    .line 70
    .line 71
    .line 72
    const/high16 v3, 0x40c00000    # 6.0f

    .line 73
    .line 74
    invoke-virtual {p1, v3}, LO4/f;->V(F)V

    .line 75
    .line 76
    .line 77
    const v3, -0xffff01

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v3}, LO4/d;->m(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, p2}, LO4/f;->P(F)V

    .line 84
    .line 85
    .line 86
    const/high16 p2, 0x40400000    # 3.0f

    .line 87
    .line 88
    invoke-virtual {p1, p2}, LO4/f;->N(F)V

    .line 89
    .line 90
    .line 91
    sget-object p2, LM4/m;->g:LM4/m;

    .line 92
    .line 93
    invoke-virtual {p1, p2}, LO4/f;->X(LM4/m;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v1}, LO4/f;->S(Z)V

    .line 97
    .line 98
    .line 99
    const/4 p2, -0x1

    .line 100
    invoke-virtual {p1, p2}, LO4/f;->T(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v1}, LO4/f;->U(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p1}, LO4/b;->b(LO4/d;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p2}, LO4/e;->D2(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v2, v2}, LO4/e;->G2(ZZ)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, LO4/b;->x0(Z)V

    .line 116
    .line 117
    .line 118
    const/16 p1, 0x15

    .line 119
    .line 120
    invoke-virtual {v0, p1}, LO4/e;->f3(I)V

    .line 121
    .line 122
    .line 123
    const/16 p1, 0xb

    .line 124
    .line 125
    invoke-virtual {v0, p1}, LO4/e;->Q2(I)V

    .line 126
    .line 127
    .line 128
    const-wide/high16 p1, 0x4024000000000000L    # 10.0

    .line 129
    .line 130
    invoke-virtual {v0, p1, p2}, LO4/e;->Z2(D)V

    .line 131
    .line 132
    .line 133
    const-wide/high16 p1, -0x3fdc000000000000L    # -10.0

    .line 134
    .line 135
    invoke-virtual {v0, p1, p2}, LO4/e;->c3(D)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, LO4/b;->i0(Z)V

    .line 139
    .line 140
    .line 141
    return-object v0
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;)LO4/e;
    .locals 6

    .line 1
    new-instance v0, LO4/e;

    .line 2
    .line 3
    invoke-direct {v0}, LO4/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LO4/e;->X2(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, LO4/e;->m3(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/high16 p1, 0x41a00000    # 20.0f

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LO4/b;->c0(F)V

    .line 15
    .line 16
    .line 17
    const/high16 p2, 0x41f00000    # 30.0f

    .line 18
    .line 19
    invoke-virtual {v0, p2}, LO4/e;->t2(F)V

    .line 20
    .line 21
    .line 22
    const/high16 p2, -0x1000000

    .line 23
    .line 24
    invoke-virtual {v0, p2}, LO4/b;->Y(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, -0x1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v2}, LO4/b;->Y(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const v3, 0x7f0703ec

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 49
    .line 50
    .line 51
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    goto :goto_0

    .line 53
    :catch_0
    move-exception v1

    .line 54
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    const/16 v1, 0x8

    .line 58
    .line 59
    :goto_0
    int-to-float v1, v1

    .line 60
    invoke-virtual {v0, v1}, LO4/b;->k0(F)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const/4 v1, -0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    const/high16 v1, -0x1000000

    .line 72
    .line 73
    :goto_1
    invoke-virtual {v0, v1}, LO4/b;->j0(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, p1}, LO4/b;->m0(F)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, LO4/e;->U2(I)V

    .line 80
    .line 81
    .line 82
    const/4 p1, 0x0

    .line 83
    invoke-virtual {v0, p1, v1}, LO4/e;->j3(II)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p1}, LO4/b;->D0(Z)V

    .line 87
    .line 88
    .line 89
    sget-object v1, Landroid/graphics/Paint$Align;->RIGHT:Landroid/graphics/Paint$Align;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, LO4/e;->g3(Landroid/graphics/Paint$Align;)V

    .line 92
    .line 93
    .line 94
    const/high16 v1, 0x41200000    # 10.0f

    .line 95
    .line 96
    invoke-virtual {v0, v1}, LO4/e;->k3(F)V

    .line 97
    .line 98
    .line 99
    const/16 v1, 0x1e

    .line 100
    .line 101
    const/4 v3, -0x6

    .line 102
    const/16 v4, 0x2a

    .line 103
    .line 104
    filled-new-array {v1, v4, v3, v4}, [I

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, LO4/b;->n0([I)V

    .line 109
    .line 110
    .line 111
    new-instance v1, LO4/f;

    .line 112
    .line 113
    invoke-direct {v1}, LO4/f;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, p2}, LO4/d;->m(I)V

    .line 117
    .line 118
    .line 119
    const/high16 v3, 0x41700000    # 15.0f

    .line 120
    .line 121
    invoke-virtual {v1, v3}, LO4/f;->P(F)V

    .line 122
    .line 123
    .line 124
    const/high16 v3, 0x40400000    # 3.0f

    .line 125
    .line 126
    invoke-virtual {v1, v3}, LO4/f;->N(F)V

    .line 127
    .line 128
    .line 129
    sget-object v3, LM4/m;->c:LM4/m;

    .line 130
    .line 131
    invoke-virtual {v1, v3}, LO4/f;->X(LM4/m;)V

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x1

    .line 135
    invoke-virtual {v1, v3}, LO4/f;->S(Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v2}, LO4/f;->T(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v3}, LO4/f;->U(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v1}, LO4/b;->b(LO4/d;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v2}, LO4/e;->D2(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_2

    .line 155
    .line 156
    invoke-virtual {v0, p2}, LO4/e;->D2(I)V

    .line 157
    .line 158
    .line 159
    :cond_2
    invoke-virtual {v0, p1, p1}, LO4/e;->G2(ZZ)V

    .line 160
    .line 161
    .line 162
    const/16 v1, 0x1a

    .line 163
    .line 164
    invoke-virtual {v0, v1}, LO4/e;->f3(I)V

    .line 165
    .line 166
    .line 167
    const/16 v1, 0xb

    .line 168
    .line 169
    invoke-virtual {v0, v1}, LO4/e;->Q2(I)V

    .line 170
    .line 171
    .line 172
    const-wide/high16 v1, 0x402a000000000000L    # 13.0

    .line 173
    .line 174
    invoke-virtual {v0, v1, v2}, LO4/e;->Z2(D)V

    .line 175
    .line 176
    .line 177
    const-wide/high16 v1, -0x3fd6000000000000L    # -13.0

    .line 178
    .line 179
    invoke-virtual {v0, v1, v2}, LO4/e;->c3(D)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, p1}, LO4/b;->i0(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, p1, p1}, LO4/e;->o3(ZZ)V

    .line 186
    .line 187
    .line 188
    const/16 v1, 0xbc

    .line 189
    .line 190
    const/16 v2, 0x3c

    .line 191
    .line 192
    const/16 v4, 0xc8

    .line 193
    .line 194
    const/16 v5, 0xff

    .line 195
    .line 196
    invoke-static {v4, v5, v1, v2}, Landroid/graphics/Color;->argb(IIII)I

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    invoke-virtual {v0, v1}, LO4/b;->Z(I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_3

    .line 208
    .line 209
    invoke-virtual {v0, p2}, LO4/b;->Z(I)V

    .line 210
    .line 211
    .line 212
    :cond_3
    invoke-virtual {v0, v3}, LO4/b;->X(Z)V

    .line 213
    .line 214
    .line 215
    const/16 p2, 0x32

    .line 216
    .line 217
    invoke-static {p2, v5, p1, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    invoke-virtual {v0, p2}, LO4/e;->y2(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 225
    .line 226
    .line 227
    move-result p2

    .line 228
    if-eqz p2, :cond_4

    .line 229
    .line 230
    const p2, -0x66c7c7c8

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, p2}, LO4/e;->y2(I)V

    .line 234
    .line 235
    .line 236
    :cond_4
    invoke-virtual {v0, p1}, LO4/b;->y0(Z)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v3}, LO4/b;->z0(Z)V

    .line 240
    .line 241
    .line 242
    const/high16 p1, 0x40000000    # 2.0f

    .line 243
    .line 244
    invoke-virtual {v0, p1}, LO4/b;->h0(F)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v3}, LO4/b;->w0(Z)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v3, v3}, LO4/b;->C0(ZZ)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v3}, LO4/b;->v0(Z)V

    .line 254
    .line 255
    .line 256
    return-object v0
.end method

.method public g(LN4/g;Ljava/lang/String;[D[DI)LN4/h;
    .locals 4

    .line 1
    new-instance p1, LN4/h;

    .line 2
    .line 3
    invoke-direct {p1, p2, p5}, LN4/h;-><init>(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    array-length p2, p3

    .line 7
    const/4 p5, 0x0

    .line 8
    :goto_0
    if-ge p5, p2, :cond_0

    .line 9
    .line 10
    aget-wide v0, p3, p5

    .line 11
    .line 12
    aget-wide v2, p4, p5

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1, v2, v3}, LN4/h;->a(DD)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p5, p5, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object p1
.end method

.method public getTimeSeriesDataset()LN4/g;
    .locals 5

    .line 1
    new-instance v0, LN4/g;

    .line 2
    .line 3
    invoke-direct {v0}, LN4/g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 7
    .line 8
    new-instance v0, LN4/f;

    .line 9
    .line 10
    const-string v1, "\u65e0\u7528\u6807\u9898"

    .line 11
    .line 12
    invoke-direct {v0, v1}, LN4/f;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget v1, p0, Lcom/auraudio/music/peq/view/LineView;->g:I

    .line 19
    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 23
    .line 24
    new-instance v2, Ljava/util/Date;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 27
    .line 28
    .line 29
    const-wide/16 v3, 0x0

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3, v4}, LN4/f;->C(Ljava/util/Date;D)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LN4/g;->c(LN4/h;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 45
    .line 46
    return-object v0
.end method

.method public final h()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "miku"

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public i(ZZZZII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO4/b;->x0(Z)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, LO4/b;->X(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 12
    .line 13
    invoke-virtual {p1, p3}, LO4/b;->A0(Z)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 17
    .line 18
    const/4 p2, 0x2

    .line 19
    const/4 p3, 0x1

    .line 20
    const/4 v0, 0x3

    .line 21
    filled-new-array {v0, p2, p3, p2}, [I

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, LO4/b;->n0([I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 29
    .line 30
    invoke-virtual {p1, p4}, LO4/b;->s0(Z)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 34
    .line 35
    invoke-virtual {p1, p5}, LO4/e;->D2(I)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 39
    .line 40
    invoke-virtual {p1, p5}, LO4/b;->Z(I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-virtual {p1, p2}, LO4/b;->p(I)LO4/d;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1, p6}, LO4/d;->m(I)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public j([D)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LN4/g;->i(LN4/h;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 9
    .line 10
    invoke-virtual {v0}, LN4/h;->d()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    array-length v1, p1

    .line 15
    if-ge v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 18
    .line 19
    new-instance v2, Ljava/util/Date;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 22
    .line 23
    .line 24
    aget-wide v3, p1, v0

    .line 25
    .line 26
    invoke-virtual {v1, v2, v3, v4}, LN4/f;->C(Ljava/util/Date;D)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->c:LN4/f;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, LN4/g;->c(LN4/h;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public k(Ljava/lang/String;[D[D)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->e:LN4/h;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LN4/g;->i(LN4/h;)V

    .line 6
    .line 7
    .line 8
    iget-object v3, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    move-object v2, p0

    .line 12
    move-object v4, p1

    .line 13
    move-object v5, p2

    .line 14
    move-object v6, p3

    .line 15
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/peq/view/LineView;->g(LN4/g;Ljava/lang/String;[D[DI)LN4/h;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->e:LN4/h;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 22
    .line 23
    invoke-virtual {p2, p1}, LN4/g;->c(LN4/h;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public l([Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "[D>;",
            "Ljava/util/List<",
            "[D>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LN4/g;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 7
    .line 8
    invoke-virtual {v0}, LO4/b;->U()V

    .line 9
    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    const/4 v2, 0x1

    .line 14
    add-int/lit8 v3, v0, -0x1

    .line 15
    .line 16
    const/high16 v4, 0x40400000    # 3.0f

    .line 17
    .line 18
    const/high16 v5, 0x41700000    # 15.0f

    .line 19
    .line 20
    if-ge v1, v3, :cond_0

    .line 21
    .line 22
    new-instance v3, LO4/f;

    .line 23
    .line 24
    invoke-direct {v3}, LO4/f;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v6, Lcom/auraudio/music/peq/view/LineView;->h:[I

    .line 28
    .line 29
    aget v6, v6, v1

    .line 30
    .line 31
    invoke-virtual {v3, v6}, LO4/d;->m(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v5}, LO4/f;->P(F)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v4}, LO4/f;->N(F)V

    .line 38
    .line 39
    .line 40
    sget-object v4, LM4/m;->g:LM4/m;

    .line 41
    .line 42
    invoke-virtual {v3, v4}, LO4/f;->X(LM4/m;)V

    .line 43
    .line 44
    .line 45
    const/high16 v4, 0x3f800000    # 1.0f

    .line 46
    .line 47
    invoke-virtual {v3, v4}, LO4/f;->V(F)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v2}, LO4/f;->U(Z)V

    .line 51
    .line 52
    .line 53
    sget-object v2, LO4/a;->g:LO4/a;

    .line 54
    .line 55
    invoke-virtual {v3, v2}, LO4/d;->t(LO4/a;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 59
    .line 60
    invoke-virtual {v2, v3}, LO4/b;->b(LO4/d;)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    new-instance v0, LO4/f;

    .line 67
    .line 68
    invoke-direct {v0}, LO4/f;-><init>()V

    .line 69
    .line 70
    .line 71
    const v1, -0xffff01

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, LO4/d;->m(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v5}, LO4/f;->P(F)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v4}, LO4/f;->N(F)V

    .line 81
    .line 82
    .line 83
    sget-object v1, LM4/m;->g:LM4/m;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, LO4/f;->X(LM4/m;)V

    .line 86
    .line 87
    .line 88
    const/high16 v1, 0x40c00000    # 6.0f

    .line 89
    .line 90
    invoke-virtual {v0, v1}, LO4/f;->V(F)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2}, LO4/f;->U(Z)V

    .line 94
    .line 95
    .line 96
    sget-object v1, LO4/a;->f:LO4/a;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, LO4/d;->t(LO4/a;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 102
    .line 103
    invoke-virtual {v1, v0}, LO4/b;->b(LO4/d;)V

    .line 104
    .line 105
    .line 106
    iget-object v3, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    move-object v2, p0

    .line 110
    move-object v4, p1

    .line 111
    move-object v5, p2

    .line 112
    move-object v6, p3

    .line 113
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/peq/view/LineView;->a(LN4/g;[Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 117
    .line 118
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public m([Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZD)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "[D>;",
            "Ljava/util/List<",
            "[D>;ZD)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LN4/g;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 7
    .line 8
    invoke-virtual {v0}, LO4/b;->U()V

    .line 9
    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v0, :cond_0

    .line 15
    .line 16
    new-instance v3, LO4/f;

    .line 17
    .line 18
    invoke-direct {v3}, LO4/f;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v4, Lcom/auraudio/music/peq/view/LineView;->h:[I

    .line 22
    .line 23
    aget v4, v4, v2

    .line 24
    .line 25
    invoke-virtual {v3, v4}, LO4/d;->m(I)V

    .line 26
    .line 27
    .line 28
    const/high16 v4, 0x41700000    # 15.0f

    .line 29
    .line 30
    invoke-virtual {v3, v4}, LO4/f;->P(F)V

    .line 31
    .line 32
    .line 33
    const/high16 v4, 0x40400000    # 3.0f

    .line 34
    .line 35
    invoke-virtual {v3, v4}, LO4/f;->N(F)V

    .line 36
    .line 37
    .line 38
    sget-object v4, LM4/m;->g:LM4/m;

    .line 39
    .line 40
    invoke-virtual {v3, v4}, LO4/f;->X(LM4/m;)V

    .line 41
    .line 42
    .line 43
    const/high16 v4, 0x40000000    # 2.0f

    .line 44
    .line 45
    invoke-virtual {v3, v4}, LO4/f;->V(F)V

    .line 46
    .line 47
    .line 48
    const/4 v4, 0x1

    .line 49
    invoke-virtual {v3, v4}, LO4/f;->U(Z)V

    .line 50
    .line 51
    .line 52
    sget-object v4, LO4/a;->f:LO4/a;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, LO4/d;->t(LO4/a;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 58
    .line 59
    invoke-virtual {v4, v3}, LO4/b;->b(LO4/d;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 66
    .line 67
    const/high16 v2, -0x10000

    .line 68
    .line 69
    invoke-virtual {v0, v2}, LO4/b;->j0(I)V

    .line 70
    .line 71
    .line 72
    iget-object v4, p0, Lcom/auraudio/music/peq/view/LineView;->b:LN4/g;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    move-object v3, p0

    .line 76
    move-object v5, p1

    .line 77
    move-object v6, p2

    .line 78
    move-object v7, p3

    .line 79
    invoke-virtual/range {v3 .. v8}, Lcom/auraudio/music/peq/view/LineView;->a(LN4/g;[Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V

    .line 80
    .line 81
    .line 82
    if-eqz p4, :cond_4

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 85
    .line 86
    invoke-virtual {p1, v1}, LO4/e;->Q2(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, [D

    .line 94
    .line 95
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 96
    .line 97
    const/16 p3, 0x18

    .line 98
    .line 99
    aget-wide p3, p1, p3

    .line 100
    .line 101
    const-string v0, ""

    .line 102
    .line 103
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 107
    .line 108
    const/16 p3, 0x28

    .line 109
    .line 110
    aget-wide p3, p1, p3

    .line 111
    .line 112
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 116
    .line 117
    const/16 p3, 0x35

    .line 118
    .line 119
    aget-wide p3, p1, p3

    .line 120
    .line 121
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 125
    .line 126
    const/16 p3, 0x40

    .line 127
    .line 128
    aget-wide p3, p1, p3

    .line 129
    .line 130
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 134
    .line 135
    const/16 p3, 0x49

    .line 136
    .line 137
    aget-wide p3, p1, p3

    .line 138
    .line 139
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 143
    .line 144
    const/16 p3, 0x50

    .line 145
    .line 146
    aget-wide p3, p1, p3

    .line 147
    .line 148
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 152
    .line 153
    const/16 p3, 0x57

    .line 154
    .line 155
    aget-wide p3, p1, p3

    .line 156
    .line 157
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 161
    .line 162
    const/16 p3, 0x5d

    .line 163
    .line 164
    aget-wide p3, p1, p3

    .line 165
    .line 166
    new-instance v1, LO4/e$b;

    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    const v3, -0x55c7c7c8

    .line 173
    .line 174
    .line 175
    const/16 v4, 0x24

    .line 176
    .line 177
    const/16 v5, 0x71

    .line 178
    .line 179
    const/16 v6, 0xf9

    .line 180
    .line 181
    const/16 v7, 0xff

    .line 182
    .line 183
    if-nez v2, :cond_1

    .line 184
    .line 185
    invoke-static {v7, v6, v5, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    goto :goto_1

    .line 190
    :cond_1
    const v2, -0x55c7c7c8

    .line 191
    .line 192
    .line 193
    :goto_1
    const/4 v8, 0x2

    .line 194
    invoke-direct {v1, v2, v8}, LO4/e$b;-><init>(II)V

    .line 195
    .line 196
    .line 197
    const-string v2, "100"

    .line 198
    .line 199
    invoke-virtual {p2, p3, p4, v2, v1}, LO4/e;->Q0(DLjava/lang/String;LO4/e$b;)V

    .line 200
    .line 201
    .line 202
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 203
    .line 204
    const/16 p3, 0x85

    .line 205
    .line 206
    aget-wide p3, p1, p3

    .line 207
    .line 208
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 212
    .line 213
    const/16 p3, 0x9c

    .line 214
    .line 215
    aget-wide p3, p1, p3

    .line 216
    .line 217
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 221
    .line 222
    const/16 p3, 0xad

    .line 223
    .line 224
    aget-wide p3, p1, p3

    .line 225
    .line 226
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 230
    .line 231
    const/16 p3, 0xba

    .line 232
    .line 233
    aget-wide p3, p1, p3

    .line 234
    .line 235
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 239
    .line 240
    const/16 p3, 0xc4

    .line 241
    .line 242
    aget-wide p3, p1, p3

    .line 243
    .line 244
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 248
    .line 249
    const/16 p3, 0xcd

    .line 250
    .line 251
    aget-wide p3, p1, p3

    .line 252
    .line 253
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 254
    .line 255
    .line 256
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 257
    .line 258
    const/16 p3, 0xd5

    .line 259
    .line 260
    aget-wide p3, p1, p3

    .line 261
    .line 262
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 263
    .line 264
    .line 265
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 266
    .line 267
    const/16 p3, 0xdc

    .line 268
    .line 269
    aget-wide p3, p1, p3

    .line 270
    .line 271
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 272
    .line 273
    .line 274
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 275
    .line 276
    const/16 p3, 0xe3

    .line 277
    .line 278
    aget-wide p3, p1, p3

    .line 279
    .line 280
    new-instance v1, LO4/e$b;

    .line 281
    .line 282
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-nez v2, :cond_2

    .line 287
    .line 288
    invoke-static {v7, v6, v5, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    goto :goto_2

    .line 293
    :cond_2
    const v2, -0x55c7c7c8

    .line 294
    .line 295
    .line 296
    :goto_2
    invoke-direct {v1, v2, v8}, LO4/e$b;-><init>(II)V

    .line 297
    .line 298
    .line 299
    const-string v2, "1k"

    .line 300
    .line 301
    invoke-virtual {p2, p3, p4, v2, v1}, LO4/e;->Q0(DLjava/lang/String;LO4/e$b;)V

    .line 302
    .line 303
    .line 304
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 305
    .line 306
    const/16 p3, 0x10b

    .line 307
    .line 308
    aget-wide p3, p1, p3

    .line 309
    .line 310
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 314
    .line 315
    const/16 p3, 0x123

    .line 316
    .line 317
    aget-wide p3, p1, p3

    .line 318
    .line 319
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 320
    .line 321
    .line 322
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 323
    .line 324
    const/16 p3, 0x134

    .line 325
    .line 326
    aget-wide p3, p1, p3

    .line 327
    .line 328
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 329
    .line 330
    .line 331
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 332
    .line 333
    const/16 p3, 0x141

    .line 334
    .line 335
    aget-wide p3, p1, p3

    .line 336
    .line 337
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 338
    .line 339
    .line 340
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 341
    .line 342
    const/16 p3, 0x14c

    .line 343
    .line 344
    aget-wide p3, p1, p3

    .line 345
    .line 346
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 347
    .line 348
    .line 349
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 350
    .line 351
    const/16 p3, 0x155

    .line 352
    .line 353
    aget-wide p3, p1, p3

    .line 354
    .line 355
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 356
    .line 357
    .line 358
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 359
    .line 360
    const/16 p3, 0x15d

    .line 361
    .line 362
    aget-wide p3, p1, p3

    .line 363
    .line 364
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 365
    .line 366
    .line 367
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 368
    .line 369
    const/16 p3, 0x164

    .line 370
    .line 371
    aget-wide p3, p1, p3

    .line 372
    .line 373
    invoke-virtual {p2, p3, p4, v0}, LO4/e;->P0(DLjava/lang/String;)V

    .line 374
    .line 375
    .line 376
    iget-object p2, p0, Lcom/auraudio/music/peq/view/LineView;->f:LO4/e;

    .line 377
    .line 378
    const/16 p3, 0x168

    .line 379
    .line 380
    aget-wide p3, p1, p3

    .line 381
    .line 382
    new-instance p1, LO4/e$b;

    .line 383
    .line 384
    invoke-virtual {p0}, Lcom/auraudio/music/peq/view/LineView;->h()Z

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    if-nez v0, :cond_3

    .line 389
    .line 390
    invoke-static {v7, v6, v5, v4}, Landroid/graphics/Color;->argb(IIII)I

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    :cond_3
    invoke-direct {p1, v3, v8}, LO4/e$b;-><init>(II)V

    .line 395
    .line 396
    .line 397
    const-string v0, "10k"

    .line 398
    .line 399
    invoke-virtual {p2, p3, p4, v0, p1}, LO4/e;->Q0(DLjava/lang/String;LO4/e$b;)V

    .line 400
    .line 401
    .line 402
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 403
    .line 404
    invoke-virtual {p1}, Lcom/auraudio/music/achart/GraphicalView;->getChart()LM4/a;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    instance-of p2, p1, LM4/s;

    .line 409
    .line 410
    if-eqz p2, :cond_5

    .line 411
    .line 412
    check-cast p1, LM4/s;

    .line 413
    .line 414
    double-to-float p2, p5

    .line 415
    invoke-virtual {p1, p2}, LM4/s;->Q(F)V

    .line 416
    .line 417
    .line 418
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/peq/view/LineView;->a:Lcom/auraudio/music/achart/GraphicalView;

    .line 419
    .line 420
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 421
    .line 422
    .line 423
    return-void
.end method
