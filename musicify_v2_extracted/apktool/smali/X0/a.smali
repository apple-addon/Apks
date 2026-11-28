.class public final LX0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX0/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX0/a$a;
    }
.end annotation


# instance fields
.field public final a:LX0/a$a;

.field public final b:LX0/a$b;

.field public c:LV0/i;

.field public d:LV0/i;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LX0/a$a;

    .line 5
    .line 6
    sget-object v1, LX0/d;->a:LO1/d;

    .line 7
    .line 8
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 9
    .line 10
    sget-object v3, LX0/h;->a:LX0/h;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, v0, LX0/a$a;->a:LO1/c;

    .line 16
    .line 17
    iput-object v2, v0, LX0/a$a;->b:LO1/n;

    .line 18
    .line 19
    iput-object v3, v0, LX0/a$a;->c:LV0/x;

    .line 20
    .line 21
    const-wide/16 v1, 0x0

    .line 22
    .line 23
    iput-wide v1, v0, LX0/a$a;->d:J

    .line 24
    .line 25
    iput-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 26
    .line 27
    new-instance v0, LX0/a$b;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LX0/a$b;-><init>(LX0/a;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LX0/a;->b:LX0/a$b;

    .line 33
    .line 34
    return-void
.end method

.method public static b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, LX0/a;->f(LX0/f;)LV0/W;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float p3, p4, p3

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1, p2}, LV0/y;->d(J)F

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    mul-float/2addr p3, p4

    .line 17
    invoke-static {p1, p2, p3}, LV0/y;->b(JF)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    :goto_0
    move-object p3, p0

    .line 22
    check-cast p3, LV0/i;

    .line 23
    .line 24
    invoke-virtual {p3}, LV0/i;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1, p1, p2}, LV0/y;->c(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result p4

    .line 32
    if-nez p4, :cond_1

    .line 33
    .line 34
    invoke-virtual {p3, p1, p2}, LV0/i;->c(J)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p1, p3, LV0/i;->c:Landroid/graphics/Shader;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    invoke-virtual {p3, p1}, LV0/i;->f(Landroid/graphics/Shader;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-object p1, p3, LV0/i;->d:LV0/z;

    .line 46
    .line 47
    invoke-static {p1, p5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p3, p5}, LV0/i;->l(LV0/z;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget p1, p3, LV0/i;->b:I

    .line 57
    .line 58
    if-ne p1, p6, :cond_4

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {p3, p6}, LV0/i;->e(I)V

    .line 62
    .line 63
    .line 64
    :goto_1
    iget-object p1, p3, LV0/i;->a:Landroid/graphics/Paint;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 p2, 0x1

    .line 71
    if-ne p1, p2, :cond_5

    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_5
    invoke-virtual {p3, p2}, LV0/i;->b(I)V

    .line 75
    .line 76
    .line 77
    return-object p0
.end method


# virtual methods
.method public final D(LV0/v;JJJFLX0/f;LV0/z;I)V
    .locals 14

    .line 1
    iget-object v1, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v7, v1, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p2, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long v5, p2, v3

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    shr-long v10, p4, v1

    .line 31
    .line 32
    long-to-int v6, v10

    .line 33
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    add-float v10, v6, v2

    .line 38
    .line 39
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    and-long v5, p4, v3

    .line 44
    .line 45
    long-to-int v5, v5

    .line 46
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    add-float v11, v5, v2

    .line 51
    .line 52
    shr-long v1, p6, v1

    .line 53
    .line 54
    long-to-int v1, v1

    .line 55
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    and-long v1, p6, v3

    .line 60
    .line 61
    long-to-int v1, v1

    .line 62
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v13

    .line 66
    const/4 v6, 0x1

    .line 67
    move-object v0, p0

    .line 68
    move-object v1, p1

    .line 69
    move/from16 v3, p8

    .line 70
    .line 71
    move-object/from16 v2, p9

    .line 72
    .line 73
    move-object/from16 v4, p10

    .line 74
    .line 75
    move/from16 v5, p11

    .line 76
    .line 77
    invoke-virtual/range {v0 .. v6}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    move-object/from16 p7, v0

    .line 82
    .line 83
    move-object p0, v7

    .line 84
    move p1, v8

    .line 85
    move/from16 p2, v9

    .line 86
    .line 87
    move/from16 p3, v10

    .line 88
    .line 89
    move/from16 p4, v11

    .line 90
    .line 91
    move/from16 p5, v12

    .line 92
    .line 93
    move/from16 p6, v13

    .line 94
    .line 95
    invoke-interface/range {p0 .. p7}, LV0/x;->k(FFFFFFLV0/W;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final D0(LV0/v;JJLX0/f;)V
    .locals 11

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p2, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const-wide v4, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p2, v4

    .line 20
    long-to-int p2, p2

    .line 21
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    shr-long v6, p4, v1

    .line 30
    .line 31
    long-to-int v1, v6

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-float/2addr v1, v2

    .line 37
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    and-long/2addr v4, p4

    .line 42
    long-to-int v2, v4

    .line 43
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-float/2addr v2, p2

    .line 48
    const/4 v10, 0x1

    .line 49
    const/high16 v7, 0x3f800000    # 1.0f

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x3

    .line 53
    move-object v4, p0

    .line 54
    move-object v5, p1

    .line 55
    move-object/from16 v6, p6

    .line 56
    .line 57
    invoke-virtual/range {v4 .. v10}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    move-object/from16 p5, p0

    .line 62
    .line 63
    move p2, p3

    .line 64
    move-object p0, v0

    .line 65
    move p3, v1

    .line 66
    move p4, v2

    .line 67
    move p1, v3

    .line 68
    invoke-interface/range {p0 .. p5}, LV0/x;->u(FFFFLV0/W;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final E0(LV0/j0;JJLX0/f;)V
    .locals 12

    .line 1
    iget-object v1, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v7, v1, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p2, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long v5, p2, v3

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    shr-long v10, p4, v1

    .line 31
    .line 32
    long-to-int v1, v10

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-float v10, v1, v2

    .line 38
    .line 39
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    and-long v2, p4, v3

    .line 44
    .line 45
    long-to-int v2, v2

    .line 46
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    add-float v11, v2, v1

    .line 51
    .line 52
    const/4 v6, 0x1

    .line 53
    const/high16 v3, 0x3f800000    # 1.0f

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    const/4 v5, 0x3

    .line 57
    move-object v0, p0

    .line 58
    move-object v1, p1

    .line 59
    move-object/from16 v2, p6

    .line 60
    .line 61
    invoke-virtual/range {v0 .. v6}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    move-object v2, v7

    .line 66
    const/4 v7, 0x0

    .line 67
    move v3, v8

    .line 68
    const/high16 v8, 0x43b40000    # 360.0f

    .line 69
    .line 70
    move v4, v9

    .line 71
    const/4 v9, 0x0

    .line 72
    move v5, v10

    .line 73
    move v6, v11

    .line 74
    move-object v10, v0

    .line 75
    invoke-interface/range {v2 .. v10}, LV0/x;->d(FFFFFFZLV0/W;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final E1()LX0/a$b;
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a;->b:LX0/a$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final M(JJJFI)V
    .locals 5

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    iget-object v1, p0, LX0/a;->d:LV0/i;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v2}, LV0/i;->i(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LX0/a;->d:LV0/i;

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v1}, LV0/i;->a()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    invoke-static {v3, v4, p1, p2}, LV0/y;->c(JJ)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, LV0/i;->c(J)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p0, v1, LV0/i;->c:Landroid/graphics/Shader;

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1, p1}, LV0/i;->f(Landroid/graphics/Shader;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object p0, v1, LV0/i;->d:LV0/z;

    .line 41
    .line 42
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1, p1}, LV0/i;->l(LV0/z;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget p0, v1, LV0/i;->b:I

    .line 52
    .line 53
    const/4 p1, 0x3

    .line 54
    if-ne p0, p1, :cond_4

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_4
    invoke-virtual {v1, p1}, LV0/i;->e(I)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    cmpg-float p0, p0, p7

    .line 67
    .line 68
    if-nez p0, :cond_5

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    invoke-virtual {v1, p7}, LV0/i;->p(F)V

    .line 72
    .line 73
    .line 74
    :goto_1
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    const/high16 p1, 0x40800000    # 4.0f

    .line 81
    .line 82
    cmpg-float p0, p0, p1

    .line 83
    .line 84
    if-nez p0, :cond_6

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_6
    invoke-virtual {v1, p1}, LV0/i;->o(F)V

    .line 88
    .line 89
    .line 90
    :goto_2
    invoke-virtual {v1}, LV0/i;->j()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-ne p0, p8, :cond_7

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_7
    invoke-virtual {v1, p8}, LV0/i;->m(I)V

    .line 98
    .line 99
    .line 100
    :goto_3
    invoke-virtual {v1}, LV0/i;->k()I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_8

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_8
    const/4 p0, 0x0

    .line 108
    invoke-virtual {v1, p0}, LV0/i;->n(I)V

    .line 109
    .line 110
    .line 111
    :goto_4
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-ne p0, v2, :cond_9

    .line 118
    .line 119
    :goto_5
    move-wide p1, p3

    .line 120
    move-wide p3, p5

    .line 121
    move-object p0, v0

    .line 122
    move-object p5, v1

    .line 123
    goto :goto_6

    .line 124
    :cond_9
    invoke-virtual {v1, v2}, LV0/i;->b(I)V

    .line 125
    .line 126
    .line 127
    goto :goto_5

    .line 128
    :goto_6
    invoke-interface/range {p0 .. p5}, LV0/x;->l(JJLV0/W;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public final P0(LV0/v;JJFLX0/f;LV0/z;I)V
    .locals 11

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p2, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const-wide v4, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p2, v4

    .line 20
    long-to-int p2, p2

    .line 21
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    shr-long v6, p4, v1

    .line 30
    .line 31
    long-to-int v1, v6

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-float/2addr v1, v2

    .line 37
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    and-long/2addr v4, p4

    .line 42
    long-to-int v2, v4

    .line 43
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-float/2addr v2, p2

    .line 48
    const/4 v10, 0x1

    .line 49
    move-object v4, p0

    .line 50
    move-object v5, p1

    .line 51
    move/from16 v7, p6

    .line 52
    .line 53
    move-object/from16 v6, p7

    .line 54
    .line 55
    move-object/from16 v8, p8

    .line 56
    .line 57
    move/from16 v9, p9

    .line 58
    .line 59
    invoke-virtual/range {v4 .. v10}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    move-object/from16 p5, p0

    .line 64
    .line 65
    move p2, p3

    .line 66
    move-object p0, v0

    .line 67
    move p3, v1

    .line 68
    move p4, v2

    .line 69
    move p1, v3

    .line 70
    invoke-interface/range {p0 .. p5}, LV0/x;->c(FFFFLV0/W;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final R(LV0/X;JFLX0/f;)V
    .locals 8

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x3

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p2

    .line 9
    move v5, p4

    .line 10
    move-object v4, p5

    .line 11
    invoke-static/range {v1 .. v7}, LX0/a;->b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {v0, p1, p0}, LV0/x;->o(LV0/X;LV0/W;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final V1(LV0/O;JJJJFLX0/f;LV0/z;II)V
    .locals 12

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v1, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v2, p0

    .line 7
    move/from16 v5, p10

    .line 8
    .line 9
    move-object/from16 v4, p11

    .line 10
    .line 11
    move-object/from16 v6, p12

    .line 12
    .line 13
    move/from16 v7, p13

    .line 14
    .line 15
    move/from16 v8, p14

    .line 16
    .line 17
    invoke-virtual/range {v2 .. v8}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    move-object v2, p1

    .line 22
    move-wide v3, p2

    .line 23
    move-wide/from16 v5, p4

    .line 24
    .line 25
    move-wide/from16 v7, p6

    .line 26
    .line 27
    move-wide/from16 v9, p8

    .line 28
    .line 29
    invoke-interface/range {v1 .. v11}, LV0/x;->e(LV0/O;JJJJLV0/W;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final a0(JJJJLX0/f;LV0/z;)V
    .locals 14

    .line 1
    iget-object v1, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v7, v1, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p3, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long v5, p3, v3

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    shr-long v10, p5, v1

    .line 31
    .line 32
    long-to-int v6, v10

    .line 33
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    add-float v10, v6, v2

    .line 38
    .line 39
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    and-long v5, p5, v3

    .line 44
    .line 45
    long-to-int v5, v5

    .line 46
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    add-float v11, v5, v2

    .line 51
    .line 52
    shr-long v1, p7, v1

    .line 53
    .line 54
    long-to-int v1, v1

    .line 55
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    and-long v1, p7, v3

    .line 60
    .line 61
    long-to-int v1, v1

    .line 62
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v13

    .line 66
    const/high16 v4, 0x3f800000    # 1.0f

    .line 67
    .line 68
    const/4 v6, 0x3

    .line 69
    move-object v0, p0

    .line 70
    move-wide v1, p1

    .line 71
    move-object/from16 v3, p9

    .line 72
    .line 73
    move-object/from16 v5, p10

    .line 74
    .line 75
    invoke-static/range {v0 .. v6}, LX0/a;->b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    move-object/from16 p7, v0

    .line 80
    .line 81
    move-object p0, v7

    .line 82
    move p1, v8

    .line 83
    move/from16 p2, v9

    .line 84
    .line 85
    move/from16 p3, v10

    .line 86
    .line 87
    move/from16 p4, v11

    .line 88
    .line 89
    move/from16 p5, v12

    .line 90
    .line 91
    move/from16 p6, v13

    .line 92
    .line 93
    invoke-interface/range {p0 .. p7}, LV0/x;->k(FFFFFFLV0/W;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final b0(LV0/O;JFLX0/f;LV0/z;I)V
    .locals 8

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move v4, p4

    .line 9
    move-object v3, p5

    .line 10
    move-object v5, p6

    .line 11
    move v6, p7

    .line 12
    invoke-virtual/range {v1 .. v7}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {v0, p1, p2, p3, p0}, LV0/x;->h(LV0/O;JLV0/W;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final b2(LV0/X;LV0/v;FLX0/f;LV0/z;I)V
    .locals 8

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p2

    .line 8
    move v4, p3

    .line 9
    move-object v3, p4

    .line 10
    move-object v5, p5

    .line 11
    move v6, p6

    .line 12
    invoke-virtual/range {v1 .. v7}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {v0, p1, p0}, LV0/x;->o(LV0/X;LV0/W;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final c2(JFJLX0/f;LV0/z;I)V
    .locals 8

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/high16 v5, 0x3f800000    # 1.0f

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move-object v4, p6

    .line 10
    move-object v6, p7

    .line 11
    move/from16 v7, p8

    .line 12
    .line 13
    invoke-static/range {v1 .. v7}, LX0/a;->b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {v0, p3, p4, p5, p0}, LV0/x;->t(FJLV0/W;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final d(LV0/v;LX0/f;FLV0/z;II)LV0/W;
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, LX0/a;->f(LX0/f;)LV0/W;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, LX0/e;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p1, p3, v0, v1, p2}, LV0/v;->a(FJLV0/W;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, p2

    .line 16
    check-cast p0, LV0/i;

    .line 17
    .line 18
    iget-object p1, p0, LV0/i;->c:Landroid/graphics/Shader;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p1}, LV0/i;->f(Landroid/graphics/Shader;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-virtual {p0}, LV0/i;->a()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    sget-wide v2, LV0/y;->b:J

    .line 31
    .line 32
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0, v2, v3}, LV0/i;->c(J)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-virtual {p0}, LV0/i;->getAlpha()F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    cmpg-float p1, p1, p3

    .line 46
    .line 47
    if-nez p1, :cond_3

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    invoke-virtual {p0, p3}, LV0/i;->r(F)V

    .line 51
    .line 52
    .line 53
    :goto_0
    move-object p0, p2

    .line 54
    check-cast p0, LV0/i;

    .line 55
    .line 56
    iget-object p1, p0, LV0/i;->d:LV0/z;

    .line 57
    .line 58
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p0, p4}, LV0/i;->l(LV0/z;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget p1, p0, LV0/i;->b:I

    .line 68
    .line 69
    if-ne p1, p5, :cond_5

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    invoke-virtual {p0, p5}, LV0/i;->e(I)V

    .line 73
    .line 74
    .line 75
    :goto_1
    iget-object p1, p0, LV0/i;->a:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-ne p1, p6, :cond_6

    .line 82
    .line 83
    return-object p2

    .line 84
    :cond_6
    invoke-virtual {p0, p6}, LV0/i;->b(I)V

    .line 85
    .line 86
    .line 87
    return-object p2
.end method

.method public final d0(JFFZJJFLX0/f;LV0/z;I)V
    .locals 12

    .line 1
    iget-object v1, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v7, v1, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p6, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long v5, p6, v3

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    shr-long v10, p8, v1

    .line 31
    .line 32
    long-to-int v1, v10

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-float v10, v1, v2

    .line 38
    .line 39
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    and-long v2, p8, v3

    .line 44
    .line 45
    long-to-int v2, v2

    .line 46
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    add-float v11, v2, v1

    .line 51
    .line 52
    move-object v0, p0

    .line 53
    move-wide v1, p1

    .line 54
    move/from16 v4, p10

    .line 55
    .line 56
    move-object/from16 v3, p11

    .line 57
    .line 58
    move-object/from16 v5, p12

    .line 59
    .line 60
    move/from16 v6, p13

    .line 61
    .line 62
    invoke-static/range {v0 .. v6}, LX0/a;->b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    move-object v2, v7

    .line 67
    move v3, v8

    .line 68
    move v4, v9

    .line 69
    move v5, v10

    .line 70
    move v6, v11

    .line 71
    move v7, p3

    .line 72
    move/from16 v8, p4

    .line 73
    .line 74
    move/from16 v9, p5

    .line 75
    .line 76
    move-object v10, v0

    .line 77
    invoke-interface/range {v2 .. v10}, LV0/x;->d(FFFFFFZLV0/W;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final f(LX0/f;)LV0/W;
    .locals 2

    .line 1
    sget-object v0, LX0/i;->a:LX0/i;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LX0/a;->c:LV0/i;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, LV0/i;->i(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LX0/a;->c:LV0/i;

    .line 22
    .line 23
    :cond_0
    return-object p1

    .line 24
    :cond_1
    instance-of v0, p1, LX0/j;

    .line 25
    .line 26
    if-eqz v0, :cond_7

    .line 27
    .line 28
    iget-object v0, p0, LX0/a;->d:LV0/i;

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, v1}, LV0/i;->i(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, LX0/a;->d:LV0/i;

    .line 41
    .line 42
    :cond_2
    iget-object p0, v0, LV0/i;->a:Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    check-cast p1, LX0/j;

    .line 49
    .line 50
    iget v1, p1, LX0/j;->a:F

    .line 51
    .line 52
    cmpg-float p0, p0, v1

    .line 53
    .line 54
    if-nez p0, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-virtual {v0, v1}, LV0/i;->p(F)V

    .line 58
    .line 59
    .line 60
    :goto_0
    invoke-virtual {v0}, LV0/i;->j()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    iget v1, p1, LX0/j;->c:I

    .line 65
    .line 66
    if-ne p0, v1, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {v0, v1}, LV0/i;->m(I)V

    .line 70
    .line 71
    .line 72
    :goto_1
    iget-object p0, v0, LV0/i;->a:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    iget v1, p1, LX0/j;->b:F

    .line 79
    .line 80
    cmpg-float p0, p0, v1

    .line 81
    .line 82
    if-nez p0, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    invoke-virtual {v0, v1}, LV0/i;->o(F)V

    .line 86
    .line 87
    .line 88
    :goto_2
    invoke-virtual {v0}, LV0/i;->k()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    iget p1, p1, LX0/j;->d:I

    .line 93
    .line 94
    if-ne p0, p1, :cond_6

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_6
    invoke-virtual {v0, p1}, LV0/i;->n(I)V

    .line 98
    .line 99
    .line 100
    :goto_3
    return-object v0

    .line 101
    :cond_7
    new-instance p0, Lai/n;

    .line 102
    .line 103
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a$a;->a:LO1/c;

    .line 4
    .line 5
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a$a;->b:LO1/n;

    .line 4
    .line 5
    return-object p0
.end method

.method public final h0(LV0/v;FJLX0/f;I)V
    .locals 8

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/4 v7, 0x1

    .line 6
    const/high16 v4, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, p1

    .line 11
    move-object v3, p5

    .line 12
    move v6, p6

    .line 13
    invoke-virtual/range {v1 .. v7}, LX0/a;->d(LV0/v;LX0/f;FLV0/z;II)LV0/W;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {v0, p2, p3, p4, p0}, LV0/x;->t(FJLV0/W;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final i0(JJJFLX0/f;I)V
    .locals 12

    .line 1
    iget-object v1, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v7, v1, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    shr-long v2, p3, v1

    .line 8
    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    .line 12
    .line 13
    move-result v8

    .line 14
    const-wide v3, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long v5, p3, v3

    .line 20
    .line 21
    long-to-int v5, v5

    .line 22
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    .line 24
    .line 25
    move-result v9

    .line 26
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    shr-long v10, p5, v1

    .line 31
    .line 32
    long-to-int v1, v10

    .line 33
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-float v10, v1, v2

    .line 38
    .line 39
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    and-long v2, p5, v3

    .line 44
    .line 45
    long-to-int v2, v2

    .line 46
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    add-float v11, v2, v1

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    move-object v0, p0

    .line 54
    move-wide v1, p1

    .line 55
    move/from16 v4, p7

    .line 56
    .line 57
    move-object/from16 v3, p8

    .line 58
    .line 59
    move/from16 v6, p9

    .line 60
    .line 61
    invoke-static/range {v0 .. v6}, LX0/a;->b(LX0/a;JLX0/f;FLV0/z;I)LV0/W;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    move-object/from16 p5, v0

    .line 66
    .line 67
    move-object p0, v7

    .line 68
    move p1, v8

    .line 69
    move p2, v9

    .line 70
    move p3, v10

    .line 71
    move/from16 p4, v11

    .line 72
    .line 73
    invoke-interface/range {p0 .. p5}, LV0/x;->c(FFFFLV0/W;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final j0(LV0/i0;JJFF)V
    .locals 5

    .line 1
    iget-object v0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object v0, v0, LX0/a$a;->c:LV0/x;

    .line 4
    .line 5
    iget-object v1, p0, LX0/a;->d:LV0/i;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v2}, LV0/i;->i(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LX0/a;->d:LV0/i;

    .line 18
    .line 19
    :cond_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, LX0/e;->c()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-virtual {p1, p7, v3, v4, v1}, LV0/i0;->a(FJLV0/W;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v1}, LV0/i;->getAlpha()F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    cmpg-float p0, p0, p7

    .line 34
    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {v1, p7}, LV0/i;->r(F)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object p0, v1, LV0/i;->d:LV0/z;

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1, p1}, LV0/i;->l(LV0/z;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget p0, v1, LV0/i;->b:I

    .line 54
    .line 55
    const/4 p1, 0x3

    .line 56
    if-ne p0, p1, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    invoke-virtual {v1, p1}, LV0/i;->e(I)V

    .line 60
    .line 61
    .line 62
    :goto_1
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    cmpg-float p0, p0, p6

    .line 69
    .line 70
    if-nez p0, :cond_5

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    invoke-virtual {v1, p6}, LV0/i;->p(F)V

    .line 74
    .line 75
    .line 76
    :goto_2
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    const/high16 p1, 0x40800000    # 4.0f

    .line 83
    .line 84
    cmpg-float p0, p0, p1

    .line 85
    .line 86
    if-nez p0, :cond_6

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    invoke-virtual {v1, p1}, LV0/i;->o(F)V

    .line 90
    .line 91
    .line 92
    :goto_3
    invoke-virtual {v1}, LV0/i;->j()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    const/4 p1, 0x0

    .line 97
    if-nez p0, :cond_7

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_7
    invoke-virtual {v1, p1}, LV0/i;->m(I)V

    .line 101
    .line 102
    .line 103
    :goto_4
    invoke-virtual {v1}, LV0/i;->k()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_8

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_8
    invoke-virtual {v1, p1}, LV0/i;->n(I)V

    .line 111
    .line 112
    .line 113
    :goto_5
    iget-object p0, v1, LV0/i;->a:Landroid/graphics/Paint;

    .line 114
    .line 115
    invoke-virtual {p0}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-ne p0, v2, :cond_9

    .line 120
    .line 121
    :goto_6
    move-wide p1, p2

    .line 122
    move-wide p3, p4

    .line 123
    move-object p0, v0

    .line 124
    move-object p5, v1

    .line 125
    goto :goto_7

    .line 126
    :cond_9
    invoke-virtual {v1, v2}, LV0/i;->b(I)V

    .line 127
    .line 128
    .line 129
    goto :goto_6

    .line 130
    :goto_7
    invoke-interface/range {p0 .. p5}, LV0/x;->l(JJLV0/W;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, LX0/a;->a:LX0/a$a;

    .line 2
    .line 3
    iget-object p0, p0, LX0/a$a;->a:LO1/c;

    .line 4
    .line 5
    invoke-interface {p0}, LO1/c;->y1()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
