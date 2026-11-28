.class public Ll3/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll3/e$a;,
        Ll3/e$b;,
        Ll3/e$c;,
        Ll3/e$d;,
        Ll3/e$e;,
        Ll3/e$f;,
        Ll3/e$g;,
        Ll3/e$h;,
        Ll3/e$i;,
        Ll3/e$j;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String; = "SVGAndroidRenderer"

.field public static final m:F = 0.5522848f

.field public static final n:I = 0xf

.field public static final o:I = 0x1b33

.field public static final p:I = 0x5b92

.field public static final q:I = 0x93a

.field public static final r:Ljava/lang/String; = "sans-serif"

.field public static synthetic s:[I

.field public static synthetic t:[I

.field public static synthetic u:[I

.field public static synthetic v:[I


# instance fields
.field public a:Landroid/graphics/Canvas;

.field public b:Ll3/d$a;

.field public c:F

.field public d:Z

.field public e:Ll3/d;

.field public f:Ll3/e$g;

.field public g:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Ll3/e$g;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Ll3/d$I;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Landroid/graphics/Matrix;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Landroid/graphics/Canvas;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/graphics/Canvas;Ll3/d$a;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 5
    .line 6
    iput p3, p0, Ll3/e;->c:F

    .line 7
    .line 8
    iput-object p2, p0, Ll3/e;->b:Ll3/d$a;

    .line 9
    .line 10
    return-void
.end method

.method public static varargs G(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static varargs N(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "SVGAndroidRenderer"

    .line 6
    .line 7
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/e;->s:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/c$a;->values()[Ll3/c$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v0, v0

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    :try_start_0
    sget-object v1, Ll3/c$a;->a:Ll3/c$a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/c$a;->j:Ll3/c$a;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/16 v2, 0xa

    .line 29
    .line 30
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    :catch_1
    :try_start_2
    sget-object v1, Ll3/c$a;->g:Ll3/c$a;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x7

    .line 39
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    :catch_2
    :try_start_3
    sget-object v1, Ll3/c$a;->d:Ll3/c$a;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x4

    .line 48
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 49
    .line 50
    :catch_3
    :try_start_4
    sget-object v1, Ll3/c$a;->i:Ll3/c$a;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/16 v2, 0x9

    .line 57
    .line 58
    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 59
    .line 60
    :catch_4
    :try_start_5
    sget-object v1, Ll3/c$a;->f:Ll3/c$a;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x6

    .line 67
    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 68
    .line 69
    :catch_5
    :try_start_6
    sget-object v1, Ll3/c$a;->c:Ll3/c$a;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    const/4 v2, 0x3

    .line 76
    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 77
    .line 78
    :catch_6
    :try_start_7
    sget-object v1, Ll3/c$a;->h:Ll3/c$a;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/16 v2, 0x8

    .line 85
    .line 86
    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 87
    .line 88
    :catch_7
    :try_start_8
    sget-object v1, Ll3/c$a;->e:Ll3/c$a;

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/4 v2, 0x5

    .line 95
    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 96
    .line 97
    :catch_8
    :try_start_9
    sget-object v1, Ll3/c$a;->b:Ll3/c$a;

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    const/4 v2, 0x2

    .line 104
    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 105
    .line 106
    :catch_9
    sput-object v0, Ll3/e;->s:[I

    .line 107
    .line 108
    return-object v0
.end method

.method public static synthetic b()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/e;->v:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/d$D$a;->values()[Ll3/d$D$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v0, v0

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    :try_start_0
    sget-object v1, Ll3/d$D$a;->b:Ll3/d$D$a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x2

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/d$D$a;->a:Ll3/d$D$a;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    .line 31
    :catch_1
    sput-object v0, Ll3/e;->v:[I

    .line 32
    .line 33
    return-object v0
.end method

.method public static synthetic c()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/e;->t:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/d$D$c;->values()[Ll3/d$D$c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v0, v0

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    :try_start_0
    sget-object v1, Ll3/d$D$c;->a:Ll3/d$D$c;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/d$D$c;->b:Ll3/d$D$c;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x2

    .line 29
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    .line 31
    :catch_1
    :try_start_2
    sget-object v1, Ll3/d$D$c;->c:Ll3/d$D$c;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x3

    .line 38
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 39
    .line 40
    :catch_2
    sput-object v0, Ll3/e;->t:[I

    .line 41
    .line 42
    return-object v0
.end method

.method public static synthetic d()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/e;->u:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/d$D$d;->values()[Ll3/d$D$d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v0, v0

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    :try_start_0
    sget-object v1, Ll3/d$D$d;->c:Ll3/d$D$d;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x3

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/d$D$d;->a:Ll3/d$D$d;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    .line 31
    :catch_1
    :try_start_2
    sget-object v1, Ll3/d$D$d;->b:Ll3/d$D$d;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x2

    .line 38
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 39
    .line 40
    :catch_2
    sput-object v0, Ll3/e;->u:[I

    .line 41
    .line 42
    return-object v0
.end method

.method public static varargs d0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "SVGAndroidRenderer"

    .line 6
    .line 7
    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static varargs d1(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "SVGAndroidRenderer"

    .line 6
    .line 7
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic e(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ll3/e;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Ll3/e;)Ll3/e$g;
    .locals 0

    .line 1
    iget-object p0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Ll3/e;)Landroid/graphics/Canvas;
    .locals 0

    .line 1
    iget-object p0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(FFFFFZZFFLl3/d$w;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Ll3/e;->q(FFFFFZZFFLl3/d$w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static q(FFFFFZZFFLl3/d$w;)V
    .locals 31

    .line 1
    move/from16 v0, p4

    .line 2
    .line 3
    move/from16 v1, p6

    .line 4
    .line 5
    move/from16 v2, p7

    .line 6
    .line 7
    move/from16 v3, p8

    .line 8
    .line 9
    cmpl-float v4, p0, v2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    cmpl-float v4, p1, v3

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v4, 0x0

    .line 19
    cmpl-float v5, p2, v4

    .line 20
    .line 21
    if-eqz v5, :cond_1

    .line 22
    .line 23
    cmpl-float v4, p3, v4

    .line 24
    .line 25
    if-nez v4, :cond_2

    .line 26
    .line 27
    :cond_1
    move-object/from16 v0, p9

    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_2
    invoke-static/range {p2 .. p2}, Ljava/lang/Math;->abs(F)F

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-static/range {p3 .. p3}, Ljava/lang/Math;->abs(F)F

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    float-to-double v6, v0

    .line 40
    const-wide v8, 0x4076800000000000L    # 360.0

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    rem-double/2addr v6, v8

    .line 46
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    double-to-float v6, v6

    .line 51
    float-to-double v6, v6

    .line 52
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 57
    .line 58
    .line 59
    move-result-wide v6

    .line 60
    sub-float v12, p0, v2

    .line 61
    .line 62
    float-to-double v12, v12

    .line 63
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 64
    .line 65
    div-double/2addr v12, v14

    .line 66
    sub-float v8, p1, v3

    .line 67
    .line 68
    float-to-double v8, v8

    .line 69
    div-double/2addr v8, v14

    .line 70
    mul-double v16, v10, v12

    .line 71
    .line 72
    mul-double v18, v6, v8

    .line 73
    .line 74
    add-double v14, v16, v18

    .line 75
    .line 76
    neg-double v2, v6

    .line 77
    mul-double v2, v2, v12

    .line 78
    .line 79
    mul-double v8, v8, v10

    .line 80
    .line 81
    add-double/2addr v2, v8

    .line 82
    mul-float v8, v4, v4

    .line 83
    .line 84
    float-to-double v8, v8

    .line 85
    mul-float v12, v5, v5

    .line 86
    .line 87
    float-to-double v12, v12

    .line 88
    mul-double v16, v14, v14

    .line 89
    .line 90
    mul-double v18, v2, v2

    .line 91
    .line 92
    div-double v22, v16, v8

    .line 93
    .line 94
    div-double v24, v18, v12

    .line 95
    .line 96
    add-double v22, v22, v24

    .line 97
    .line 98
    const-wide/high16 v24, 0x3ff0000000000000L    # 1.0

    .line 99
    .line 100
    cmpl-double v26, v22, v24

    .line 101
    .line 102
    if-lez v26, :cond_3

    .line 103
    .line 104
    invoke-static/range {v22 .. v23}, Ljava/lang/Math;->sqrt(D)D

    .line 105
    .line 106
    .line 107
    move-result-wide v8

    .line 108
    double-to-float v8, v8

    .line 109
    mul-float v4, v4, v8

    .line 110
    .line 111
    invoke-static/range {v22 .. v23}, Ljava/lang/Math;->sqrt(D)D

    .line 112
    .line 113
    .line 114
    move-result-wide v8

    .line 115
    double-to-float v8, v8

    .line 116
    mul-float v5, v5, v8

    .line 117
    .line 118
    mul-float v8, v4, v4

    .line 119
    .line 120
    float-to-double v8, v8

    .line 121
    mul-float v12, v5, v5

    .line 122
    .line 123
    float-to-double v12, v12

    .line 124
    :cond_3
    const/16 v22, 0x1

    .line 125
    .line 126
    move/from16 v0, p5

    .line 127
    .line 128
    if-ne v0, v1, :cond_4

    .line 129
    .line 130
    const/4 v0, -0x1

    .line 131
    goto :goto_0

    .line 132
    :cond_4
    const/4 v0, 0x1

    .line 133
    :goto_0
    int-to-double v0, v0

    .line 134
    mul-double v26, v8, v12

    .line 135
    .line 136
    mul-double v8, v8, v18

    .line 137
    .line 138
    sub-double v26, v26, v8

    .line 139
    .line 140
    mul-double v12, v12, v16

    .line 141
    .line 142
    sub-double v26, v26, v12

    .line 143
    .line 144
    add-double/2addr v8, v12

    .line 145
    div-double v26, v26, v8

    .line 146
    .line 147
    const-wide/16 v8, 0x0

    .line 148
    .line 149
    cmpg-double v12, v26, v8

    .line 150
    .line 151
    if-gez v12, :cond_5

    .line 152
    .line 153
    move-wide/from16 v26, v8

    .line 154
    .line 155
    :cond_5
    invoke-static/range {v26 .. v27}, Ljava/lang/Math;->sqrt(D)D

    .line 156
    .line 157
    .line 158
    move-result-wide v12

    .line 159
    mul-double v0, v0, v12

    .line 160
    .line 161
    float-to-double v12, v4

    .line 162
    mul-double v16, v12, v2

    .line 163
    .line 164
    float-to-double v8, v5

    .line 165
    div-double v16, v16, v8

    .line 166
    .line 167
    mul-double v16, v16, v0

    .line 168
    .line 169
    mul-double v26, v8, v14

    .line 170
    .line 171
    move/from16 v23, v4

    .line 172
    .line 173
    move/from16 v28, v5

    .line 174
    .line 175
    div-double v4, v26, v12

    .line 176
    .line 177
    neg-double v4, v4

    .line 178
    mul-double v0, v0, v4

    .line 179
    .line 180
    move/from16 v4, p7

    .line 181
    .line 182
    add-float v5, p0, v4

    .line 183
    .line 184
    float-to-double v4, v5

    .line 185
    const-wide/high16 v20, 0x4000000000000000L    # 2.0

    .line 186
    .line 187
    div-double v4, v4, v20

    .line 188
    .line 189
    move-wide/from16 v26, v8

    .line 190
    .line 191
    move/from16 v8, p8

    .line 192
    .line 193
    add-float v9, p1, v8

    .line 194
    .line 195
    float-to-double v8, v9

    .line 196
    div-double v8, v8, v20

    .line 197
    .line 198
    mul-double v20, v10, v16

    .line 199
    .line 200
    mul-double v29, v6, v0

    .line 201
    .line 202
    sub-double v20, v20, v29

    .line 203
    .line 204
    add-double v4, v4, v20

    .line 205
    .line 206
    mul-double v6, v6, v16

    .line 207
    .line 208
    mul-double v10, v10, v0

    .line 209
    .line 210
    add-double/2addr v6, v10

    .line 211
    add-double/2addr v8, v6

    .line 212
    sub-double v6, v14, v16

    .line 213
    .line 214
    div-double/2addr v6, v12

    .line 215
    sub-double v10, v2, v0

    .line 216
    .line 217
    div-double v10, v10, v26

    .line 218
    .line 219
    neg-double v14, v14

    .line 220
    sub-double v14, v14, v16

    .line 221
    .line 222
    div-double/2addr v14, v12

    .line 223
    neg-double v2, v2

    .line 224
    sub-double/2addr v2, v0

    .line 225
    div-double v2, v2, v26

    .line 226
    .line 227
    mul-double v0, v6, v6

    .line 228
    .line 229
    mul-double v12, v10, v10

    .line 230
    .line 231
    add-double/2addr v0, v12

    .line 232
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 233
    .line 234
    .line 235
    move-result-wide v12

    .line 236
    const-wide/high16 v16, -0x4010000000000000L    # -1.0

    .line 237
    .line 238
    const-wide/16 v18, 0x0

    .line 239
    .line 240
    cmpg-double v20, v10, v18

    .line 241
    .line 242
    if-gez v20, :cond_6

    .line 243
    .line 244
    move-wide/from16 v20, v16

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_6
    move-wide/from16 v20, v24

    .line 248
    .line 249
    :goto_1
    div-double v12, v6, v12

    .line 250
    .line 251
    invoke-static {v12, v13}, Ljava/lang/Math;->acos(D)D

    .line 252
    .line 253
    .line 254
    move-result-wide v12

    .line 255
    mul-double v20, v20, v12

    .line 256
    .line 257
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->toDegrees(D)D

    .line 258
    .line 259
    .line 260
    move-result-wide v12

    .line 261
    mul-double v20, v14, v14

    .line 262
    .line 263
    mul-double v26, v2, v2

    .line 264
    .line 265
    add-double v20, v20, v26

    .line 266
    .line 267
    mul-double v0, v0, v20

    .line 268
    .line 269
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 270
    .line 271
    .line 272
    move-result-wide v0

    .line 273
    mul-double v20, v6, v14

    .line 274
    .line 275
    mul-double v26, v10, v2

    .line 276
    .line 277
    add-double v20, v20, v26

    .line 278
    .line 279
    mul-double v6, v6, v2

    .line 280
    .line 281
    mul-double v10, v10, v14

    .line 282
    .line 283
    sub-double/2addr v6, v10

    .line 284
    const-wide/16 v2, 0x0

    .line 285
    .line 286
    cmpg-double v10, v6, v2

    .line 287
    .line 288
    if-gez v10, :cond_7

    .line 289
    .line 290
    move-wide/from16 v24, v16

    .line 291
    .line 292
    :cond_7
    div-double v20, v20, v0

    .line 293
    .line 294
    invoke-static/range {v20 .. v21}, Ljava/lang/Math;->acos(D)D

    .line 295
    .line 296
    .line 297
    move-result-wide v0

    .line 298
    mul-double v24, v24, v0

    .line 299
    .line 300
    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->toDegrees(D)D

    .line 301
    .line 302
    .line 303
    move-result-wide v0

    .line 304
    if-nez p6, :cond_8

    .line 305
    .line 306
    cmpl-double v6, v0, v2

    .line 307
    .line 308
    if-lez v6, :cond_8

    .line 309
    .line 310
    const-wide v6, 0x4076800000000000L    # 360.0

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    sub-double/2addr v0, v6

    .line 316
    goto :goto_2

    .line 317
    :cond_8
    const-wide v6, 0x4076800000000000L    # 360.0

    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    if-eqz p6, :cond_9

    .line 323
    .line 324
    cmpg-double v10, v0, v2

    .line 325
    .line 326
    if-gez v10, :cond_9

    .line 327
    .line 328
    add-double/2addr v0, v6

    .line 329
    :cond_9
    :goto_2
    rem-double/2addr v0, v6

    .line 330
    rem-double/2addr v12, v6

    .line 331
    invoke-static {v12, v13, v0, v1}, Ll3/e;->r(DD)[F

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    new-instance v1, Landroid/graphics/Matrix;

    .line 336
    .line 337
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 338
    .line 339
    .line 340
    move/from16 v2, v23

    .line 341
    .line 342
    move/from16 v3, v28

    .line 343
    .line 344
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 345
    .line 346
    .line 347
    move/from16 v2, p4

    .line 348
    .line 349
    invoke-virtual {v1, v2}, Landroid/graphics/Matrix;->postRotate(F)Z

    .line 350
    .line 351
    .line 352
    double-to-float v2, v4

    .line 353
    double-to-float v3, v8

    .line 354
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 358
    .line 359
    .line 360
    array-length v1, v0

    .line 361
    add-int/lit8 v1, v1, -0x2

    .line 362
    .line 363
    move/from16 v2, p7

    .line 364
    .line 365
    aput v2, v0, v1

    .line 366
    .line 367
    array-length v1, v0

    .line 368
    add-int/lit8 v1, v1, -0x1

    .line 369
    .line 370
    move/from16 v3, p8

    .line 371
    .line 372
    aput v3, v0, v1

    .line 373
    .line 374
    const/4 v1, 0x0

    .line 375
    :goto_3
    array-length v2, v0

    .line 376
    if-lt v1, v2, :cond_a

    .line 377
    .line 378
    return-void

    .line 379
    :cond_a
    aget v2, v0, v1

    .line 380
    .line 381
    add-int/lit8 v3, v1, 0x1

    .line 382
    .line 383
    aget v3, v0, v3

    .line 384
    .line 385
    add-int/lit8 v4, v1, 0x2

    .line 386
    .line 387
    aget v4, v0, v4

    .line 388
    .line 389
    add-int/lit8 v5, v1, 0x3

    .line 390
    .line 391
    aget v5, v0, v5

    .line 392
    .line 393
    add-int/lit8 v6, v1, 0x4

    .line 394
    .line 395
    aget v6, v0, v6

    .line 396
    .line 397
    add-int/lit8 v7, v1, 0x5

    .line 398
    .line 399
    aget v7, v0, v7

    .line 400
    .line 401
    move-object/from16 p0, p9

    .line 402
    .line 403
    move/from16 p1, v2

    .line 404
    .line 405
    move/from16 p2, v3

    .line 406
    .line 407
    move/from16 p3, v4

    .line 408
    .line 409
    move/from16 p4, v5

    .line 410
    .line 411
    move/from16 p5, v6

    .line 412
    .line 413
    move/from16 p6, v7

    .line 414
    .line 415
    invoke-interface/range {p0 .. p6}, Ll3/d$w;->c(FFFFFF)V

    .line 416
    .line 417
    .line 418
    add-int/lit8 v1, v1, 0x6

    .line 419
    .line 420
    goto :goto_3

    .line 421
    :goto_4
    invoke-interface {v0, v2, v3}, Ll3/d$w;->e(FF)V

    .line 422
    .line 423
    .line 424
    return-void
.end method

.method public static r(DD)[F
    .locals 21

    .line 1
    invoke-static/range {p2 .. p3}, Ljava/lang/Math;->abs(D)D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x4056800000000000L    # 90.0

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    div-double/2addr v0, v2

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    double-to-int v0, v0

    .line 16
    invoke-static/range {p0 .. p1}, Ljava/lang/Math;->toRadians(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static/range {p2 .. p3}, Ljava/lang/Math;->toRadians(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    int-to-double v5, v0

    .line 25
    div-double/2addr v3, v5

    .line 26
    double-to-float v3, v3

    .line 27
    float-to-double v4, v3

    .line 28
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 29
    .line 30
    div-double v6, v4, v6

    .line 31
    .line 32
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v8

    .line 36
    const-wide v10, 0x3ff5555555555555L    # 1.3333333333333333

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    mul-double v8, v8, v10

    .line 42
    .line 43
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 44
    .line 45
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v6

    .line 49
    add-double/2addr v6, v10

    .line 50
    div-double/2addr v8, v6

    .line 51
    mul-int/lit8 v6, v0, 0x6

    .line 52
    .line 53
    new-array v6, v6, [F

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v10, 0x0

    .line 57
    :goto_0
    if-lt v7, v0, :cond_0

    .line 58
    .line 59
    return-object v6

    .line 60
    :cond_0
    int-to-float v11, v7

    .line 61
    mul-float v11, v11, v3

    .line 62
    .line 63
    float-to-double v11, v11

    .line 64
    add-double/2addr v11, v1

    .line 65
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 66
    .line 67
    .line 68
    move-result-wide v13

    .line 69
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 70
    .line 71
    .line 72
    move-result-wide v15

    .line 73
    add-int/lit8 v17, v10, 0x1

    .line 74
    .line 75
    mul-double v18, v8, v15

    .line 76
    .line 77
    move/from16 v20, v0

    .line 78
    .line 79
    move-wide/from16 p0, v1

    .line 80
    .line 81
    sub-double v0, v13, v18

    .line 82
    .line 83
    double-to-float v0, v0

    .line 84
    aput v0, v6, v10

    .line 85
    .line 86
    add-int/lit8 v0, v10, 0x2

    .line 87
    .line 88
    mul-double v13, v13, v8

    .line 89
    .line 90
    add-double v1, v15, v13

    .line 91
    .line 92
    double-to-float v1, v1

    .line 93
    aput v1, v6, v17

    .line 94
    .line 95
    add-double/2addr v11, v4

    .line 96
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 101
    .line 102
    .line 103
    move-result-wide v11

    .line 104
    add-int/lit8 v13, v10, 0x3

    .line 105
    .line 106
    mul-double v14, v8, v11

    .line 107
    .line 108
    add-double/2addr v14, v1

    .line 109
    double-to-float v14, v14

    .line 110
    aput v14, v6, v0

    .line 111
    .line 112
    add-int/lit8 v0, v10, 0x4

    .line 113
    .line 114
    mul-double v14, v8, v1

    .line 115
    .line 116
    sub-double v14, v11, v14

    .line 117
    .line 118
    double-to-float v14, v14

    .line 119
    aput v14, v6, v13

    .line 120
    .line 121
    add-int/lit8 v13, v10, 0x5

    .line 122
    .line 123
    double-to-float v1, v1

    .line 124
    aput v1, v6, v0

    .line 125
    .line 126
    add-int/lit8 v10, v10, 0x6

    .line 127
    .line 128
    double-to-float v0, v11

    .line 129
    aput v0, v6, v13

    .line 130
    .line 131
    add-int/lit8 v7, v7, 0x1

    .line 132
    .line 133
    move-wide/from16 v1, p0

    .line 134
    .line 135
    move/from16 v0, v20

    .line 136
    .line 137
    goto :goto_0
.end method


# virtual methods
.method public final A(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    const-string v0, "data:"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v2, 0xe

    .line 16
    .line 17
    if-ge v0, v2, :cond_1

    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_1
    const/16 v0, 0x2c

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, -0x1

    .line 27
    if-eq v0, v2, :cond_4

    .line 28
    .line 29
    const/16 v2, 0xc

    .line 30
    .line 31
    if-ge v0, v2, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    add-int/lit8 v2, v0, -0x7

    .line 35
    .line 36
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const-string v3, ";base64"

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_3

    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    array-length v1, p1

    .line 61
    invoke-static {p1, v0, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_4
    :goto_0
    return-object v1
.end method

.method public final A0(Ll3/d$A;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Rect render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Ll3/d$A;->q:Ll3/d$o;

    .line 10
    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    iget-object v1, p1, Ll3/d$A;->r:Ll3/d$o;

    .line 14
    .line 15
    if-eqz v1, :cond_6

    .line 16
    .line 17
    invoke-virtual {v0}, Ll3/d$o;->i()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_6

    .line 22
    .line 23
    iget-object v0, p1, Ll3/d$A;->r:Ll3/d$o;

    .line 24
    .line 25
    invoke-virtual {v0}, Ll3/d$o;->i()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 33
    .line 34
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->k0(Ll3/d$A;)Landroid/graphics/Path;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 78
    .line 79
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 80
    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 87
    .line 88
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 89
    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    if-eqz v1, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_0
    return-void
.end method

.method public final B(Ljava/lang/String;Ljava/lang/Integer;Ll3/d$D$b;)Landroid/graphics/Typeface;
    .locals 3

    .line 1
    sget-object v0, Ll3/d$D$b;->b:Ll3/d$D$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne p3, v0, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p3, 0x0

    .line 10
    :goto_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/16 v0, 0x1f4

    .line 15
    .line 16
    if-le p2, v0, :cond_2

    .line 17
    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v1, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    if-eqz p3, :cond_3

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    :cond_3
    :goto_1
    const-string p2, "serif"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_4

    .line 34
    .line 35
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 36
    .line 37
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_2

    .line 42
    :cond_4
    const-string p2, "sans-serif"

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_5

    .line 49
    .line 50
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 51
    .line 52
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_2

    .line 57
    :cond_5
    const-string p2, "monospace"

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_6

    .line 64
    .line 65
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 66
    .line 67
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    goto :goto_2

    .line 72
    :cond_6
    const-string p2, "cursive"

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_7

    .line 79
    .line 80
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 81
    .line 82
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto :goto_2

    .line 87
    :cond_7
    const-string p2, "fantasy"

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_8

    .line 94
    .line 95
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 96
    .line 97
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    goto :goto_2

    .line 102
    :cond_8
    const/4 p1, 0x0

    .line 103
    :goto_2
    return-object p1
.end method

.method public final B0(Ll3/d$E;)V
    .locals 2

    .line 1
    iget-object v0, p1, Ll3/d$E;->s:Ll3/d$o;

    .line 2
    .line 3
    iget-object v1, p1, Ll3/d$E;->t:Ll3/d$o;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Ll3/e;->C0(Ll3/d$E;Ll3/d$o;Ll3/d$o;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final C(Ll3/d$M;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ll3/d$K;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Ll3/d$K;

    .line 7
    .line 8
    iget-object p1, p1, Ll3/d$K;->d:Ljava/lang/Boolean;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput-boolean p1, v0, Ll3/e$g;->h:Z

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final C0(Ll3/d$E;Ll3/d$o;Ll3/d$o;)V
    .locals 6

    .line 1
    iget-object v4, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 2
    .line 3
    iget-object v5, p1, Ll3/d$O;->o:Ll3/c;

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Ll3/e;->D0(Ll3/d$E;Ll3/d$o;Ll3/d$o;Ll3/d$a;Ll3/c;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final D(F)I
    .locals 1

    .line 1
    const/high16 v0, 0x43800000    # 256.0f

    .line 2
    .line 3
    mul-float p1, p1, v0

    .line 4
    .line 5
    float-to-int p1, p1

    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0xff

    .line 11
    .line 12
    if-le p1, v0, :cond_1

    .line 13
    .line 14
    const/16 p1, 0xff

    .line 15
    .line 16
    :cond_1
    :goto_0
    return p1
.end method

.method public final D0(Ll3/d$E;Ll3/d$o;Ll3/d$o;Ll3/d$a;Ll3/c;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Svg render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Ll3/d$o;->i()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    if-eqz p3, :cond_2

    .line 18
    .line 19
    invoke-virtual {p3}, Ll3/d$o;->i()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :cond_1
    return-void

    .line 26
    :cond_2
    if-nez p5, :cond_4

    .line 27
    .line 28
    iget-object p5, p1, Ll3/d$O;->o:Ll3/c;

    .line 29
    .line 30
    if-eqz p5, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    sget-object p5, Ll3/c;->e:Ll3/c;

    .line 34
    .line 35
    :cond_4
    :goto_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 36
    .line 37
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    return-void

    .line 47
    :cond_5
    iget-object v0, p1, Ll3/d$M;->b:Ll3/d$I;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    if-eqz v0, :cond_8

    .line 51
    .line 52
    iget-object v0, p1, Ll3/d$E;->q:Ll3/d$o;

    .line 53
    .line 54
    if-eqz v0, :cond_6

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    goto :goto_1

    .line 61
    :cond_6
    const/4 v0, 0x0

    .line 62
    :goto_1
    iget-object v2, p1, Ll3/d$E;->r:Ll3/d$o;

    .line 63
    .line 64
    if-eqz v2, :cond_7

    .line 65
    .line 66
    invoke-virtual {v2, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    :cond_7
    move v4, v1

    .line 71
    move v1, v0

    .line 72
    move v0, v4

    .line 73
    goto :goto_2

    .line 74
    :cond_8
    const/4 v0, 0x0

    .line 75
    :goto_2
    invoke-virtual {p0}, Ll3/e;->a0()Ll3/d$a;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz p2, :cond_9

    .line 80
    .line 81
    invoke-virtual {p2, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    goto :goto_3

    .line 86
    :cond_9
    iget p2, v2, Ll3/d$a;->c:F

    .line 87
    .line 88
    :goto_3
    if-eqz p3, :cond_a

    .line 89
    .line 90
    invoke-virtual {p3, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    goto :goto_4

    .line 95
    :cond_a
    iget p3, v2, Ll3/d$a;->d:F

    .line 96
    .line 97
    :goto_4
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 98
    .line 99
    new-instance v3, Ll3/d$a;

    .line 100
    .line 101
    invoke-direct {v3, v1, v0, p2, p3}, Ll3/d$a;-><init>(FFFF)V

    .line 102
    .line 103
    .line 104
    iput-object v3, v2, Ll3/e$g;->f:Ll3/d$a;

    .line 105
    .line 106
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 107
    .line 108
    iget-object p2, p2, Ll3/e$g;->a:Ll3/d$D;

    .line 109
    .line 110
    iget-object p2, p2, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-nez p2, :cond_b

    .line 117
    .line 118
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 119
    .line 120
    iget-object p2, p2, Ll3/e$g;->f:Ll3/d$a;

    .line 121
    .line 122
    iget p3, p2, Ll3/d$a;->a:F

    .line 123
    .line 124
    iget v0, p2, Ll3/d$a;->b:F

    .line 125
    .line 126
    iget v1, p2, Ll3/d$a;->c:F

    .line 127
    .line 128
    iget p2, p2, Ll3/d$a;->d:F

    .line 129
    .line 130
    invoke-virtual {p0, p3, v0, v1, p2}, Ll3/e;->S0(FFFF)V

    .line 131
    .line 132
    .line 133
    :cond_b
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 134
    .line 135
    iget-object p2, p2, Ll3/e$g;->f:Ll3/d$a;

    .line 136
    .line 137
    invoke-virtual {p0, p1, p2}, Ll3/e;->y(Ll3/d$J;Ll3/d$a;)V

    .line 138
    .line 139
    .line 140
    if-eqz p4, :cond_c

    .line 141
    .line 142
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 143
    .line 144
    iget-object p3, p0, Ll3/e;->f:Ll3/e$g;

    .line 145
    .line 146
    iget-object p3, p3, Ll3/e$g;->f:Ll3/d$a;

    .line 147
    .line 148
    invoke-virtual {p0, p3, p4, p5}, Ll3/e;->w(Ll3/d$a;Ll3/d$a;Ll3/c;)Landroid/graphics/Matrix;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    invoke-virtual {p2, p3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 153
    .line 154
    .line 155
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 156
    .line 157
    iget-object p3, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 158
    .line 159
    iput-object p3, p2, Ll3/e$g;->g:Ll3/d$a;

    .line 160
    .line 161
    :cond_c
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    invoke-virtual {p0}, Ll3/e;->b1()V

    .line 166
    .line 167
    .line 168
    const/4 p3, 0x1

    .line 169
    invoke-virtual {p0, p1, p3}, Ll3/e;->J0(Ll3/d$I;Z)V

    .line 170
    .line 171
    .line 172
    if-eqz p2, :cond_d

    .line 173
    .line 174
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 175
    .line 176
    .line 177
    :cond_d
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final E()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ll3/e$g;

    .line 13
    .line 14
    iput-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 15
    .line 16
    return-void
.end method

.method public final E0(Ll3/d$M;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ll3/d$s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ll3/e;->C(Ll3/d$M;)V

    .line 10
    .line 11
    .line 12
    instance-of v0, p1, Ll3/d$E;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, Ll3/d$E;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ll3/e;->B0(Ll3/d$E;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_1
    instance-of v0, p1, Ll3/d$d0;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p1, Ll3/d$d0;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ll3/e;->I0(Ll3/d$d0;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_2
    instance-of v0, p1, Ll3/d$R;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    check-cast p1, Ll3/d$R;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ll3/e;->F0(Ll3/d$R;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :cond_3
    instance-of v0, p1, Ll3/d$l;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    check-cast p1, Ll3/d$l;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ll3/e;->u0(Ll3/d$l;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    instance-of v0, p1, Ll3/d$n;

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    check-cast p1, Ll3/d$n;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ll3/e;->v0(Ll3/d$n;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    instance-of v0, p1, Ll3/d$u;

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    check-cast p1, Ll3/d$u;

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Ll3/e;->x0(Ll3/d$u;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_6
    instance-of v0, p1, Ll3/d$A;

    .line 76
    .line 77
    if-eqz v0, :cond_7

    .line 78
    .line 79
    check-cast p1, Ll3/d$A;

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Ll3/e;->A0(Ll3/d$A;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_7
    instance-of v0, p1, Ll3/d$c;

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    check-cast p1, Ll3/d$c;

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Ll3/e;->s0(Ll3/d$c;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_8
    instance-of v0, p1, Ll3/d$h;

    .line 96
    .line 97
    if-eqz v0, :cond_9

    .line 98
    .line 99
    check-cast p1, Ll3/d$h;

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Ll3/e;->t0(Ll3/d$h;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_9
    instance-of v0, p1, Ll3/d$p;

    .line 106
    .line 107
    if-eqz v0, :cond_a

    .line 108
    .line 109
    check-cast p1, Ll3/d$p;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ll3/e;->w0(Ll3/d$p;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_a
    instance-of v0, p1, Ll3/d$z;

    .line 116
    .line 117
    if-eqz v0, :cond_b

    .line 118
    .line 119
    check-cast p1, Ll3/d$z;

    .line 120
    .line 121
    invoke-virtual {p0, p1}, Ll3/e;->z0(Ll3/d$z;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_b
    instance-of v0, p1, Ll3/d$y;

    .line 126
    .line 127
    if-eqz v0, :cond_c

    .line 128
    .line 129
    check-cast p1, Ll3/d$y;

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Ll3/e;->y0(Ll3/d$y;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_c
    instance-of v0, p1, Ll3/d$V;

    .line 136
    .line 137
    if-eqz v0, :cond_d

    .line 138
    .line 139
    check-cast p1, Ll3/d$V;

    .line 140
    .line 141
    invoke-virtual {p0, p1}, Ll3/e;->H0(Ll3/d$V;)V

    .line 142
    .line 143
    .line 144
    :cond_d
    :goto_0
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final F()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->save(I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 8
    .line 9
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 15
    .line 16
    invoke-virtual {v0}, Ll3/e$g;->clone()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ll3/e$g;

    .line 21
    .line 22
    iput-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 23
    .line 24
    return-void
.end method

.method public final F0(Ll3/d$R;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Switch render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p1, Ll3/d$l;->o:Landroid/graphics/Matrix;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p0, p1}, Ll3/e;->O0(Ll3/d$R;)V

    .line 38
    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final G0(Ll3/d$S;Ll3/d$o;Ll3/d$o;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Symbol render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Ll3/d$o;->i()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    if-eqz p3, :cond_2

    .line 18
    .line 19
    invoke-virtual {p3}, Ll3/d$o;->i()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :cond_1
    return-void

    .line 26
    :cond_2
    iget-object v0, p1, Ll3/d$O;->o:Ll3/c;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_3
    sget-object v0, Ll3/c;->e:Ll3/c;

    .line 32
    .line 33
    :goto_0
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 34
    .line 35
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 36
    .line 37
    .line 38
    if-eqz p2, :cond_4

    .line 39
    .line 40
    invoke-virtual {p2, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    goto :goto_1

    .line 45
    :cond_4
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 46
    .line 47
    iget-object p2, p2, Ll3/e$g;->f:Ll3/d$a;

    .line 48
    .line 49
    iget p2, p2, Ll3/d$a;->c:F

    .line 50
    .line 51
    :goto_1
    if-eqz p3, :cond_5

    .line 52
    .line 53
    invoke-virtual {p3, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    goto :goto_2

    .line 58
    :cond_5
    iget-object p3, p0, Ll3/e;->f:Ll3/e$g;

    .line 59
    .line 60
    iget-object p3, p3, Ll3/e$g;->f:Ll3/d$a;

    .line 61
    .line 62
    iget p3, p3, Ll3/d$a;->d:F

    .line 63
    .line 64
    :goto_2
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 65
    .line 66
    new-instance v2, Ll3/d$a;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-direct {v2, v3, v3, p2, p3}, Ll3/d$a;-><init>(FFFF)V

    .line 70
    .line 71
    .line 72
    iput-object v2, v1, Ll3/e$g;->f:Ll3/d$a;

    .line 73
    .line 74
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 75
    .line 76
    iget-object p2, p2, Ll3/e$g;->a:Ll3/d$D;

    .line 77
    .line 78
    iget-object p2, p2, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_6

    .line 85
    .line 86
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 87
    .line 88
    iget-object p2, p2, Ll3/e$g;->f:Ll3/d$a;

    .line 89
    .line 90
    iget p3, p2, Ll3/d$a;->a:F

    .line 91
    .line 92
    iget v1, p2, Ll3/d$a;->b:F

    .line 93
    .line 94
    iget v2, p2, Ll3/d$a;->c:F

    .line 95
    .line 96
    iget p2, p2, Ll3/d$a;->d:F

    .line 97
    .line 98
    invoke-virtual {p0, p3, v1, v2, p2}, Ll3/e;->S0(FFFF)V

    .line 99
    .line 100
    .line 101
    :cond_6
    iget-object p2, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 102
    .line 103
    if-eqz p2, :cond_7

    .line 104
    .line 105
    iget-object p3, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 106
    .line 107
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 108
    .line 109
    iget-object v1, v1, Ll3/e$g;->f:Ll3/d$a;

    .line 110
    .line 111
    invoke-virtual {p0, v1, p2, v0}, Ll3/e;->w(Ll3/d$a;Ll3/d$a;Ll3/c;)Landroid/graphics/Matrix;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-virtual {p3, p2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 119
    .line 120
    iget-object p3, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 121
    .line 122
    iput-object p3, p2, Ll3/e$g;->g:Ll3/d$a;

    .line 123
    .line 124
    :cond_7
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    const/4 p3, 0x1

    .line 129
    invoke-virtual {p0, p1, p3}, Ll3/e;->J0(Ll3/d$I;Z)V

    .line 130
    .line 131
    .line 132
    if-eqz p2, :cond_8

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 135
    .line 136
    .line 137
    :cond_8
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public final H(ZLl3/d$a;Ll3/d$t;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->e:Ll3/d;

    .line 2
    .line 3
    iget-object v1, p3, Ll3/d$t;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_3

    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    new-array p2, p2, [Ljava/lang/Object;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string v0, "Fill"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v0, "Stroke"

    .line 20
    .line 21
    :goto_0
    const/4 v1, 0x0

    .line 22
    aput-object v0, p2, v1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iget-object v2, p3, Ll3/d$t;->a:Ljava/lang/String;

    .line 26
    .line 27
    aput-object v2, p2, v0

    .line 28
    .line 29
    const-string v0, "%s reference \'%s\' not found"

    .line 30
    .line 31
    invoke-static {v0, p2}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p3, Ll3/d$t;->b:Ll3/d$N;

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    iget-object p3, p0, Ll3/e;->f:Ll3/e$g;

    .line 39
    .line 40
    invoke-virtual {p0, p3, p1, p2}, Ll3/e;->T0(Ll3/e$g;ZLl3/d$N;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 47
    .line 48
    iput-boolean v1, p1, Ll3/e$g;->b:Z

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iget-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 52
    .line 53
    iput-boolean v1, p1, Ll3/e$g;->c:Z

    .line 54
    .line 55
    :goto_1
    return-void

    .line 56
    :cond_3
    instance-of p3, v0, Ll3/d$L;

    .line 57
    .line 58
    if-eqz p3, :cond_4

    .line 59
    .line 60
    move-object p3, v0

    .line 61
    check-cast p3, Ll3/d$L;

    .line 62
    .line 63
    invoke-virtual {p0, p1, p2, p3}, Ll3/e;->f0(ZLl3/d$a;Ll3/d$L;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    instance-of p3, v0, Ll3/d$P;

    .line 67
    .line 68
    if-eqz p3, :cond_5

    .line 69
    .line 70
    move-object p3, v0

    .line 71
    check-cast p3, Ll3/d$P;

    .line 72
    .line 73
    invoke-virtual {p0, p1, p2, p3}, Ll3/e;->l0(ZLl3/d$a;Ll3/d$P;)V

    .line 74
    .line 75
    .line 76
    :cond_5
    instance-of p2, v0, Ll3/d$B;

    .line 77
    .line 78
    if-eqz p2, :cond_6

    .line 79
    .line 80
    check-cast v0, Ll3/d$B;

    .line 81
    .line 82
    invoke-virtual {p0, p1, v0}, Ll3/e;->U0(ZLl3/d$B;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    return-void
.end method

.method public final H0(Ll3/d$V;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "Text render"

    .line 5
    .line 6
    invoke-static {v2, v1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v1, p1, Ll3/d$V;->s:Landroid/graphics/Matrix;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v1, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v1, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ll3/d$o;

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    const/4 v1, 0x0

    .line 56
    :goto_1
    iget-object v3, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 57
    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-nez v3, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    iget-object v3, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ll3/d$o;

    .line 74
    .line 75
    invoke-virtual {v3, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    goto :goto_3

    .line 80
    :cond_5
    :goto_2
    const/4 v3, 0x0

    .line 81
    :goto_3
    iget-object v4, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 82
    .line 83
    if-eqz v4, :cond_7

    .line 84
    .line 85
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_6

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    iget-object v4, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    check-cast v4, Ll3/d$o;

    .line 99
    .line 100
    invoke-virtual {v4, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    goto :goto_5

    .line 105
    :cond_7
    :goto_4
    const/4 v4, 0x0

    .line 106
    :goto_5
    iget-object v5, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 107
    .line 108
    if-eqz v5, :cond_9

    .line 109
    .line 110
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_8

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_8
    iget-object v2, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 118
    .line 119
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ll3/d$o;

    .line 124
    .line 125
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    :cond_9
    :goto_6
    invoke-virtual {p0}, Ll3/e;->W()Ll3/d$D$e;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    sget-object v5, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 134
    .line 135
    if-eq v0, v5, :cond_b

    .line 136
    .line 137
    invoke-virtual {p0, p1}, Ll3/e;->v(Ll3/d$X;)F

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    sget-object v6, Ll3/d$D$e;->b:Ll3/d$D$e;

    .line 142
    .line 143
    if-ne v0, v6, :cond_a

    .line 144
    .line 145
    const/high16 v0, 0x40000000    # 2.0f

    .line 146
    .line 147
    div-float/2addr v5, v0

    .line 148
    :cond_a
    sub-float/2addr v1, v5

    .line 149
    :cond_b
    iget-object v0, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 150
    .line 151
    if-nez v0, :cond_c

    .line 152
    .line 153
    new-instance v0, Ll3/e$h;

    .line 154
    .line 155
    invoke-direct {v0, p0, v1, v3}, Ll3/e$h;-><init>(Ll3/e;FF)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p1, v0}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 159
    .line 160
    .line 161
    new-instance v5, Ll3/d$a;

    .line 162
    .line 163
    iget-object v6, v0, Ll3/e$h;->d:Landroid/graphics/RectF;

    .line 164
    .line 165
    iget v7, v6, Landroid/graphics/RectF;->left:F

    .line 166
    .line 167
    iget v8, v6, Landroid/graphics/RectF;->top:F

    .line 168
    .line 169
    invoke-virtual {v6}, Landroid/graphics/RectF;->width()F

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    iget-object v0, v0, Ll3/e$h;->d:Landroid/graphics/RectF;

    .line 174
    .line 175
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    invoke-direct {v5, v7, v8, v6, v0}, Ll3/d$a;-><init>(FFFF)V

    .line 180
    .line 181
    .line 182
    iput-object v5, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 183
    .line 184
    :cond_c
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    new-instance v5, Ll3/e$e;

    .line 198
    .line 199
    add-float/2addr v1, v4

    .line 200
    add-float/2addr v3, v2

    .line 201
    invoke-direct {v5, p0, v1, v3}, Ll3/e$e;-><init>(Ll3/e;FF)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, p1, v5}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 205
    .line 206
    .line 207
    if-eqz v0, :cond_d

    .line 208
    .line 209
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 210
    .line 211
    .line 212
    :cond_d
    return-void
.end method

.method public final I()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final I0(Ll3/d$d0;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "Use render"

    .line 5
    .line 6
    invoke-static {v2, v1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p1, Ll3/d$d0;->s:Ll3/d$o;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Ll3/d$o;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v1, p1, Ll3/d$d0;->t:Ll3/d$o;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1}, Ll3/d$o;->i()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    :cond_1
    return-void

    .line 30
    :cond_2
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 31
    .line 32
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object v1, p1, Ll3/d$M;->a:Ll3/d;

    .line 43
    .line 44
    iget-object v2, p1, Ll3/d$d0;->p:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-nez v1, :cond_4

    .line 51
    .line 52
    iget-object p1, p1, Ll3/d$d0;->p:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    new-array v1, v1, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object p1, v1, v0

    .line 58
    .line 59
    const-string p1, "Use reference \'%s\' not found"

    .line 60
    .line 61
    invoke-static {p1, v1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_4
    iget-object v0, p1, Ll3/d$l;->o:Landroid/graphics/Matrix;

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 70
    .line 71
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    new-instance v0, Landroid/graphics/Matrix;

    .line 75
    .line 76
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v2, p1, Ll3/d$d0;->q:Ll3/d$o;

    .line 80
    .line 81
    const/4 v3, 0x0

    .line 82
    if-eqz v2, :cond_6

    .line 83
    .line 84
    invoke-virtual {v2, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    goto :goto_0

    .line 89
    :cond_6
    const/4 v2, 0x0

    .line 90
    :goto_0
    iget-object v4, p1, Ll3/d$d0;->r:Ll3/d$o;

    .line 91
    .line 92
    if-eqz v4, :cond_7

    .line 93
    .line 94
    invoke-virtual {v4, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    :cond_7
    invoke-virtual {v0, v2, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 99
    .line 100
    .line 101
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 102
    .line 103
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p0, p1}, Ll3/e;->n0(Ll3/d$I;)V

    .line 114
    .line 115
    .line 116
    instance-of v2, v1, Ll3/d$E;

    .line 117
    .line 118
    if-eqz v2, :cond_a

    .line 119
    .line 120
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 121
    .line 122
    .line 123
    check-cast v1, Ll3/d$E;

    .line 124
    .line 125
    iget-object v2, p1, Ll3/d$d0;->s:Ll3/d$o;

    .line 126
    .line 127
    if-eqz v2, :cond_8

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_8
    iget-object v2, v1, Ll3/d$E;->s:Ll3/d$o;

    .line 131
    .line 132
    :goto_1
    iget-object v3, p1, Ll3/d$d0;->t:Ll3/d$o;

    .line 133
    .line 134
    if-eqz v3, :cond_9

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_9
    iget-object v3, v1, Ll3/d$E;->t:Ll3/d$o;

    .line 138
    .line 139
    :goto_2
    invoke-virtual {p0, v1, v2, v3}, Ll3/e;->C0(Ll3/d$E;Ll3/d$o;Ll3/d$o;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 143
    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_a
    instance-of v2, v1, Ll3/d$S;

    .line 147
    .line 148
    if-eqz v2, :cond_d

    .line 149
    .line 150
    iget-object v2, p1, Ll3/d$d0;->s:Ll3/d$o;

    .line 151
    .line 152
    const/high16 v3, 0x42c80000    # 100.0f

    .line 153
    .line 154
    if-eqz v2, :cond_b

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_b
    new-instance v2, Ll3/d$o;

    .line 158
    .line 159
    sget-object v4, Ll3/d$c0;->i:Ll3/d$c0;

    .line 160
    .line 161
    invoke-direct {v2, v3, v4}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 162
    .line 163
    .line 164
    :goto_3
    iget-object v4, p1, Ll3/d$d0;->t:Ll3/d$o;

    .line 165
    .line 166
    if-eqz v4, :cond_c

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_c
    new-instance v4, Ll3/d$o;

    .line 170
    .line 171
    sget-object v5, Ll3/d$c0;->i:Ll3/d$c0;

    .line 172
    .line 173
    invoke-direct {v4, v3, v5}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 174
    .line 175
    .line 176
    :goto_4
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 177
    .line 178
    .line 179
    check-cast v1, Ll3/d$S;

    .line 180
    .line 181
    invoke-virtual {p0, v1, v2, v4}, Ll3/e;->G0(Ll3/d$S;Ll3/d$o;Ll3/d$o;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_d
    invoke-virtual {p0, v1}, Ll3/e;->E0(Ll3/d$M;)V

    .line 189
    .line 190
    .line 191
    :goto_5
    invoke-virtual {p0}, Ll3/e;->m0()V

    .line 192
    .line 193
    .line 194
    if-eqz v0, :cond_e

    .line 195
    .line 196
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 197
    .line 198
    .line 199
    :cond_e
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 200
    .line 201
    .line 202
    return-void
.end method

.method public final J(Ll3/d$J;Landroid/graphics/Path;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 6
    .line 7
    instance-of v1, v0, Ll3/d$t;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Ll3/e;->e:Ll3/d;

    .line 12
    .line 13
    check-cast v0, Ll3/d$t;

    .line 14
    .line 15
    iget-object v0, v0, Ll3/d$t;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    instance-of v1, v0, Ll3/d$x;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    check-cast v0, Ll3/d$x;

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, v0}, Ll3/e;->T(Ll3/d$J;Landroid/graphics/Path;Ll3/d$x;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 32
    .line 33
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 34
    .line 35
    iget-object v0, v0, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final J0(Ll3/d$I;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll3/e;->n0(Ll3/d$I;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-interface {p1}, Ll3/d$I;->getChildren()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Ll3/e;->m0()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void

    .line 26
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ll3/d$M;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ll3/e;->E0(Ll3/d$M;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0
.end method

.method public final K(Landroid/graphics/Path;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v1, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v1, v1, Ll3/d$D;->X:Ll3/d$D$h;

    .line 6
    .line 7
    sget-object v2, Ll3/d$D$h;->b:Ll3/d$D$h;

    .line 8
    .line 9
    if-ne v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getMatrix()Landroid/graphics/Matrix;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Landroid/graphics/Path;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 26
    .line 27
    new-instance v2, Landroid/graphics/Matrix;

    .line 28
    .line 29
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 36
    .line 37
    iget-object p1, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/graphics/Paint;->getShader()Landroid/graphics/Shader;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v2, Landroid/graphics/Matrix;

    .line 44
    .line 45
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 46
    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1, v2}, Landroid/graphics/Shader;->getLocalMatrix(Landroid/graphics/Matrix;)Z

    .line 51
    .line 52
    .line 53
    new-instance v3, Landroid/graphics/Matrix;

    .line 54
    .line 55
    invoke-direct {v3, v2}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v0}, Landroid/graphics/Matrix;->postConcat(Landroid/graphics/Matrix;)Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object v3, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 65
    .line 66
    iget-object v4, p0, Ll3/e;->f:Ll3/e$g;

    .line 67
    .line 68
    iget-object v4, v4, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 69
    .line 70
    invoke-virtual {v3, v1, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 76
    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1, v2}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 85
    .line 86
    iget-object v0, v0, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-virtual {v1, p1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_0
    return-void
.end method

.method public K0(Ll3/d;Ll3/d$a;Ll3/c;Z)V
    .locals 6

    .line 1
    iput-object p1, p0, Ll3/e;->e:Ll3/d;

    .line 2
    .line 3
    iput-boolean p4, p0, Ll3/e;->d:Z

    .line 4
    .line 5
    invoke-virtual {p1}, Ll3/d;->x()Ll3/d$E;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    new-array p1, p1, [Ljava/lang/Object;

    .line 13
    .line 14
    const-string p2, "Nothing to render. Document is empty."

    .line 15
    .line 16
    invoke-static {p2, p1}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0}, Ll3/e;->R0()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Ll3/e;->C(Ll3/d$M;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Ll3/d$E;->s:Ll3/d$o;

    .line 27
    .line 28
    iget-object v3, v1, Ll3/d$E;->t:Ll3/d$o;

    .line 29
    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    :goto_0
    move-object v4, p2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object p2, v1, Ll3/d$Q;->p:Ll3/d$a;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :goto_1
    if-eqz p3, :cond_2

    .line 38
    .line 39
    :goto_2
    move-object v5, p3

    .line 40
    goto :goto_3

    .line 41
    :cond_2
    iget-object p3, v1, Ll3/d$O;->o:Ll3/c;

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :goto_3
    move-object v0, p0

    .line 45
    invoke-virtual/range {v0 .. v5}, Ll3/e;->D0(Ll3/d$E;Ll3/d$o;Ll3/d$o;Ll3/d$a;Ll3/c;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final L()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 14
    .line 15
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Ll3/e;->k:Ljava/util/Stack;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    new-instance v1, Landroid/graphics/Canvas;

    .line 25
    .line 26
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getMatrix()Landroid/graphics/Matrix;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception v0

    .line 42
    const/4 v1, 0x0

    .line 43
    new-array v1, v1, [Ljava/lang/Object;

    .line 44
    .line 45
    const-string v2, "Not enough memory to create temporary bitmaps for mask processing"

    .line 46
    .line 47
    invoke-static {v2, v1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    throw v0
.end method

.method public final L0(Ll3/d$q;Ll3/e$b;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Ll3/d$q;->v:Ljava/lang/Float;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget v0, p2, Ll3/e$b;->c:F

    .line 20
    .line 21
    cmpl-float v2, v0, v1

    .line 22
    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    iget v2, p2, Ll3/e$b;->d:F

    .line 26
    .line 27
    cmpl-float v2, v2, v1

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    :cond_0
    iget v2, p2, Ll3/e$b;->d:F

    .line 32
    .line 33
    float-to-double v2, v2

    .line 34
    float-to-double v4, v0

    .line 35
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    invoke-static {v2, v3}, Ljava/lang/Math;->toDegrees(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    double-to-float v0, v2

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, p1, Ll3/d$q;->v:Ljava/lang/Float;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v0, 0x0

    .line 53
    :goto_0
    iget-boolean v2, p1, Ll3/d$q;->q:Z

    .line 54
    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    const/high16 v2, 0x3f800000    # 1.0f

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 61
    .line 62
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 63
    .line 64
    iget-object v2, v2, Ll3/d$D;->g:Ll3/d$o;

    .line 65
    .line 66
    iget v3, p0, Ll3/e;->c:F

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Ll3/d$o;->c(F)F

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    :goto_1
    invoke-virtual {p0, p1}, Ll3/e;->U(Ll3/d$M;)Ll3/e$g;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    iput-object v3, p0, Ll3/e;->f:Ll3/e$g;

    .line 77
    .line 78
    new-instance v3, Landroid/graphics/Matrix;

    .line 79
    .line 80
    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    .line 81
    .line 82
    .line 83
    iget v4, p2, Ll3/e$b;->a:F

    .line 84
    .line 85
    iget p2, p2, Ll3/e$b;->b:F

    .line 86
    .line 87
    invoke-virtual {v3, v4, p2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v0}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v2, v2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 94
    .line 95
    .line 96
    iget-object p2, p1, Ll3/d$q;->r:Ll3/d$o;

    .line 97
    .line 98
    if-eqz p2, :cond_4

    .line 99
    .line 100
    invoke-virtual {p2, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    const/4 p2, 0x0

    .line 106
    :goto_2
    iget-object v0, p1, Ll3/d$q;->s:Ll3/d$o;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    goto :goto_3

    .line 115
    :cond_5
    const/4 v0, 0x0

    .line 116
    :goto_3
    iget-object v2, p1, Ll3/d$q;->t:Ll3/d$o;

    .line 117
    .line 118
    const/high16 v4, 0x40400000    # 3.0f

    .line 119
    .line 120
    if-eqz v2, :cond_6

    .line 121
    .line 122
    invoke-virtual {v2, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    goto :goto_4

    .line 127
    :cond_6
    const/high16 v2, 0x40400000    # 3.0f

    .line 128
    .line 129
    :goto_4
    iget-object v5, p1, Ll3/d$q;->u:Ll3/d$o;

    .line 130
    .line 131
    if-eqz v5, :cond_7

    .line 132
    .line 133
    invoke-virtual {v5, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    :cond_7
    iget-object v5, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 138
    .line 139
    if-eqz v5, :cond_8

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_8
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 143
    .line 144
    iget-object v5, v5, Ll3/e$g;->f:Ll3/d$a;

    .line 145
    .line 146
    :goto_5
    iget v6, v5, Ll3/d$a;->c:F

    .line 147
    .line 148
    div-float v6, v2, v6

    .line 149
    .line 150
    iget v7, v5, Ll3/d$a;->d:F

    .line 151
    .line 152
    div-float v7, v4, v7

    .line 153
    .line 154
    iget-object v8, p1, Ll3/d$O;->o:Ll3/c;

    .line 155
    .line 156
    if-eqz v8, :cond_9

    .line 157
    .line 158
    goto :goto_6

    .line 159
    :cond_9
    sget-object v8, Ll3/c;->e:Ll3/c;

    .line 160
    .line 161
    :goto_6
    sget-object v9, Ll3/c;->d:Ll3/c;

    .line 162
    .line 163
    invoke-virtual {v8, v9}, Ll3/c;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    if-nez v9, :cond_b

    .line 168
    .line 169
    invoke-virtual {v8}, Ll3/c;->b()Ll3/c$b;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    sget-object v10, Ll3/c$b;->b:Ll3/c$b;

    .line 174
    .line 175
    if-ne v9, v10, :cond_a

    .line 176
    .line 177
    invoke-static {v6, v7}, Ljava/lang/Math;->max(FF)F

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    goto :goto_7

    .line 182
    :cond_a
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    :goto_7
    move v7, v6

    .line 187
    :cond_b
    neg-float p2, p2

    .line 188
    mul-float p2, p2, v6

    .line 189
    .line 190
    neg-float v0, v0

    .line 191
    mul-float v0, v0, v7

    .line 192
    .line 193
    invoke-virtual {v3, p2, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 194
    .line 195
    .line 196
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 197
    .line 198
    invoke-virtual {p2, v3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 199
    .line 200
    .line 201
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 202
    .line 203
    iget-object p2, p2, Ll3/e$g;->a:Ll3/d$D;

    .line 204
    .line 205
    iget-object p2, p2, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 206
    .line 207
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 208
    .line 209
    .line 210
    move-result p2

    .line 211
    if-nez p2, :cond_e

    .line 212
    .line 213
    iget p2, v5, Ll3/d$a;->c:F

    .line 214
    .line 215
    mul-float p2, p2, v6

    .line 216
    .line 217
    iget v0, v5, Ll3/d$a;->d:F

    .line 218
    .line 219
    mul-float v0, v0, v7

    .line 220
    .line 221
    invoke-static {}, Ll3/e;->a()[I

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-virtual {v8}, Ll3/c;->a()Ll3/c$a;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 230
    .line 231
    .line 232
    move-result v9

    .line 233
    aget v5, v5, v9

    .line 234
    .line 235
    const/4 v9, 0x3

    .line 236
    const/high16 v10, 0x40000000    # 2.0f

    .line 237
    .line 238
    if-eq v5, v9, :cond_d

    .line 239
    .line 240
    const/4 v9, 0x4

    .line 241
    if-eq v5, v9, :cond_c

    .line 242
    .line 243
    const/4 v9, 0x6

    .line 244
    if-eq v5, v9, :cond_d

    .line 245
    .line 246
    const/4 v9, 0x7

    .line 247
    if-eq v5, v9, :cond_c

    .line 248
    .line 249
    const/16 v9, 0x9

    .line 250
    .line 251
    if-eq v5, v9, :cond_d

    .line 252
    .line 253
    const/16 v9, 0xa

    .line 254
    .line 255
    if-eq v5, v9, :cond_c

    .line 256
    .line 257
    const/4 p2, 0x0

    .line 258
    goto :goto_9

    .line 259
    :cond_c
    sub-float p2, v2, p2

    .line 260
    .line 261
    :goto_8
    sub-float p2, v1, p2

    .line 262
    .line 263
    goto :goto_9

    .line 264
    :cond_d
    sub-float p2, v2, p2

    .line 265
    .line 266
    div-float/2addr p2, v10

    .line 267
    goto :goto_8

    .line 268
    :goto_9
    invoke-static {}, Ll3/e;->a()[I

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    invoke-virtual {v8}, Ll3/c;->a()Ll3/c$a;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    aget v5, v5, v8

    .line 281
    .line 282
    packed-switch v5, :pswitch_data_0

    .line 283
    .line 284
    .line 285
    goto :goto_b

    .line 286
    :pswitch_0
    sub-float v0, v4, v0

    .line 287
    .line 288
    :goto_a
    sub-float/2addr v1, v0

    .line 289
    goto :goto_b

    .line 290
    :pswitch_1
    sub-float v0, v4, v0

    .line 291
    .line 292
    div-float/2addr v0, v10

    .line 293
    goto :goto_a

    .line 294
    :goto_b
    invoke-virtual {p0, p2, v1, v2, v4}, Ll3/e;->S0(FFFF)V

    .line 295
    .line 296
    .line 297
    :cond_e
    invoke-virtual {v3}, Landroid/graphics/Matrix;->reset()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3, v6, v7}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 301
    .line 302
    .line 303
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 304
    .line 305
    invoke-virtual {p2, v3}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    const/4 v0, 0x0

    .line 313
    invoke-virtual {p0, p1, v0}, Ll3/e;->J0(Ll3/d$I;Z)V

    .line 314
    .line 315
    .line 316
    if-eqz p2, :cond_f

    .line 317
    .line 318
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 319
    .line 320
    .line 321
    :cond_f
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 322
    .line 323
    .line 324
    return-void

    .line 325
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final M(Ll3/d$X;Ll3/e$i;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p1, Ll3/d$G;->i:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ll3/d$M;

    .line 28
    .line 29
    instance-of v3, v2, Ll3/d$b0;

    .line 30
    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    check-cast v2, Ll3/d$b0;

    .line 34
    .line 35
    iget-object v2, v2, Ll3/d$b0;->c:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    xor-int/2addr v3, v0

    .line 42
    invoke-virtual {p0, v2, v1, v3}, Ll3/e;->X0(Ljava/lang/String;ZZ)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p2, v1}, Ll3/e$i;->b(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-virtual {p0, v2, p2}, Ll3/e;->q0(Ll3/d$M;Ll3/e$i;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    const/4 v1, 0x0

    .line 54
    goto :goto_0
.end method

.method public final M0(Ll3/d$k;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 4
    .line 5
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 6
    .line 7
    iget-object v3, v2, Ll3/d$D;->x:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    iget-object v4, v2, Ll3/d$D;->y:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    iget-object v2, v2, Ll3/d$D;->z:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string v2, "Marker reference \'%s\' not found"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    iget-object v5, p1, Ll3/d$M;->a:Ll3/d;

    .line 26
    .line 27
    invoke-virtual {v5, v3}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    check-cast v3, Ll3/d$q;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v3, p0, Ll3/e;->f:Ll3/e$g;

    .line 37
    .line 38
    iget-object v3, v3, Ll3/e$g;->a:Ll3/d$D;

    .line 39
    .line 40
    iget-object v3, v3, Ll3/d$D;->x:Ljava/lang/String;

    .line 41
    .line 42
    new-array v5, v1, [Ljava/lang/Object;

    .line 43
    .line 44
    aput-object v3, v5, v0

    .line 45
    .line 46
    invoke-static {v2, v5}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    move-object v3, v4

    .line 50
    :goto_0
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 51
    .line 52
    iget-object v5, v5, Ll3/e$g;->a:Ll3/d$D;

    .line 53
    .line 54
    iget-object v5, v5, Ll3/d$D;->y:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v5, :cond_4

    .line 57
    .line 58
    iget-object v6, p1, Ll3/d$M;->a:Ll3/d;

    .line 59
    .line 60
    invoke-virtual {v6, v5}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_3

    .line 65
    .line 66
    check-cast v5, Ll3/d$q;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 70
    .line 71
    iget-object v5, v5, Ll3/e$g;->a:Ll3/d$D;

    .line 72
    .line 73
    iget-object v5, v5, Ll3/d$D;->y:Ljava/lang/String;

    .line 74
    .line 75
    new-array v6, v1, [Ljava/lang/Object;

    .line 76
    .line 77
    aput-object v5, v6, v0

    .line 78
    .line 79
    invoke-static {v2, v6}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    move-object v5, v4

    .line 83
    :goto_1
    iget-object v6, p0, Ll3/e;->f:Ll3/e$g;

    .line 84
    .line 85
    iget-object v6, v6, Ll3/e$g;->a:Ll3/d$D;

    .line 86
    .line 87
    iget-object v6, v6, Ll3/d$D;->z:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz v6, :cond_6

    .line 90
    .line 91
    iget-object v7, p1, Ll3/d$M;->a:Ll3/d;

    .line 92
    .line 93
    invoke-virtual {v7, v6}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    if-eqz v6, :cond_5

    .line 98
    .line 99
    check-cast v6, Ll3/d$q;

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    iget-object v6, p0, Ll3/e;->f:Ll3/e$g;

    .line 103
    .line 104
    iget-object v6, v6, Ll3/e$g;->a:Ll3/d$D;

    .line 105
    .line 106
    iget-object v6, v6, Ll3/d$D;->z:Ljava/lang/String;

    .line 107
    .line 108
    new-array v7, v1, [Ljava/lang/Object;

    .line 109
    .line 110
    aput-object v6, v7, v0

    .line 111
    .line 112
    invoke-static {v2, v7}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_6
    move-object v6, v4

    .line 116
    :goto_2
    instance-of v2, p1, Ll3/d$u;

    .line 117
    .line 118
    if-eqz v2, :cond_7

    .line 119
    .line 120
    new-instance v2, Ll3/e$a;

    .line 121
    .line 122
    check-cast p1, Ll3/d$u;

    .line 123
    .line 124
    iget-object p1, p1, Ll3/d$u;->o:Ll3/d$v;

    .line 125
    .line 126
    invoke-direct {v2, p0, p1}, Ll3/e$a;-><init>(Ll3/e;Ll3/d$v;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Ll3/e$a;->f()Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    goto :goto_3

    .line 134
    :cond_7
    instance-of v2, p1, Ll3/d$p;

    .line 135
    .line 136
    if-eqz v2, :cond_8

    .line 137
    .line 138
    check-cast p1, Ll3/d$p;

    .line 139
    .line 140
    invoke-virtual {p0, p1}, Ll3/e;->s(Ll3/d$p;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    goto :goto_3

    .line 145
    :cond_8
    check-cast p1, Ll3/d$y;

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Ll3/e;->t(Ll3/d$y;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    :goto_3
    if-nez p1, :cond_9

    .line 152
    .line 153
    return-void

    .line 154
    :cond_9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_a

    .line 159
    .line 160
    return-void

    .line 161
    :cond_a
    iget-object v7, p0, Ll3/e;->f:Ll3/e$g;

    .line 162
    .line 163
    iget-object v7, v7, Ll3/e$g;->a:Ll3/d$D;

    .line 164
    .line 165
    iput-object v4, v7, Ll3/d$D;->z:Ljava/lang/String;

    .line 166
    .line 167
    iput-object v4, v7, Ll3/d$D;->y:Ljava/lang/String;

    .line 168
    .line 169
    iput-object v4, v7, Ll3/d$D;->x:Ljava/lang/String;

    .line 170
    .line 171
    if-eqz v3, :cond_b

    .line 172
    .line 173
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Ll3/e$b;

    .line 178
    .line 179
    invoke-virtual {p0, v3, v0}, Ll3/e;->L0(Ll3/d$q;Ll3/e$b;)V

    .line 180
    .line 181
    .line 182
    :cond_b
    if-eqz v5, :cond_d

    .line 183
    .line 184
    const/4 v0, 0x1

    .line 185
    :goto_4
    add-int/lit8 v3, v2, -0x1

    .line 186
    .line 187
    if-lt v0, v3, :cond_c

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_c
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    check-cast v3, Ll3/e$b;

    .line 195
    .line 196
    invoke-virtual {p0, v5, v3}, Ll3/e;->L0(Ll3/d$q;Ll3/e$b;)V

    .line 197
    .line 198
    .line 199
    add-int/2addr v0, v1

    .line 200
    goto :goto_4

    .line 201
    :cond_d
    :goto_5
    if-eqz v6, :cond_e

    .line 202
    .line 203
    sub-int/2addr v2, v1

    .line 204
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    check-cast p1, Ll3/e$b;

    .line 209
    .line 210
    invoke-virtual {p0, v6, p1}, Ll3/e;->L0(Ll3/d$q;Ll3/e$b;)V

    .line 211
    .line 212
    .line 213
    :cond_e
    return-void
.end method

.method public final N0(Ll3/d$r;Ll3/d$J;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "Mask render"

    .line 5
    .line 6
    invoke-static {v2, v1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p1, Ll3/d$r;->o:Ljava/lang/Boolean;

    .line 10
    .line 11
    const/high16 v2, 0x3f800000    # 1.0f

    .line 12
    .line 13
    if-eqz v1, :cond_4

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    iget-object v1, p1, Ll3/d$r;->s:Ll3/d$o;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v1, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 31
    .line 32
    iget v1, v1, Ll3/d$a;->c:F

    .line 33
    .line 34
    :goto_0
    iget-object v3, p1, Ll3/d$r;->t:Ll3/d$o;

    .line 35
    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    iget-object v3, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 44
    .line 45
    iget v3, v3, Ll3/d$a;->d:F

    .line 46
    .line 47
    :goto_1
    iget-object v4, p1, Ll3/d$r;->q:Ll3/d$o;

    .line 48
    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    invoke-virtual {v4, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget-object v4, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 56
    .line 57
    iget v5, v4, Ll3/d$a;->a:F

    .line 58
    .line 59
    iget v4, v4, Ll3/d$a;->c:F

    .line 60
    .line 61
    :goto_2
    iget-object v4, p1, Ll3/d$r;->r:Ll3/d$o;

    .line 62
    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    invoke-virtual {v4, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 66
    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_3
    iget-object v4, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 70
    .line 71
    iget v5, v4, Ll3/d$a;->b:F

    .line 72
    .line 73
    iget v4, v4, Ll3/d$a;->d:F

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    iget-object v1, p1, Ll3/d$r;->q:Ll3/d$o;

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    invoke-virtual {v1, p0, v2}, Ll3/d$o;->e(Ll3/e;F)F

    .line 81
    .line 82
    .line 83
    :cond_5
    iget-object v1, p1, Ll3/d$r;->r:Ll3/d$o;

    .line 84
    .line 85
    if-eqz v1, :cond_6

    .line 86
    .line 87
    invoke-virtual {v1, p0, v2}, Ll3/d$o;->e(Ll3/e;F)F

    .line 88
    .line 89
    .line 90
    :cond_6
    iget-object v1, p1, Ll3/d$r;->s:Ll3/d$o;

    .line 91
    .line 92
    const v3, 0x3f99999a    # 1.2f

    .line 93
    .line 94
    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    invoke-virtual {v1, p0, v2}, Ll3/d$o;->e(Ll3/e;F)F

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    goto :goto_3

    .line 102
    :cond_7
    const v1, 0x3f99999a    # 1.2f

    .line 103
    .line 104
    .line 105
    :goto_3
    iget-object v4, p1, Ll3/d$r;->t:Ll3/d$o;

    .line 106
    .line 107
    if-eqz v4, :cond_8

    .line 108
    .line 109
    invoke-virtual {v4, p0, v2}, Ll3/d$o;->e(Ll3/e;F)F

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    :cond_8
    iget-object v4, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 114
    .line 115
    iget v5, v4, Ll3/d$a;->a:F

    .line 116
    .line 117
    iget v5, v4, Ll3/d$a;->c:F

    .line 118
    .line 119
    iget v6, v4, Ll3/d$a;->b:F

    .line 120
    .line 121
    iget v4, v4, Ll3/d$a;->d:F

    .line 122
    .line 123
    mul-float v1, v1, v5

    .line 124
    .line 125
    mul-float v3, v3, v4

    .line 126
    .line 127
    :goto_4
    const/4 v4, 0x0

    .line 128
    cmpl-float v1, v1, v4

    .line 129
    .line 130
    if-eqz v1, :cond_b

    .line 131
    .line 132
    cmpl-float v1, v3, v4

    .line 133
    .line 134
    if-nez v1, :cond_9

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_9
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, p1}, Ll3/e;->U(Ll3/d$M;)Ll3/e$g;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iput-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 145
    .line 146
    iget-object v1, v1, Ll3/e$g;->a:Ll3/d$D;

    .line 147
    .line 148
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iput-object v2, v1, Ll3/d$D;->m:Ljava/lang/Float;

    .line 153
    .line 154
    iget-object v1, p1, Ll3/d$r;->p:Ljava/lang/Boolean;

    .line 155
    .line 156
    if-eqz v1, :cond_a

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-nez v1, :cond_a

    .line 163
    .line 164
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 165
    .line 166
    iget-object v2, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 167
    .line 168
    iget v3, v2, Ll3/d$a;->a:F

    .line 169
    .line 170
    iget v2, v2, Ll3/d$a;->b:F

    .line 171
    .line 172
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 173
    .line 174
    .line 175
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 176
    .line 177
    iget-object p2, p2, Ll3/d$J;->h:Ll3/d$a;

    .line 178
    .line 179
    iget v2, p2, Ll3/d$a;->c:F

    .line 180
    .line 181
    iget p2, p2, Ll3/d$a;->d:F

    .line 182
    .line 183
    invoke-virtual {v1, v2, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 184
    .line 185
    .line 186
    :cond_a
    invoke-virtual {p0, p1, v0}, Ll3/e;->J0(Ll3/d$I;Z)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 190
    .line 191
    .line 192
    :cond_b
    :goto_5
    return-void
.end method

.method public final O(Ll3/d$X;Ljava/lang/StringBuilder;)V
    .locals 4

    .line 1
    iget-object p1, p1, Ll3/d$G;->i:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ll3/d$M;

    .line 21
    .line 22
    instance-of v3, v2, Ll3/d$X;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Ll3/d$X;

    .line 27
    .line 28
    invoke-virtual {p0, v2, p2}, Ll3/e;->O(Ll3/d$X;Ljava/lang/StringBuilder;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    instance-of v3, v2, Ll3/d$b0;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    check-cast v2, Ll3/d$b0;

    .line 37
    .line 38
    iget-object v2, v2, Ll3/d$b0;->c:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    xor-int/2addr v3, v0

    .line 45
    invoke-virtual {p0, v2, v1, v3}, Ll3/e;->X0(Ljava/lang/String;ZZ)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_1
    const/4 v1, 0x0

    .line 53
    goto :goto_0
.end method

.method public final O0(Ll3/d$R;)V
    .locals 7

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Ll3/e;->e:Ll3/d;

    .line 10
    .line 11
    invoke-virtual {v1}, Ll3/d;->q()Ll3/f;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Ll3/d$G;->getChildren()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ll3/d$M;

    .line 36
    .line 37
    instance-of v3, v2, Ll3/d$F;

    .line 38
    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object v3, v2

    .line 43
    check-cast v3, Ll3/d$F;

    .line 44
    .line 45
    invoke-interface {v3}, Ll3/d$F;->c()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-interface {v3}, Ll3/d$F;->b()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_4

    .line 57
    .line 58
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_0

    .line 63
    .line 64
    invoke-interface {v4, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_4

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    invoke-interface {v3}, Ll3/d$F;->getRequiredFeatures()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-eqz v4, :cond_5

    .line 76
    .line 77
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_0

    .line 82
    .line 83
    sget-object v5, Ll3/h;->g2:Ljava/util/HashSet;

    .line 84
    .line 85
    invoke-virtual {v5, v4}, Ljava/util/AbstractCollection;->containsAll(Ljava/util/Collection;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_5

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    invoke-interface {v3}, Ll3/d$F;->l()Ljava/util/Set;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-eqz v4, :cond_9

    .line 97
    .line 98
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-nez v5, :cond_0

    .line 103
    .line 104
    if-nez v1, :cond_6

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-nez v5, :cond_8

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_8
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    check-cast v5, Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v1, v5}, Ll3/f;->a(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    if-nez v5, :cond_7

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_9
    :goto_1
    invoke-interface {v3}, Ll3/d$F;->m()Ljava/util/Set;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v3, :cond_d

    .line 136
    .line 137
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-nez v4, :cond_0

    .line 142
    .line 143
    if-nez v1, :cond_a

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_a
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    :cond_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-nez v4, :cond_c

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_c
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    check-cast v4, Ljava/lang/String;

    .line 162
    .line 163
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 164
    .line 165
    iget-object v5, v5, Ll3/e$g;->a:Ll3/d$D;

    .line 166
    .line 167
    iget-object v5, v5, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 168
    .line 169
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    iget-object v6, p0, Ll3/e;->f:Ll3/e$g;

    .line 174
    .line 175
    iget-object v6, v6, Ll3/e$g;->a:Ll3/d$D;

    .line 176
    .line 177
    iget-object v6, v6, Ll3/d$D;->r:Ll3/d$D$b;

    .line 178
    .line 179
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-virtual {v1, v4, v5, v6}, Ll3/f;->b(Ljava/lang/String;ILjava/lang/String;)Landroid/graphics/Typeface;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    if-nez v4, :cond_b

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_d
    :goto_2
    invoke-virtual {p0, v2}, Ll3/e;->E0(Ll3/d$M;)V

    .line 192
    .line 193
    .line 194
    :goto_3
    return-void
.end method

.method public final P(Ll3/d$i;Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p1, Ll3/d$M;->a:Ll3/d;

    .line 4
    .line 5
    invoke-virtual {v2, p2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    const-string p1, "Gradient reference \'%s\' not found"

    .line 12
    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    .line 14
    .line 15
    aput-object p2, v0, v1

    .line 16
    .line 17
    invoke-static {p1, v0}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    instance-of v3, v2, Ll3/d$i;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    new-array p1, v1, [Ljava/lang/Object;

    .line 26
    .line 27
    const-string p2, "Gradient href attributes must point to other gradient elements"

    .line 28
    .line 29
    invoke-static {p2, p1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    if-ne v2, p1, :cond_2

    .line 34
    .line 35
    const-string p1, "Circular reference in gradient href attribute \'%s\'"

    .line 36
    .line 37
    new-array v0, v0, [Ljava/lang/Object;

    .line 38
    .line 39
    aput-object p2, v0, v1

    .line 40
    .line 41
    invoke-static {p1, v0}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    move-object p2, v2

    .line 46
    check-cast p2, Ll3/d$i;

    .line 47
    .line 48
    iget-object v0, p1, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    iget-object v0, p2, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 53
    .line 54
    iput-object v0, p1, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 55
    .line 56
    :cond_3
    iget-object v0, p1, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 57
    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    iget-object v0, p2, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 61
    .line 62
    iput-object v0, p1, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 63
    .line 64
    :cond_4
    iget-object v0, p1, Ll3/d$i;->k:Ll3/d$j;

    .line 65
    .line 66
    if-nez v0, :cond_5

    .line 67
    .line 68
    iget-object v0, p2, Ll3/d$i;->k:Ll3/d$j;

    .line 69
    .line 70
    iput-object v0, p1, Ll3/d$i;->k:Ll3/d$j;

    .line 71
    .line 72
    :cond_5
    iget-object v0, p1, Ll3/d$i;->h:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    iget-object v0, p2, Ll3/d$i;->h:Ljava/util/List;

    .line 81
    .line 82
    iput-object v0, p1, Ll3/d$i;->h:Ljava/util/List;

    .line 83
    .line 84
    :cond_6
    :try_start_0
    instance-of v0, p1, Ll3/d$L;

    .line 85
    .line 86
    if-eqz v0, :cond_7

    .line 87
    .line 88
    move-object v0, p1

    .line 89
    check-cast v0, Ll3/d$L;

    .line 90
    .line 91
    check-cast v2, Ll3/d$L;

    .line 92
    .line 93
    invoke-virtual {p0, v0, v2}, Ll3/e;->Q(Ll3/d$L;Ll3/d$L;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catch_0
    nop

    .line 98
    goto :goto_0

    .line 99
    :cond_7
    move-object v0, p1

    .line 100
    check-cast v0, Ll3/d$P;

    .line 101
    .line 102
    check-cast v2, Ll3/d$P;

    .line 103
    .line 104
    invoke-virtual {p0, v0, v2}, Ll3/e;->R(Ll3/d$P;Ll3/d$P;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 105
    .line 106
    .line 107
    :goto_0
    iget-object p2, p2, Ll3/d$i;->l:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz p2, :cond_8

    .line 110
    .line 111
    invoke-virtual {p0, p1, p2}, Ll3/e;->P(Ll3/d$i;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_8
    return-void
.end method

.method public final P0(Ll3/d$Y;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "TextPath render"

    .line 5
    .line 6
    invoke-static {v2, v1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v1, p1, Ll3/d$M;->a:Ll3/d;

    .line 29
    .line 30
    iget-object v2, p1, Ll3/d$Y;->o:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    iget-object p1, p1, Ll3/d$Y;->o:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    new-array v1, v1, [Ljava/lang/Object;

    .line 42
    .line 43
    aput-object p1, v1, v0

    .line 44
    .line 45
    const-string p1, "TextPath reference \'%s\' not found"

    .line 46
    .line 47
    invoke-static {p1, v1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    check-cast v1, Ll3/d$u;

    .line 52
    .line 53
    new-instance v2, Ll3/e$c;

    .line 54
    .line 55
    iget-object v3, v1, Ll3/d$u;->o:Ll3/d$v;

    .line 56
    .line 57
    invoke-direct {v2, p0, v3}, Ll3/e$c;-><init>(Ll3/e;Ll3/d$v;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ll3/e$c;->f()Landroid/graphics/Path;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    iget-object v1, v1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-virtual {v2, v1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    new-instance v1, Landroid/graphics/PathMeasure;

    .line 72
    .line 73
    invoke-direct {v1, v2, v0}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p1, Ll3/d$Y;->p:Ll3/d$o;

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {v0, p0, v1}, Ll3/d$o;->e(Ll3/e;F)F

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    const/4 v0, 0x0

    .line 91
    :goto_0
    invoke-virtual {p0}, Ll3/e;->W()Ll3/d$D$e;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    sget-object v4, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 96
    .line 97
    if-eq v1, v4, :cond_6

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Ll3/e;->v(Ll3/d$X;)F

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    sget-object v5, Ll3/d$D$e;->b:Ll3/d$D$e;

    .line 104
    .line 105
    if-ne v1, v5, :cond_5

    .line 106
    .line 107
    const/high16 v1, 0x40000000    # 2.0f

    .line 108
    .line 109
    div-float/2addr v4, v1

    .line 110
    :cond_5
    sub-float/2addr v0, v4

    .line 111
    :cond_6
    invoke-virtual {p1}, Ll3/d$Y;->e()Ll3/d$a0;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Ll3/d$J;

    .line 116
    .line 117
    invoke-virtual {p0, v1}, Ll3/e;->z(Ll3/d$J;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    new-instance v4, Ll3/e$d;

    .line 125
    .line 126
    invoke-direct {v4, p0, v2, v0, v3}, Ll3/e$d;-><init>(Ll3/e;Landroid/graphics/Path;FF)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p1, v4}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 130
    .line 131
    .line 132
    if-eqz v1, :cond_7

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    return-void
.end method

.method public final Q(Ll3/d$L;Ll3/d$L;)V
    .locals 1

    .line 1
    iget-object v0, p1, Ll3/d$L;->m:Ll3/d$o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p2, Ll3/d$L;->m:Ll3/d$o;

    .line 6
    .line 7
    iput-object v0, p1, Ll3/d$L;->m:Ll3/d$o;

    .line 8
    .line 9
    :cond_0
    iget-object v0, p1, Ll3/d$L;->n:Ll3/d$o;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p2, Ll3/d$L;->n:Ll3/d$o;

    .line 14
    .line 15
    iput-object v0, p1, Ll3/d$L;->n:Ll3/d$o;

    .line 16
    .line 17
    :cond_1
    iget-object v0, p1, Ll3/d$L;->o:Ll3/d$o;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p2, Ll3/d$L;->o:Ll3/d$o;

    .line 22
    .line 23
    iput-object v0, p1, Ll3/d$L;->o:Ll3/d$o;

    .line 24
    .line 25
    :cond_2
    iget-object v0, p1, Ll3/d$L;->p:Ll3/d$o;

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    iget-object p2, p2, Ll3/d$L;->p:Ll3/d$o;

    .line 30
    .line 31
    iput-object p2, p1, Ll3/d$L;->p:Ll3/d$o;

    .line 32
    .line 33
    :cond_3
    return-void
.end method

.method public final Q0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v1, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v1, v1, Ll3/d$D;->L:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-boolean v0, v0, Ll3/e$g;->i:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, "Masks are not supported when using getPicture()"

    .line 15
    .line 16
    new-array v1, v2, [Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {v0, v1}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 22
    .line 23
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 24
    .line 25
    iget-object v0, v0, Ll3/d$D;->m:Ljava/lang/Float;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    cmpg-float v0, v0, v1

    .line 34
    .line 35
    if-ltz v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 38
    .line 39
    iget-object v1, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 40
    .line 41
    iget-object v1, v1, Ll3/d$D;->L:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-boolean v0, v0, Ll3/e$g;->i:Z

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    :cond_1
    return v2

    .line 50
    :cond_2
    const/4 v0, 0x1

    .line 51
    return v0
.end method

.method public final R(Ll3/d$P;Ll3/d$P;)V
    .locals 1

    .line 1
    iget-object v0, p1, Ll3/d$P;->m:Ll3/d$o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p2, Ll3/d$P;->m:Ll3/d$o;

    .line 6
    .line 7
    iput-object v0, p1, Ll3/d$P;->m:Ll3/d$o;

    .line 8
    .line 9
    :cond_0
    iget-object v0, p1, Ll3/d$P;->n:Ll3/d$o;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p2, Ll3/d$P;->n:Ll3/d$o;

    .line 14
    .line 15
    iput-object v0, p1, Ll3/d$P;->n:Ll3/d$o;

    .line 16
    .line 17
    :cond_1
    iget-object v0, p1, Ll3/d$P;->o:Ll3/d$o;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p2, Ll3/d$P;->o:Ll3/d$o;

    .line 22
    .line 23
    iput-object v0, p1, Ll3/d$P;->o:Ll3/d$o;

    .line 24
    .line 25
    :cond_2
    iget-object v0, p1, Ll3/d$P;->p:Ll3/d$o;

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    iget-object v0, p2, Ll3/d$P;->p:Ll3/d$o;

    .line 30
    .line 31
    iput-object v0, p1, Ll3/d$P;->p:Ll3/d$o;

    .line 32
    .line 33
    :cond_3
    iget-object v0, p1, Ll3/d$P;->q:Ll3/d$o;

    .line 34
    .line 35
    if-nez v0, :cond_4

    .line 36
    .line 37
    iget-object p2, p2, Ll3/d$P;->q:Ll3/d$o;

    .line 38
    .line 39
    iput-object p2, p1, Ll3/d$P;->q:Ll3/d$o;

    .line 40
    .line 41
    :cond_4
    return-void
.end method

.method public final R0()V
    .locals 2

    .line 1
    new-instance v0, Ll3/e$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/e$g;-><init>(Ll3/e;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 7
    .line 8
    new-instance v0, Ljava/util/Stack;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 14
    .line 15
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 16
    .line 17
    invoke-static {}, Ll3/d$D;->a()Ll3/d$D;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v0, v1}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 25
    .line 26
    iget-object v1, p0, Ll3/e;->b:Ll3/d$a;

    .line 27
    .line 28
    iput-object v1, v0, Ll3/e$g;->f:Ll3/d$a;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    iput-boolean v1, v0, Ll3/e$g;->h:Z

    .line 32
    .line 33
    iget-boolean v1, p0, Ll3/e;->d:Z

    .line 34
    .line 35
    iput-boolean v1, v0, Ll3/e$g;->i:Z

    .line 36
    .line 37
    iget-object v1, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 38
    .line 39
    invoke-virtual {v0}, Ll3/e$g;->clone()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ll3/e$g;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljava/util/Stack;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Ll3/e;->j:Ljava/util/Stack;

    .line 54
    .line 55
    new-instance v0, Ljava/util/Stack;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Ll3/e;->k:Ljava/util/Stack;

    .line 61
    .line 62
    new-instance v0, Ljava/util/Stack;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Ll3/e;->i:Ljava/util/Stack;

    .line 68
    .line 69
    new-instance v0, Ljava/util/Stack;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Ll3/e;->h:Ljava/util/Stack;

    .line 75
    .line 76
    return-void
.end method

.method public final S(Ll3/d$x;Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p1, Ll3/d$M;->a:Ll3/d;

    .line 4
    .line 5
    invoke-virtual {v2, p2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    const-string p1, "Pattern reference \'%s\' not found"

    .line 12
    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    .line 14
    .line 15
    aput-object p2, v0, v1

    .line 16
    .line 17
    invoke-static {p1, v0}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    instance-of v3, v2, Ll3/d$x;

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    new-array p1, v1, [Ljava/lang/Object;

    .line 26
    .line 27
    const-string p2, "Pattern href attributes must point to other pattern elements"

    .line 28
    .line 29
    invoke-static {p2, p1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    if-ne v2, p1, :cond_2

    .line 34
    .line 35
    const-string p1, "Circular reference in pattern href attribute \'%s\'"

    .line 36
    .line 37
    new-array v0, v0, [Ljava/lang/Object;

    .line 38
    .line 39
    aput-object p2, v0, v1

    .line 40
    .line 41
    invoke-static {p1, v0}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    check-cast v2, Ll3/d$x;

    .line 46
    .line 47
    iget-object p2, p1, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 48
    .line 49
    if-nez p2, :cond_3

    .line 50
    .line 51
    iget-object p2, v2, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 52
    .line 53
    iput-object p2, p1, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 54
    .line 55
    :cond_3
    iget-object p2, p1, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 56
    .line 57
    if-nez p2, :cond_4

    .line 58
    .line 59
    iget-object p2, v2, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 60
    .line 61
    iput-object p2, p1, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 62
    .line 63
    :cond_4
    iget-object p2, p1, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 64
    .line 65
    if-nez p2, :cond_5

    .line 66
    .line 67
    iget-object p2, v2, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 68
    .line 69
    iput-object p2, p1, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 70
    .line 71
    :cond_5
    iget-object p2, p1, Ll3/d$x;->t:Ll3/d$o;

    .line 72
    .line 73
    if-nez p2, :cond_6

    .line 74
    .line 75
    iget-object p2, v2, Ll3/d$x;->t:Ll3/d$o;

    .line 76
    .line 77
    iput-object p2, p1, Ll3/d$x;->t:Ll3/d$o;

    .line 78
    .line 79
    :cond_6
    iget-object p2, p1, Ll3/d$x;->u:Ll3/d$o;

    .line 80
    .line 81
    if-nez p2, :cond_7

    .line 82
    .line 83
    iget-object p2, v2, Ll3/d$x;->u:Ll3/d$o;

    .line 84
    .line 85
    iput-object p2, p1, Ll3/d$x;->u:Ll3/d$o;

    .line 86
    .line 87
    :cond_7
    iget-object p2, p1, Ll3/d$x;->v:Ll3/d$o;

    .line 88
    .line 89
    if-nez p2, :cond_8

    .line 90
    .line 91
    iget-object p2, v2, Ll3/d$x;->v:Ll3/d$o;

    .line 92
    .line 93
    iput-object p2, p1, Ll3/d$x;->v:Ll3/d$o;

    .line 94
    .line 95
    :cond_8
    iget-object p2, p1, Ll3/d$x;->w:Ll3/d$o;

    .line 96
    .line 97
    if-nez p2, :cond_9

    .line 98
    .line 99
    iget-object p2, v2, Ll3/d$x;->w:Ll3/d$o;

    .line 100
    .line 101
    iput-object p2, p1, Ll3/d$x;->w:Ll3/d$o;

    .line 102
    .line 103
    :cond_9
    iget-object p2, p1, Ll3/d$G;->i:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-eqz p2, :cond_a

    .line 110
    .line 111
    iget-object p2, v2, Ll3/d$G;->i:Ljava/util/List;

    .line 112
    .line 113
    iput-object p2, p1, Ll3/d$G;->i:Ljava/util/List;

    .line 114
    .line 115
    :cond_a
    iget-object p2, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 116
    .line 117
    if-nez p2, :cond_b

    .line 118
    .line 119
    iget-object p2, v2, Ll3/d$Q;->p:Ll3/d$a;

    .line 120
    .line 121
    iput-object p2, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 122
    .line 123
    :cond_b
    iget-object p2, p1, Ll3/d$O;->o:Ll3/c;

    .line 124
    .line 125
    if-nez p2, :cond_c

    .line 126
    .line 127
    iget-object p2, v2, Ll3/d$O;->o:Ll3/c;

    .line 128
    .line 129
    iput-object p2, p1, Ll3/d$O;->o:Ll3/c;

    .line 130
    .line 131
    :cond_c
    iget-object p2, v2, Ll3/d$x;->x:Ljava/lang/String;

    .line 132
    .line 133
    if-eqz p2, :cond_d

    .line 134
    .line 135
    invoke-virtual {p0, p1, p2}, Ll3/e;->S(Ll3/d$x;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :cond_d
    return-void
.end method

.method public final S0(FFFF)V
    .locals 1

    .line 1
    add-float/2addr p3, p1

    .line 2
    add-float/2addr p4, p2

    .line 3
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 6
    .line 7
    iget-object v0, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Ll3/d$b;->d:Ll3/d$o;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-float/2addr p1, v0

    .line 18
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 19
    .line 20
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 21
    .line 22
    iget-object v0, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 23
    .line 24
    iget-object v0, v0, Ll3/d$b;->a:Ll3/d$o;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    add-float/2addr p2, v0

    .line 31
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 32
    .line 33
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 34
    .line 35
    iget-object v0, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 36
    .line 37
    iget-object v0, v0, Ll3/d$b;->b:Ll3/d$o;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    sub-float/2addr p3, v0

    .line 44
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 45
    .line 46
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 47
    .line 48
    iget-object v0, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 49
    .line 50
    iget-object v0, v0, Ll3/d$b;->c:Ll3/d$o;

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    sub-float/2addr p4, v0

    .line 57
    :cond_0
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 58
    .line 59
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final T(Ll3/d$J;Landroid/graphics/Path;Ll3/d$x;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v5, v2, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 8
    .line 9
    if-eqz v5, :cond_0

    .line 10
    .line 11
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-eqz v5, :cond_0

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v5, 0x0

    .line 20
    :goto_0
    iget-object v8, v2, Ll3/d$x;->x:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v8, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v2, v8}, Ll3/e;->S(Ll3/d$x;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    const/4 v8, 0x0

    .line 28
    if-eqz v5, :cond_6

    .line 29
    .line 30
    iget-object v5, v2, Ll3/d$x;->t:Ll3/d$o;

    .line 31
    .line 32
    if-eqz v5, :cond_2

    .line 33
    .line 34
    invoke-virtual {v5, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v5, 0x0

    .line 40
    :goto_1
    iget-object v9, v2, Ll3/d$x;->u:Ll3/d$o;

    .line 41
    .line 42
    if-eqz v9, :cond_3

    .line 43
    .line 44
    invoke-virtual {v9, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    const/4 v9, 0x0

    .line 50
    :goto_2
    iget-object v10, v2, Ll3/d$x;->v:Ll3/d$o;

    .line 51
    .line 52
    if-eqz v10, :cond_4

    .line 53
    .line 54
    invoke-virtual {v10, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/4 v10, 0x0

    .line 60
    :goto_3
    iget-object v11, v2, Ll3/d$x;->w:Ll3/d$o;

    .line 61
    .line 62
    if-eqz v11, :cond_5

    .line 63
    .line 64
    invoke-virtual {v11, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    goto :goto_8

    .line 69
    :cond_5
    const/4 v11, 0x0

    .line 70
    goto :goto_8

    .line 71
    :cond_6
    iget-object v5, v2, Ll3/d$x;->t:Ll3/d$o;

    .line 72
    .line 73
    const/high16 v9, 0x3f800000    # 1.0f

    .line 74
    .line 75
    if-eqz v5, :cond_7

    .line 76
    .line 77
    invoke-virtual {v5, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    goto :goto_4

    .line 82
    :cond_7
    const/4 v5, 0x0

    .line 83
    :goto_4
    iget-object v10, v2, Ll3/d$x;->u:Ll3/d$o;

    .line 84
    .line 85
    if-eqz v10, :cond_8

    .line 86
    .line 87
    invoke-virtual {v10, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    goto :goto_5

    .line 92
    :cond_8
    const/4 v10, 0x0

    .line 93
    :goto_5
    iget-object v11, v2, Ll3/d$x;->v:Ll3/d$o;

    .line 94
    .line 95
    if-eqz v11, :cond_9

    .line 96
    .line 97
    invoke-virtual {v11, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    goto :goto_6

    .line 102
    :cond_9
    const/4 v11, 0x0

    .line 103
    :goto_6
    iget-object v12, v2, Ll3/d$x;->w:Ll3/d$o;

    .line 104
    .line 105
    if-eqz v12, :cond_a

    .line 106
    .line 107
    invoke-virtual {v12, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    goto :goto_7

    .line 112
    :cond_a
    const/4 v9, 0x0

    .line 113
    :goto_7
    iget-object v12, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 114
    .line 115
    iget v13, v12, Ll3/d$a;->a:F

    .line 116
    .line 117
    iget v14, v12, Ll3/d$a;->c:F

    .line 118
    .line 119
    mul-float v5, v5, v14

    .line 120
    .line 121
    add-float/2addr v5, v13

    .line 122
    iget v13, v12, Ll3/d$a;->b:F

    .line 123
    .line 124
    iget v12, v12, Ll3/d$a;->d:F

    .line 125
    .line 126
    mul-float v10, v10, v12

    .line 127
    .line 128
    add-float/2addr v10, v13

    .line 129
    mul-float v11, v11, v14

    .line 130
    .line 131
    mul-float v9, v9, v12

    .line 132
    .line 133
    move/from16 v18, v11

    .line 134
    .line 135
    move v11, v9

    .line 136
    move v9, v10

    .line 137
    move/from16 v10, v18

    .line 138
    .line 139
    :goto_8
    cmpl-float v12, v10, v8

    .line 140
    .line 141
    if-eqz v12, :cond_1b

    .line 142
    .line 143
    cmpl-float v12, v11, v8

    .line 144
    .line 145
    if-nez v12, :cond_b

    .line 146
    .line 147
    goto/16 :goto_11

    .line 148
    .line 149
    :cond_b
    iget-object v12, v2, Ll3/d$O;->o:Ll3/c;

    .line 150
    .line 151
    if-eqz v12, :cond_c

    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_c
    sget-object v12, Ll3/c;->e:Ll3/c;

    .line 155
    .line 156
    :goto_9
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 157
    .line 158
    .line 159
    iget-object v13, v0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 160
    .line 161
    move-object/from16 v14, p2

    .line 162
    .line 163
    invoke-virtual {v13, v14}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 164
    .line 165
    .line 166
    new-instance v13, Ll3/e$g;

    .line 167
    .line 168
    invoke-direct {v13, v0}, Ll3/e$g;-><init>(Ll3/e;)V

    .line 169
    .line 170
    .line 171
    invoke-static {}, Ll3/d$D;->a()Ll3/d$D;

    .line 172
    .line 173
    .line 174
    move-result-object v14

    .line 175
    invoke-virtual {v0, v13, v14}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 176
    .line 177
    .line 178
    iget-object v14, v13, Ll3/e$g;->a:Ll3/d$D;

    .line 179
    .line 180
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 181
    .line 182
    iput-object v15, v14, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-virtual {v0, v2, v13}, Ll3/e;->V(Ll3/d$M;Ll3/e$g;)Ll3/e$g;

    .line 185
    .line 186
    .line 187
    move-result-object v13

    .line 188
    iput-object v13, v0, Ll3/e;->f:Ll3/e$g;

    .line 189
    .line 190
    iget-object v13, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 191
    .line 192
    iget-object v14, v2, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 193
    .line 194
    if-eqz v14, :cond_12

    .line 195
    .line 196
    iget-object v15, v0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 197
    .line 198
    invoke-virtual {v15, v14}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 199
    .line 200
    .line 201
    new-instance v14, Landroid/graphics/Matrix;

    .line 202
    .line 203
    invoke-direct {v14}, Landroid/graphics/Matrix;-><init>()V

    .line 204
    .line 205
    .line 206
    iget-object v15, v2, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 207
    .line 208
    invoke-virtual {v15, v14}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 209
    .line 210
    .line 211
    move-result v15

    .line 212
    if-eqz v15, :cond_12

    .line 213
    .line 214
    iget-object v13, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 215
    .line 216
    iget v15, v13, Ll3/d$a;->a:F

    .line 217
    .line 218
    iget v8, v13, Ll3/d$a;->b:F

    .line 219
    .line 220
    invoke-virtual {v13}, Ll3/d$a;->b()F

    .line 221
    .line 222
    .line 223
    move-result v13

    .line 224
    iget-object v3, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 225
    .line 226
    iget v4, v3, Ll3/d$a;->b:F

    .line 227
    .line 228
    invoke-virtual {v3}, Ll3/d$a;->b()F

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    iget-object v7, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 233
    .line 234
    invoke-virtual {v7}, Ll3/d$a;->c()F

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    iget-object v6, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 239
    .line 240
    iget v1, v6, Ll3/d$a;->a:F

    .line 241
    .line 242
    invoke-virtual {v6}, Ll3/d$a;->c()F

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    move-object/from16 v17, v12

    .line 247
    .line 248
    const/16 v12, 0x8

    .line 249
    .line 250
    new-array v12, v12, [F

    .line 251
    .line 252
    const/16 v16, 0x0

    .line 253
    .line 254
    aput v15, v12, v16

    .line 255
    .line 256
    const/4 v15, 0x1

    .line 257
    aput v8, v12, v15

    .line 258
    .line 259
    const/4 v8, 0x2

    .line 260
    aput v13, v12, v8

    .line 261
    .line 262
    const/4 v8, 0x3

    .line 263
    aput v4, v12, v8

    .line 264
    .line 265
    const/4 v4, 0x4

    .line 266
    aput v3, v12, v4

    .line 267
    .line 268
    const/4 v3, 0x5

    .line 269
    aput v7, v12, v3

    .line 270
    .line 271
    const/4 v3, 0x6

    .line 272
    aput v1, v12, v3

    .line 273
    .line 274
    const/4 v1, 0x7

    .line 275
    aput v6, v12, v1

    .line 276
    .line 277
    invoke-virtual {v14, v12}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 278
    .line 279
    .line 280
    new-instance v1, Landroid/graphics/RectF;

    .line 281
    .line 282
    const/16 v16, 0x0

    .line 283
    .line 284
    aget v4, v12, v16

    .line 285
    .line 286
    const/4 v6, 0x1

    .line 287
    aget v7, v12, v6

    .line 288
    .line 289
    invoke-direct {v1, v4, v7, v4, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 290
    .line 291
    .line 292
    const/4 v8, 0x2

    .line 293
    :goto_a
    if-le v8, v3, :cond_d

    .line 294
    .line 295
    new-instance v13, Ll3/d$a;

    .line 296
    .line 297
    iget v3, v1, Landroid/graphics/RectF;->left:F

    .line 298
    .line 299
    iget v4, v1, Landroid/graphics/RectF;->top:F

    .line 300
    .line 301
    iget v6, v1, Landroid/graphics/RectF;->right:F

    .line 302
    .line 303
    sub-float/2addr v6, v3

    .line 304
    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    .line 305
    .line 306
    sub-float/2addr v1, v4

    .line 307
    invoke-direct {v13, v3, v4, v6, v1}, Ll3/d$a;-><init>(FFFF)V

    .line 308
    .line 309
    .line 310
    const/4 v4, 0x1

    .line 311
    goto :goto_b

    .line 312
    :cond_d
    aget v4, v12, v8

    .line 313
    .line 314
    iget v6, v1, Landroid/graphics/RectF;->left:F

    .line 315
    .line 316
    cmpg-float v6, v4, v6

    .line 317
    .line 318
    if-gez v6, :cond_e

    .line 319
    .line 320
    iput v4, v1, Landroid/graphics/RectF;->left:F

    .line 321
    .line 322
    :cond_e
    iget v6, v1, Landroid/graphics/RectF;->right:F

    .line 323
    .line 324
    cmpl-float v6, v4, v6

    .line 325
    .line 326
    if-lez v6, :cond_f

    .line 327
    .line 328
    iput v4, v1, Landroid/graphics/RectF;->right:F

    .line 329
    .line 330
    :cond_f
    const/4 v4, 0x1

    .line 331
    add-int/lit8 v7, v8, 0x1

    .line 332
    .line 333
    aget v6, v12, v7

    .line 334
    .line 335
    iget v7, v1, Landroid/graphics/RectF;->top:F

    .line 336
    .line 337
    cmpg-float v7, v6, v7

    .line 338
    .line 339
    if-gez v7, :cond_10

    .line 340
    .line 341
    iput v6, v1, Landroid/graphics/RectF;->top:F

    .line 342
    .line 343
    :cond_10
    iget v7, v1, Landroid/graphics/RectF;->bottom:F

    .line 344
    .line 345
    cmpl-float v7, v6, v7

    .line 346
    .line 347
    if-lez v7, :cond_11

    .line 348
    .line 349
    iput v6, v1, Landroid/graphics/RectF;->bottom:F

    .line 350
    .line 351
    :cond_11
    const/4 v6, 0x2

    .line 352
    add-int/2addr v8, v6

    .line 353
    goto :goto_a

    .line 354
    :cond_12
    move-object/from16 v17, v12

    .line 355
    .line 356
    const/4 v4, 0x1

    .line 357
    const/16 v16, 0x0

    .line 358
    .line 359
    :goto_b
    iget v1, v13, Ll3/d$a;->a:F

    .line 360
    .line 361
    sub-float/2addr v1, v5

    .line 362
    div-float/2addr v1, v10

    .line 363
    float-to-double v6, v1

    .line 364
    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    .line 365
    .line 366
    .line 367
    move-result-wide v6

    .line 368
    double-to-float v1, v6

    .line 369
    mul-float v1, v1, v10

    .line 370
    .line 371
    add-float/2addr v5, v1

    .line 372
    iget v1, v13, Ll3/d$a;->b:F

    .line 373
    .line 374
    sub-float/2addr v1, v9

    .line 375
    div-float/2addr v1, v11

    .line 376
    float-to-double v6, v1

    .line 377
    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    .line 378
    .line 379
    .line 380
    move-result-wide v6

    .line 381
    double-to-float v1, v6

    .line 382
    mul-float v1, v1, v11

    .line 383
    .line 384
    add-float/2addr v9, v1

    .line 385
    invoke-virtual {v13}, Ll3/d$a;->b()F

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual {v13}, Ll3/d$a;->c()F

    .line 390
    .line 391
    .line 392
    move-result v3

    .line 393
    new-instance v6, Ll3/d$a;

    .line 394
    .line 395
    const/4 v7, 0x0

    .line 396
    invoke-direct {v6, v7, v7, v10, v11}, Ll3/d$a;-><init>(FFFF)V

    .line 397
    .line 398
    .line 399
    :goto_c
    cmpg-float v7, v9, v3

    .line 400
    .line 401
    if-ltz v7, :cond_13

    .line 402
    .line 403
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 404
    .line 405
    .line 406
    return-void

    .line 407
    :cond_13
    move v7, v5

    .line 408
    :goto_d
    cmpg-float v8, v7, v1

    .line 409
    .line 410
    if-ltz v8, :cond_14

    .line 411
    .line 412
    add-float/2addr v9, v11

    .line 413
    goto :goto_c

    .line 414
    :cond_14
    iput v7, v6, Ll3/d$a;->a:F

    .line 415
    .line 416
    iput v9, v6, Ll3/d$a;->b:F

    .line 417
    .line 418
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 419
    .line 420
    .line 421
    iget-object v8, v0, Ll3/e;->f:Ll3/e$g;

    .line 422
    .line 423
    iget-object v8, v8, Ll3/e$g;->a:Ll3/d$D;

    .line 424
    .line 425
    iget-object v8, v8, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 426
    .line 427
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 428
    .line 429
    .line 430
    move-result v8

    .line 431
    if-nez v8, :cond_15

    .line 432
    .line 433
    iget v8, v6, Ll3/d$a;->a:F

    .line 434
    .line 435
    iget v12, v6, Ll3/d$a;->b:F

    .line 436
    .line 437
    iget v13, v6, Ll3/d$a;->c:F

    .line 438
    .line 439
    iget v14, v6, Ll3/d$a;->d:F

    .line 440
    .line 441
    invoke-virtual {v0, v8, v12, v13, v14}, Ll3/e;->S0(FFFF)V

    .line 442
    .line 443
    .line 444
    :cond_15
    iget-object v8, v2, Ll3/d$Q;->p:Ll3/d$a;

    .line 445
    .line 446
    if-eqz v8, :cond_17

    .line 447
    .line 448
    iget-object v12, v0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 449
    .line 450
    move-object/from16 v13, v17

    .line 451
    .line 452
    invoke-virtual {v0, v6, v8, v13}, Ll3/e;->w(Ll3/d$a;Ll3/d$a;Ll3/c;)Landroid/graphics/Matrix;

    .line 453
    .line 454
    .line 455
    move-result-object v8

    .line 456
    invoke-virtual {v12, v8}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 457
    .line 458
    .line 459
    :cond_16
    move-object/from16 v12, p1

    .line 460
    .line 461
    goto :goto_f

    .line 462
    :cond_17
    move-object/from16 v13, v17

    .line 463
    .line 464
    iget-object v8, v2, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 465
    .line 466
    if-eqz v8, :cond_18

    .line 467
    .line 468
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 469
    .line 470
    .line 471
    move-result v8

    .line 472
    if-nez v8, :cond_18

    .line 473
    .line 474
    const/4 v8, 0x0

    .line 475
    goto :goto_e

    .line 476
    :cond_18
    const/4 v8, 0x1

    .line 477
    :goto_e
    iget-object v12, v0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 478
    .line 479
    invoke-virtual {v12, v7, v9}, Landroid/graphics/Canvas;->translate(FF)V

    .line 480
    .line 481
    .line 482
    if-nez v8, :cond_16

    .line 483
    .line 484
    iget-object v8, v0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 485
    .line 486
    move-object/from16 v12, p1

    .line 487
    .line 488
    iget-object v14, v12, Ll3/d$J;->h:Ll3/d$a;

    .line 489
    .line 490
    iget v15, v14, Ll3/d$a;->c:F

    .line 491
    .line 492
    iget v14, v14, Ll3/d$a;->d:F

    .line 493
    .line 494
    invoke-virtual {v8, v15, v14}, Landroid/graphics/Canvas;->scale(FF)V

    .line 495
    .line 496
    .line 497
    :goto_f
    invoke-virtual/range {p0 .. p0}, Ll3/e;->r0()Z

    .line 498
    .line 499
    .line 500
    move-result v8

    .line 501
    iget-object v14, v2, Ll3/d$G;->i:Ljava/util/List;

    .line 502
    .line 503
    invoke-interface {v14}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 504
    .line 505
    .line 506
    move-result-object v14

    .line 507
    :goto_10
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 508
    .line 509
    .line 510
    move-result v15

    .line 511
    if-nez v15, :cond_1a

    .line 512
    .line 513
    if-eqz v8, :cond_19

    .line 514
    .line 515
    invoke-virtual {v0, v2}, Ll3/e;->o0(Ll3/d$J;)V

    .line 516
    .line 517
    .line 518
    :cond_19
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 519
    .line 520
    .line 521
    add-float/2addr v7, v10

    .line 522
    move-object/from16 v17, v13

    .line 523
    .line 524
    goto :goto_d

    .line 525
    :cond_1a
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v15

    .line 529
    check-cast v15, Ll3/d$M;

    .line 530
    .line 531
    invoke-virtual {v0, v15}, Ll3/e;->E0(Ll3/d$M;)V

    .line 532
    .line 533
    .line 534
    goto :goto_10

    .line 535
    :cond_1b
    :goto_11
    return-void
.end method

.method public final T0(Ll3/e$g;ZLl3/d$N;)V
    .locals 2

    .line 1
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->d:Ljava/lang/Float;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, v0, Ll3/d$D;->f:Ljava/lang/Float;

    .line 9
    .line 10
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    instance-of v1, p3, Ll3/d$e;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    check-cast p3, Ll3/d$e;

    .line 19
    .line 20
    iget p3, p3, Ll3/d$e;->a:I

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    instance-of p3, p3, Ll3/d$f;

    .line 24
    .line 25
    if-eqz p3, :cond_3

    .line 26
    .line 27
    iget-object p3, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 28
    .line 29
    iget-object p3, p3, Ll3/d$D;->n:Ll3/d$e;

    .line 30
    .line 31
    iget p3, p3, Ll3/d$e;->a:I

    .line 32
    .line 33
    :goto_1
    invoke-virtual {p0, v0}, Ll3/e;->D(F)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    shl-int/lit8 v0, v0, 0x18

    .line 38
    .line 39
    or-int/2addr p3, v0

    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    iget-object p1, p1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    iget-object p1, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 49
    .line 50
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 51
    .line 52
    .line 53
    :cond_3
    :goto_2
    return-void
.end method

.method public final U(Ll3/d$M;)Ll3/e$g;
    .locals 2

    .line 1
    new-instance v0, Ll3/e$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/e$g;-><init>(Ll3/e;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ll3/d$D;->a()Ll3/d$D;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p0, v0, v1}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Ll3/e;->V(Ll3/d$M;Ll3/e$g;)Ll3/e$g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final U0(ZLl3/d$B;)V
    .locals 9

    .line 1
    const-wide v0, 0x180000000L

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-wide v2, 0x100000000L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    const-wide v6, 0x80000000L

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iget-object v8, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 21
    .line 22
    invoke-virtual {p0, v8, v6, v7}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    if-eqz v6, :cond_1

    .line 27
    .line 28
    iget-object v6, p0, Ll3/e;->f:Ll3/e$g;

    .line 29
    .line 30
    iget-object v7, v6, Ll3/e$g;->a:Ll3/d$D;

    .line 31
    .line 32
    iget-object v8, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 33
    .line 34
    iget-object v8, v8, Ll3/d$D;->M:Ll3/d$N;

    .line 35
    .line 36
    iput-object v8, v7, Ll3/d$D;->b:Ll3/d$N;

    .line 37
    .line 38
    if-eqz v8, :cond_0

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    :cond_0
    iput-boolean v4, v6, Ll3/e$g;->b:Z

    .line 42
    .line 43
    :cond_1
    iget-object v4, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 44
    .line 45
    invoke-virtual {p0, v4, v2, v3}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 52
    .line 53
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 54
    .line 55
    iget-object v3, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 56
    .line 57
    iget-object v3, v3, Ll3/d$D;->O:Ljava/lang/Float;

    .line 58
    .line 59
    iput-object v3, v2, Ll3/d$D;->d:Ljava/lang/Float;

    .line 60
    .line 61
    :cond_2
    iget-object p2, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 62
    .line 63
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_7

    .line 68
    .line 69
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 70
    .line 71
    iget-object v0, p2, Ll3/e$g;->a:Ll3/d$D;

    .line 72
    .line 73
    iget-object v0, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 74
    .line 75
    invoke-virtual {p0, p2, p1, v0}, Ll3/e;->T0(Ll3/e$g;ZLl3/d$N;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    iget-object v8, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 80
    .line 81
    invoke-virtual {p0, v8, v6, v7}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_5

    .line 86
    .line 87
    iget-object v6, p0, Ll3/e;->f:Ll3/e$g;

    .line 88
    .line 89
    iget-object v7, v6, Ll3/e$g;->a:Ll3/d$D;

    .line 90
    .line 91
    iget-object v8, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 92
    .line 93
    iget-object v8, v8, Ll3/d$D;->M:Ll3/d$N;

    .line 94
    .line 95
    iput-object v8, v7, Ll3/d$D;->e:Ll3/d$N;

    .line 96
    .line 97
    if-eqz v8, :cond_4

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    :cond_4
    iput-boolean v4, v6, Ll3/e$g;->c:Z

    .line 101
    .line 102
    :cond_5
    iget-object v4, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 103
    .line 104
    invoke-virtual {p0, v4, v2, v3}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_6

    .line 109
    .line 110
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 111
    .line 112
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 113
    .line 114
    iget-object v3, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 115
    .line 116
    iget-object v3, v3, Ll3/d$D;->O:Ljava/lang/Float;

    .line 117
    .line 118
    iput-object v3, v2, Ll3/d$D;->f:Ljava/lang/Float;

    .line 119
    .line 120
    :cond_6
    iget-object p2, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 121
    .line 122
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-eqz p2, :cond_7

    .line 127
    .line 128
    iget-object p2, p0, Ll3/e;->f:Ll3/e$g;

    .line 129
    .line 130
    iget-object v0, p2, Ll3/e$g;->a:Ll3/d$D;

    .line 131
    .line 132
    iget-object v0, v0, Ll3/d$D;->e:Ll3/d$N;

    .line 133
    .line 134
    invoke-virtual {p0, p2, p1, v0}, Ll3/e;->T0(Ll3/e$g;ZLl3/d$N;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_0
    return-void
.end method

.method public final V(Ll3/d$M;Ll3/e$g;)Ll3/e$g;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    instance-of v1, p1, Ll3/d$K;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move-object v2, p1

    .line 12
    check-cast v2, Ll3/d$K;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p1, Ll3/d$M;->b:Ll3/d$I;

    .line 18
    .line 19
    if-nez p1, :cond_3

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Ll3/e;->e:Ll3/d;

    .line 32
    .line 33
    invoke-virtual {p1}, Ll3/d;->x()Ll3/d$E;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p1, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 38
    .line 39
    iput-object p1, p2, Ll3/e$g;->g:Ll3/d$a;

    .line 40
    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    iget-object p1, p0, Ll3/e;->b:Ll3/d$a;

    .line 44
    .line 45
    iput-object p1, p2, Ll3/e$g;->g:Ll3/d$a;

    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, Ll3/e;->b:Ll3/d$a;

    .line 48
    .line 49
    iput-object p1, p2, Ll3/e$g;->f:Ll3/d$a;

    .line 50
    .line 51
    iget-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 52
    .line 53
    iget-boolean p1, p1, Ll3/e$g;->i:Z

    .line 54
    .line 55
    iput-boolean p1, p2, Ll3/e$g;->i:Z

    .line 56
    .line 57
    return-object p2

    .line 58
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ll3/d$K;

    .line 63
    .line 64
    invoke-virtual {p0, p2, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    check-cast p1, Ll3/d$M;

    .line 69
    .line 70
    goto :goto_0
.end method

.method public final V0()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ll3/e$g;

    .line 13
    .line 14
    iput-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 15
    .line 16
    return-void
.end method

.method public final W()Ll3/d$D$e;
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v1, v0, Ll3/d$D;->t:Ll3/d$D$g;

    .line 6
    .line 7
    sget-object v2, Ll3/d$D$g;->a:Ll3/d$D$g;

    .line 8
    .line 9
    if-eq v1, v2, :cond_2

    .line 10
    .line 11
    iget-object v1, v0, Ll3/d$D;->u:Ll3/d$D$e;

    .line 12
    .line 13
    sget-object v2, Ll3/d$D$e;->b:Ll3/d$D$e;

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 19
    .line 20
    if-ne v1, v0, :cond_1

    .line 21
    .line 22
    sget-object v0, Ll3/d$D$e;->c:Ll3/d$D$e;

    .line 23
    .line 24
    :cond_1
    return-object v0

    .line 25
    :cond_2
    :goto_0
    iget-object v0, v0, Ll3/d$D;->u:Ll3/d$D$e;

    .line 26
    .line 27
    return-object v0
.end method

.method public final W0()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 7
    .line 8
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 14
    .line 15
    invoke-virtual {v0}, Ll3/e$g;->clone()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ll3/e$g;

    .line 20
    .line 21
    iput-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 22
    .line 23
    return-void
.end method

.method public final X()Landroid/graphics/Path$FillType;
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->K:Ll3/d$D$a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, Ll3/e;->b()[I

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 17
    .line 18
    iget-object v1, v1, Ll3/e$g;->a:Ll3/d$D;

    .line 19
    .line 20
    iget-object v1, v1, Ll3/d$D;->K:Ll3/d$D$a;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    aget v0, v0, v1

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    sget-object v0, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    sget-object v0, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 35
    .line 36
    return-object v0
.end method

.method public final X0(Ljava/lang/String;ZZ)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-boolean v0, v0, Ll3/e$g;->h:Z

    .line 4
    .line 5
    const-string v1, " "

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string p2, "[\\n\\t]"

    .line 10
    .line 11
    invoke-virtual {p1, p2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const-string v0, "\\n"

    .line 17
    .line 18
    const-string v2, ""

    .line 19
    .line 20
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "\\t"

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    const-string p2, "^\\s+"

    .line 33
    .line 34
    invoke-virtual {p1, p2, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :cond_1
    if-eqz p3, :cond_2

    .line 39
    .line 40
    const-string p2, "\\s+$"

    .line 41
    .line 42
    invoke-virtual {p1, p2, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_2
    const-string p2, "\\s{2,}"

    .line 47
    .line 48
    invoke-virtual {p1, p2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public Y()F
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/Paint;->getTextSize()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final Y0(Ll3/d$J;)V
    .locals 13

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p1, Ll3/d$M;->b:Ll3/d$I;

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v4, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 11
    .line 12
    if-nez v4, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    new-instance v4, Landroid/graphics/Matrix;

    .line 16
    .line 17
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v5, p0, Ll3/e;->i:Ljava/util/Stack;

    .line 21
    .line 22
    invoke-virtual {v5}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    check-cast v5, Landroid/graphics/Matrix;

    .line 27
    .line 28
    invoke-virtual {v5, v4}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_8

    .line 33
    .line 34
    iget-object v5, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 35
    .line 36
    iget v6, v5, Ll3/d$a;->a:F

    .line 37
    .line 38
    iget v7, v5, Ll3/d$a;->b:F

    .line 39
    .line 40
    invoke-virtual {v5}, Ll3/d$a;->b()F

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    iget-object v8, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 45
    .line 46
    iget v9, v8, Ll3/d$a;->b:F

    .line 47
    .line 48
    invoke-virtual {v8}, Ll3/d$a;->b()F

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    iget-object v10, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 53
    .line 54
    invoke-virtual {v10}, Ll3/d$a;->c()F

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    iget-object p1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 59
    .line 60
    iget v11, p1, Ll3/d$a;->a:F

    .line 61
    .line 62
    invoke-virtual {p1}, Ll3/d$a;->c()F

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const/16 v12, 0x8

    .line 67
    .line 68
    new-array v12, v12, [F

    .line 69
    .line 70
    aput v6, v12, v1

    .line 71
    .line 72
    aput v7, v12, v3

    .line 73
    .line 74
    aput v5, v12, v2

    .line 75
    .line 76
    const/4 v5, 0x3

    .line 77
    aput v9, v12, v5

    .line 78
    .line 79
    const/4 v5, 0x4

    .line 80
    aput v8, v12, v5

    .line 81
    .line 82
    const/4 v5, 0x5

    .line 83
    aput v10, v12, v5

    .line 84
    .line 85
    aput v11, v12, v0

    .line 86
    .line 87
    const/4 v5, 0x7

    .line 88
    aput p1, v12, v5

    .line 89
    .line 90
    iget-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getMatrix()Landroid/graphics/Matrix;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {v4, p1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v12}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 100
    .line 101
    .line 102
    new-instance p1, Landroid/graphics/RectF;

    .line 103
    .line 104
    aget v1, v12, v1

    .line 105
    .line 106
    aget v4, v12, v3

    .line 107
    .line 108
    invoke-direct {p1, v1, v4, v1, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 109
    .line 110
    .line 111
    const/4 v1, 0x2

    .line 112
    :goto_0
    if-le v1, v0, :cond_3

    .line 113
    .line 114
    iget-object v0, p0, Ll3/e;->h:Ljava/util/Stack;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Ll3/d$J;

    .line 121
    .line 122
    iget-object v1, v0, Ll3/d$J;->h:Ll3/d$a;

    .line 123
    .line 124
    if-nez v1, :cond_2

    .line 125
    .line 126
    iget v1, p1, Landroid/graphics/RectF;->left:F

    .line 127
    .line 128
    iget v2, p1, Landroid/graphics/RectF;->top:F

    .line 129
    .line 130
    iget v3, p1, Landroid/graphics/RectF;->right:F

    .line 131
    .line 132
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 133
    .line 134
    invoke-static {v1, v2, v3, p1}, Ll3/d$a;->a(FFFF)Ll3/d$a;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    iput-object p1, v0, Ll3/d$J;->h:Ll3/d$a;

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_2
    iget v0, p1, Landroid/graphics/RectF;->left:F

    .line 142
    .line 143
    iget v2, p1, Landroid/graphics/RectF;->top:F

    .line 144
    .line 145
    iget v3, p1, Landroid/graphics/RectF;->right:F

    .line 146
    .line 147
    iget p1, p1, Landroid/graphics/RectF;->bottom:F

    .line 148
    .line 149
    invoke-static {v0, v2, v3, p1}, Ll3/d$a;->a(FFFF)Ll3/d$a;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {v1, p1}, Ll3/d$a;->e(Ll3/d$a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_3
    aget v4, v12, v1

    .line 158
    .line 159
    iget v5, p1, Landroid/graphics/RectF;->left:F

    .line 160
    .line 161
    cmpg-float v5, v4, v5

    .line 162
    .line 163
    if-gez v5, :cond_4

    .line 164
    .line 165
    iput v4, p1, Landroid/graphics/RectF;->left:F

    .line 166
    .line 167
    :cond_4
    iget v5, p1, Landroid/graphics/RectF;->right:F

    .line 168
    .line 169
    cmpl-float v5, v4, v5

    .line 170
    .line 171
    if-lez v5, :cond_5

    .line 172
    .line 173
    iput v4, p1, Landroid/graphics/RectF;->right:F

    .line 174
    .line 175
    :cond_5
    add-int/lit8 v4, v1, 0x1

    .line 176
    .line 177
    aget v4, v12, v4

    .line 178
    .line 179
    iget v5, p1, Landroid/graphics/RectF;->top:F

    .line 180
    .line 181
    cmpg-float v5, v4, v5

    .line 182
    .line 183
    if-gez v5, :cond_6

    .line 184
    .line 185
    iput v4, p1, Landroid/graphics/RectF;->top:F

    .line 186
    .line 187
    :cond_6
    iget v5, p1, Landroid/graphics/RectF;->bottom:F

    .line 188
    .line 189
    cmpl-float v5, v4, v5

    .line 190
    .line 191
    if-lez v5, :cond_7

    .line 192
    .line 193
    iput v4, p1, Landroid/graphics/RectF;->bottom:F

    .line 194
    .line 195
    :cond_7
    add-int/2addr v1, v2

    .line 196
    goto :goto_0

    .line 197
    :cond_8
    :goto_1
    return-void
.end method

.method public Z()F
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/Paint;->getTextSize()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr v0, v1

    .line 12
    return v0
.end method

.method public final Z0(Ll3/e$g;Ll3/d$D;)V
    .locals 11

    .line 1
    const-wide/16 v0, 0x1000

    .line 2
    .line 3
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 10
    .line 11
    iget-object v1, p2, Ll3/d$D;->n:Ll3/d$e;

    .line 12
    .line 13
    iput-object v1, v0, Ll3/d$D;->n:Ll3/d$e;

    .line 14
    .line 15
    :cond_0
    const-wide/16 v0, 0x800

    .line 16
    .line 17
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 24
    .line 25
    iget-object v1, p2, Ll3/d$D;->m:Ljava/lang/Float;

    .line 26
    .line 27
    iput-object v1, v0, Ll3/d$D;->m:Ljava/lang/Float;

    .line 28
    .line 29
    :cond_1
    const-wide/16 v0, 0x1

    .line 30
    .line 31
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v1, 0x0

    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 40
    .line 41
    iget-object v3, p2, Ll3/d$D;->b:Ll3/d$N;

    .line 42
    .line 43
    iput-object v3, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 44
    .line 45
    iget-object v0, p2, Ll3/d$D;->b:Ll3/d$N;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 v0, 0x0

    .line 52
    :goto_0
    iput-boolean v0, p1, Ll3/e$g;->b:Z

    .line 53
    .line 54
    :cond_3
    const-wide/16 v3, 0x4

    .line 55
    .line 56
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 63
    .line 64
    iget-object v3, p2, Ll3/d$D;->d:Ljava/lang/Float;

    .line 65
    .line 66
    iput-object v3, v0, Ll3/d$D;->d:Ljava/lang/Float;

    .line 67
    .line 68
    :cond_4
    const-wide/16 v3, 0x1805

    .line 69
    .line 70
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 77
    .line 78
    iget-object v0, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 79
    .line 80
    invoke-virtual {p0, p1, v2, v0}, Ll3/e;->T0(Ll3/e$g;ZLl3/d$N;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    const-wide/16 v3, 0x2

    .line 84
    .line 85
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 92
    .line 93
    iget-object v3, p2, Ll3/d$D;->c:Ll3/d$D$a;

    .line 94
    .line 95
    iput-object v3, v0, Ll3/d$D;->c:Ll3/d$D$a;

    .line 96
    .line 97
    :cond_6
    const-wide/16 v3, 0x8

    .line 98
    .line 99
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_8

    .line 104
    .line 105
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 106
    .line 107
    iget-object v3, p2, Ll3/d$D;->e:Ll3/d$N;

    .line 108
    .line 109
    iput-object v3, v0, Ll3/d$D;->e:Ll3/d$N;

    .line 110
    .line 111
    iget-object v0, p2, Ll3/d$D;->e:Ll3/d$N;

    .line 112
    .line 113
    if-eqz v0, :cond_7

    .line 114
    .line 115
    const/4 v0, 0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_7
    const/4 v0, 0x0

    .line 118
    :goto_1
    iput-boolean v0, p1, Ll3/e$g;->c:Z

    .line 119
    .line 120
    :cond_8
    const-wide/16 v3, 0x10

    .line 121
    .line 122
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_9

    .line 127
    .line 128
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 129
    .line 130
    iget-object v3, p2, Ll3/d$D;->f:Ljava/lang/Float;

    .line 131
    .line 132
    iput-object v3, v0, Ll3/d$D;->f:Ljava/lang/Float;

    .line 133
    .line 134
    :cond_9
    const-wide/16 v3, 0x1818

    .line 135
    .line 136
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_a

    .line 141
    .line 142
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 143
    .line 144
    iget-object v0, v0, Ll3/d$D;->e:Ll3/d$N;

    .line 145
    .line 146
    invoke-virtual {p0, p1, v1, v0}, Ll3/e;->T0(Ll3/e$g;ZLl3/d$N;)V

    .line 147
    .line 148
    .line 149
    :cond_a
    const-wide v3, 0x800000000L

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_b

    .line 159
    .line 160
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 161
    .line 162
    iget-object v3, p2, Ll3/d$D;->X:Ll3/d$D$h;

    .line 163
    .line 164
    iput-object v3, v0, Ll3/d$D;->X:Ll3/d$D$h;

    .line 165
    .line 166
    :cond_b
    const-wide/16 v3, 0x20

    .line 167
    .line 168
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_c

    .line 173
    .line 174
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 175
    .line 176
    iget-object v3, p2, Ll3/d$D;->g:Ll3/d$o;

    .line 177
    .line 178
    iput-object v3, v0, Ll3/d$D;->g:Ll3/d$o;

    .line 179
    .line 180
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {v3, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 187
    .line 188
    .line 189
    :cond_c
    const-wide/16 v3, 0x40

    .line 190
    .line 191
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    const/4 v3, 0x3

    .line 196
    const/4 v4, 0x2

    .line 197
    if-eqz v0, :cond_10

    .line 198
    .line 199
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 200
    .line 201
    iget-object v5, p2, Ll3/d$D;->h:Ll3/d$D$c;

    .line 202
    .line 203
    iput-object v5, v0, Ll3/d$D;->h:Ll3/d$D$c;

    .line 204
    .line 205
    invoke-static {}, Ll3/e;->c()[I

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iget-object v5, p2, Ll3/d$D;->h:Ll3/d$D$c;

    .line 210
    .line 211
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    aget v0, v0, v5

    .line 216
    .line 217
    if-eq v0, v2, :cond_f

    .line 218
    .line 219
    if-eq v0, v4, :cond_e

    .line 220
    .line 221
    if-eq v0, v3, :cond_d

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_d
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 225
    .line 226
    sget-object v5, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    .line 227
    .line 228
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 229
    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_e
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 233
    .line 234
    sget-object v5, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 235
    .line 236
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 237
    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_f
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 241
    .line 242
    sget-object v5, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 243
    .line 244
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 245
    .line 246
    .line 247
    :cond_10
    :goto_2
    const-wide/16 v5, 0x80

    .line 248
    .line 249
    invoke-virtual {p0, p2, v5, v6}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_14

    .line 254
    .line 255
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 256
    .line 257
    iget-object v5, p2, Ll3/d$D;->i:Ll3/d$D$d;

    .line 258
    .line 259
    iput-object v5, v0, Ll3/d$D;->i:Ll3/d$D$d;

    .line 260
    .line 261
    invoke-static {}, Ll3/e;->d()[I

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iget-object v5, p2, Ll3/d$D;->i:Ll3/d$D$d;

    .line 266
    .line 267
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    aget v0, v0, v5

    .line 272
    .line 273
    if-eq v0, v2, :cond_13

    .line 274
    .line 275
    if-eq v0, v4, :cond_12

    .line 276
    .line 277
    if-eq v0, v3, :cond_11

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_11
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 281
    .line 282
    sget-object v3, Landroid/graphics/Paint$Join;->BEVEL:Landroid/graphics/Paint$Join;

    .line 283
    .line 284
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 285
    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_12
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 289
    .line 290
    sget-object v3, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 291
    .line 292
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 293
    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_13
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 297
    .line 298
    sget-object v3, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    .line 299
    .line 300
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 301
    .line 302
    .line 303
    :cond_14
    :goto_3
    const-wide/16 v3, 0x100

    .line 304
    .line 305
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    if-eqz v0, :cond_15

    .line 310
    .line 311
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 312
    .line 313
    iget-object v3, p2, Ll3/d$D;->j:Ljava/lang/Float;

    .line 314
    .line 315
    iput-object v3, v0, Ll3/d$D;->j:Ljava/lang/Float;

    .line 316
    .line 317
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 318
    .line 319
    iget-object v3, p2, Ll3/d$D;->j:Ljava/lang/Float;

    .line 320
    .line 321
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 326
    .line 327
    .line 328
    :cond_15
    const-wide/16 v3, 0x200

    .line 329
    .line 330
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    if-eqz v0, :cond_16

    .line 335
    .line 336
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 337
    .line 338
    iget-object v3, p2, Ll3/d$D;->k:[Ll3/d$o;

    .line 339
    .line 340
    iput-object v3, v0, Ll3/d$D;->k:[Ll3/d$o;

    .line 341
    .line 342
    :cond_16
    const-wide/16 v3, 0x400

    .line 343
    .line 344
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-eqz v0, :cond_17

    .line 349
    .line 350
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 351
    .line 352
    iget-object v3, p2, Ll3/d$D;->l:Ll3/d$o;

    .line 353
    .line 354
    iput-object v3, v0, Ll3/d$D;->l:Ll3/d$o;

    .line 355
    .line 356
    :cond_17
    const-wide/16 v3, 0x600

    .line 357
    .line 358
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    const/4 v3, 0x0

    .line 363
    if-eqz v0, :cond_1d

    .line 364
    .line 365
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 366
    .line 367
    iget-object v0, v0, Ll3/d$D;->k:[Ll3/d$o;

    .line 368
    .line 369
    if-nez v0, :cond_18

    .line 370
    .line 371
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 372
    .line 373
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 374
    .line 375
    .line 376
    goto :goto_6

    .line 377
    :cond_18
    array-length v0, v0

    .line 378
    rem-int/lit8 v4, v0, 0x2

    .line 379
    .line 380
    if-nez v4, :cond_19

    .line 381
    .line 382
    move v4, v0

    .line 383
    goto :goto_4

    .line 384
    :cond_19
    mul-int/lit8 v4, v0, 0x2

    .line 385
    .line 386
    :goto_4
    new-array v5, v4, [F

    .line 387
    .line 388
    const/4 v6, 0x0

    .line 389
    const/4 v7, 0x0

    .line 390
    const/4 v8, 0x0

    .line 391
    :goto_5
    if-lt v7, v4, :cond_1c

    .line 392
    .line 393
    cmpl-float v0, v8, v6

    .line 394
    .line 395
    if-nez v0, :cond_1a

    .line 396
    .line 397
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 398
    .line 399
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 400
    .line 401
    .line 402
    goto :goto_6

    .line 403
    :cond_1a
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 404
    .line 405
    iget-object v0, v0, Ll3/d$D;->l:Ll3/d$o;

    .line 406
    .line 407
    invoke-virtual {v0, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    cmpg-float v4, v0, v6

    .line 412
    .line 413
    if-gez v4, :cond_1b

    .line 414
    .line 415
    rem-float/2addr v0, v8

    .line 416
    add-float/2addr v0, v8

    .line 417
    :cond_1b
    iget-object v4, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 418
    .line 419
    new-instance v6, Landroid/graphics/DashPathEffect;

    .line 420
    .line 421
    invoke-direct {v6, v5, v0}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 425
    .line 426
    .line 427
    goto :goto_6

    .line 428
    :cond_1c
    iget-object v9, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 429
    .line 430
    iget-object v9, v9, Ll3/d$D;->k:[Ll3/d$o;

    .line 431
    .line 432
    rem-int v10, v7, v0

    .line 433
    .line 434
    aget-object v9, v9, v10

    .line 435
    .line 436
    invoke-virtual {v9, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 437
    .line 438
    .line 439
    move-result v9

    .line 440
    aput v9, v5, v7

    .line 441
    .line 442
    add-float/2addr v8, v9

    .line 443
    add-int/lit8 v7, v7, 0x1

    .line 444
    .line 445
    goto :goto_5

    .line 446
    :cond_1d
    :goto_6
    const-wide/16 v4, 0x4000

    .line 447
    .line 448
    invoke-virtual {p0, p2, v4, v5}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-eqz v0, :cond_1e

    .line 453
    .line 454
    invoke-virtual {p0}, Ll3/e;->Y()F

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    iget-object v4, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 459
    .line 460
    iget-object v5, p2, Ll3/d$D;->p:Ll3/d$o;

    .line 461
    .line 462
    iput-object v5, v4, Ll3/d$D;->p:Ll3/d$o;

    .line 463
    .line 464
    iget-object v4, p1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 465
    .line 466
    iget-object v5, p2, Ll3/d$D;->p:Ll3/d$o;

    .line 467
    .line 468
    invoke-virtual {v5, p0, v0}, Ll3/d$o;->e(Ll3/e;F)F

    .line 469
    .line 470
    .line 471
    move-result v5

    .line 472
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 473
    .line 474
    .line 475
    iget-object v4, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 476
    .line 477
    iget-object v5, p2, Ll3/d$D;->p:Ll3/d$o;

    .line 478
    .line 479
    invoke-virtual {v5, p0, v0}, Ll3/d$o;->e(Ll3/e;F)F

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 484
    .line 485
    .line 486
    :cond_1e
    const-wide/16 v4, 0x2000

    .line 487
    .line 488
    invoke-virtual {p0, p2, v4, v5}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 489
    .line 490
    .line 491
    move-result v0

    .line 492
    if-eqz v0, :cond_1f

    .line 493
    .line 494
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 495
    .line 496
    iget-object v4, p2, Ll3/d$D;->o:Ljava/util/List;

    .line 497
    .line 498
    iput-object v4, v0, Ll3/d$D;->o:Ljava/util/List;

    .line 499
    .line 500
    :cond_1f
    const-wide/32 v4, 0x8000

    .line 501
    .line 502
    .line 503
    invoke-virtual {p0, p2, v4, v5}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    if-eqz v0, :cond_22

    .line 508
    .line 509
    iget-object v0, p2, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 510
    .line 511
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 512
    .line 513
    .line 514
    move-result v0

    .line 515
    const/4 v4, -0x1

    .line 516
    const/16 v5, 0x64

    .line 517
    .line 518
    if-ne v0, v4, :cond_20

    .line 519
    .line 520
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 521
    .line 522
    iget-object v0, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 523
    .line 524
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-le v0, v5, :cond_20

    .line 529
    .line 530
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 531
    .line 532
    iget-object v4, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 533
    .line 534
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 535
    .line 536
    .line 537
    move-result v4

    .line 538
    sub-int/2addr v4, v5

    .line 539
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 540
    .line 541
    .line 542
    move-result-object v4

    .line 543
    iput-object v4, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 544
    .line 545
    goto :goto_7

    .line 546
    :cond_20
    iget-object v0, p2, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 547
    .line 548
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 549
    .line 550
    .line 551
    move-result v0

    .line 552
    if-ne v0, v2, :cond_21

    .line 553
    .line 554
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 555
    .line 556
    iget-object v0, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 557
    .line 558
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    const/16 v4, 0x384

    .line 563
    .line 564
    if-ge v0, v4, :cond_21

    .line 565
    .line 566
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 567
    .line 568
    iget-object v4, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 569
    .line 570
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    add-int/2addr v4, v5

    .line 575
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 576
    .line 577
    .line 578
    move-result-object v4

    .line 579
    iput-object v4, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 580
    .line 581
    goto :goto_7

    .line 582
    :cond_21
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 583
    .line 584
    iget-object v4, p2, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 585
    .line 586
    iput-object v4, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 587
    .line 588
    :cond_22
    :goto_7
    const-wide/32 v4, 0x10000

    .line 589
    .line 590
    .line 591
    invoke-virtual {p0, p2, v4, v5}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 592
    .line 593
    .line 594
    move-result v0

    .line 595
    if-eqz v0, :cond_23

    .line 596
    .line 597
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 598
    .line 599
    iget-object v4, p2, Ll3/d$D;->r:Ll3/d$D$b;

    .line 600
    .line 601
    iput-object v4, v0, Ll3/d$D;->r:Ll3/d$D$b;

    .line 602
    .line 603
    :cond_23
    const-wide/32 v4, 0x1a000

    .line 604
    .line 605
    .line 606
    invoke-virtual {p0, p2, v4, v5}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 607
    .line 608
    .line 609
    move-result v0

    .line 610
    if-eqz v0, :cond_29

    .line 611
    .line 612
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 613
    .line 614
    iget-object v0, v0, Ll3/d$D;->o:Ljava/util/List;

    .line 615
    .line 616
    if-eqz v0, :cond_27

    .line 617
    .line 618
    iget-object v0, p0, Ll3/e;->e:Ll3/d;

    .line 619
    .line 620
    if-eqz v0, :cond_27

    .line 621
    .line 622
    invoke-virtual {v0}, Ll3/d;->q()Ll3/f;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    iget-object v4, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 627
    .line 628
    iget-object v4, v4, Ll3/d$D;->o:Ljava/util/List;

    .line 629
    .line 630
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    :cond_24
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 635
    .line 636
    .line 637
    move-result v5

    .line 638
    if-nez v5, :cond_25

    .line 639
    .line 640
    goto :goto_9

    .line 641
    :cond_25
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object v3

    .line 645
    check-cast v3, Ljava/lang/String;

    .line 646
    .line 647
    iget-object v5, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 648
    .line 649
    iget-object v6, v5, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 650
    .line 651
    iget-object v5, v5, Ll3/d$D;->r:Ll3/d$D$b;

    .line 652
    .line 653
    invoke-virtual {p0, v3, v6, v5}, Ll3/e;->B(Ljava/lang/String;Ljava/lang/Integer;Ll3/d$D$b;)Landroid/graphics/Typeface;

    .line 654
    .line 655
    .line 656
    move-result-object v5

    .line 657
    if-nez v5, :cond_26

    .line 658
    .line 659
    if-eqz v0, :cond_26

    .line 660
    .line 661
    iget-object v5, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 662
    .line 663
    iget-object v5, v5, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 664
    .line 665
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 666
    .line 667
    .line 668
    move-result v5

    .line 669
    iget-object v6, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 670
    .line 671
    iget-object v6, v6, Ll3/d$D;->r:Ll3/d$D$b;

    .line 672
    .line 673
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v6

    .line 677
    invoke-virtual {v0, v3, v5, v6}, Ll3/f;->b(Ljava/lang/String;ILjava/lang/String;)Landroid/graphics/Typeface;

    .line 678
    .line 679
    .line 680
    move-result-object v3

    .line 681
    goto :goto_8

    .line 682
    :cond_26
    move-object v3, v5

    .line 683
    :goto_8
    if-eqz v3, :cond_24

    .line 684
    .line 685
    :cond_27
    :goto_9
    if-nez v3, :cond_28

    .line 686
    .line 687
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 688
    .line 689
    iget-object v3, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 690
    .line 691
    iget-object v0, v0, Ll3/d$D;->r:Ll3/d$D$b;

    .line 692
    .line 693
    const-string v4, "sans-serif"

    .line 694
    .line 695
    invoke-virtual {p0, v4, v3, v0}, Ll3/e;->B(Ljava/lang/String;Ljava/lang/Integer;Ll3/d$D$b;)Landroid/graphics/Typeface;

    .line 696
    .line 697
    .line 698
    move-result-object v3

    .line 699
    :cond_28
    iget-object v0, p1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 700
    .line 701
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 702
    .line 703
    .line 704
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 705
    .line 706
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 707
    .line 708
    .line 709
    :cond_29
    const-wide/32 v3, 0x20000

    .line 710
    .line 711
    .line 712
    invoke-virtual {p0, p2, v3, v4}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 713
    .line 714
    .line 715
    move-result v0

    .line 716
    if-eqz v0, :cond_2e

    .line 717
    .line 718
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 719
    .line 720
    iget-object v3, p2, Ll3/d$D;->s:Ll3/d$D$f;

    .line 721
    .line 722
    iput-object v3, v0, Ll3/d$D;->s:Ll3/d$D$f;

    .line 723
    .line 724
    iget-object v0, p1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 725
    .line 726
    iget-object v3, p2, Ll3/d$D;->s:Ll3/d$D$f;

    .line 727
    .line 728
    sget-object v4, Ll3/d$D$f;->d:Ll3/d$D$f;

    .line 729
    .line 730
    if-ne v3, v4, :cond_2a

    .line 731
    .line 732
    const/4 v3, 0x1

    .line 733
    goto :goto_a

    .line 734
    :cond_2a
    const/4 v3, 0x0

    .line 735
    :goto_a
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrikeThruText(Z)V

    .line 736
    .line 737
    .line 738
    iget-object v0, p1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 739
    .line 740
    iget-object v3, p2, Ll3/d$D;->s:Ll3/d$D$f;

    .line 741
    .line 742
    sget-object v5, Ll3/d$D$f;->b:Ll3/d$D$f;

    .line 743
    .line 744
    if-ne v3, v5, :cond_2b

    .line 745
    .line 746
    const/4 v3, 0x1

    .line 747
    goto :goto_b

    .line 748
    :cond_2b
    const/4 v3, 0x0

    .line 749
    :goto_b
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 750
    .line 751
    .line 752
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 753
    .line 754
    iget-object v3, p2, Ll3/d$D;->s:Ll3/d$D$f;

    .line 755
    .line 756
    if-ne v3, v4, :cond_2c

    .line 757
    .line 758
    const/4 v3, 0x1

    .line 759
    goto :goto_c

    .line 760
    :cond_2c
    const/4 v3, 0x0

    .line 761
    :goto_c
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrikeThruText(Z)V

    .line 762
    .line 763
    .line 764
    iget-object v0, p1, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 765
    .line 766
    iget-object v3, p2, Ll3/d$D;->s:Ll3/d$D$f;

    .line 767
    .line 768
    if-ne v3, v5, :cond_2d

    .line 769
    .line 770
    const/4 v1, 0x1

    .line 771
    :cond_2d
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 772
    .line 773
    .line 774
    :cond_2e
    const-wide v0, 0x1000000000L

    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 780
    .line 781
    .line 782
    move-result v0

    .line 783
    if-eqz v0, :cond_2f

    .line 784
    .line 785
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 786
    .line 787
    iget-object v1, p2, Ll3/d$D;->t:Ll3/d$D$g;

    .line 788
    .line 789
    iput-object v1, v0, Ll3/d$D;->t:Ll3/d$D$g;

    .line 790
    .line 791
    :cond_2f
    const-wide/32 v0, 0x40000

    .line 792
    .line 793
    .line 794
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 795
    .line 796
    .line 797
    move-result v0

    .line 798
    if-eqz v0, :cond_30

    .line 799
    .line 800
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 801
    .line 802
    iget-object v1, p2, Ll3/d$D;->u:Ll3/d$D$e;

    .line 803
    .line 804
    iput-object v1, v0, Ll3/d$D;->u:Ll3/d$D$e;

    .line 805
    .line 806
    :cond_30
    const-wide/32 v0, 0x80000

    .line 807
    .line 808
    .line 809
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 810
    .line 811
    .line 812
    move-result v0

    .line 813
    if-eqz v0, :cond_31

    .line 814
    .line 815
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 816
    .line 817
    iget-object v1, p2, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 818
    .line 819
    iput-object v1, v0, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 820
    .line 821
    :cond_31
    const-wide/32 v0, 0x200000

    .line 822
    .line 823
    .line 824
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 825
    .line 826
    .line 827
    move-result v0

    .line 828
    if-eqz v0, :cond_32

    .line 829
    .line 830
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 831
    .line 832
    iget-object v1, p2, Ll3/d$D;->x:Ljava/lang/String;

    .line 833
    .line 834
    iput-object v1, v0, Ll3/d$D;->x:Ljava/lang/String;

    .line 835
    .line 836
    :cond_32
    const-wide/32 v0, 0x400000

    .line 837
    .line 838
    .line 839
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 840
    .line 841
    .line 842
    move-result v0

    .line 843
    if-eqz v0, :cond_33

    .line 844
    .line 845
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 846
    .line 847
    iget-object v1, p2, Ll3/d$D;->y:Ljava/lang/String;

    .line 848
    .line 849
    iput-object v1, v0, Ll3/d$D;->y:Ljava/lang/String;

    .line 850
    .line 851
    :cond_33
    const-wide/32 v0, 0x800000

    .line 852
    .line 853
    .line 854
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 855
    .line 856
    .line 857
    move-result v0

    .line 858
    if-eqz v0, :cond_34

    .line 859
    .line 860
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 861
    .line 862
    iget-object v1, p2, Ll3/d$D;->z:Ljava/lang/String;

    .line 863
    .line 864
    iput-object v1, v0, Ll3/d$D;->z:Ljava/lang/String;

    .line 865
    .line 866
    :cond_34
    const-wide/32 v0, 0x1000000

    .line 867
    .line 868
    .line 869
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 870
    .line 871
    .line 872
    move-result v0

    .line 873
    if-eqz v0, :cond_35

    .line 874
    .line 875
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 876
    .line 877
    iget-object v1, p2, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 878
    .line 879
    iput-object v1, v0, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 880
    .line 881
    :cond_35
    const-wide/32 v0, 0x2000000

    .line 882
    .line 883
    .line 884
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 885
    .line 886
    .line 887
    move-result v0

    .line 888
    if-eqz v0, :cond_36

    .line 889
    .line 890
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 891
    .line 892
    iget-object v1, p2, Ll3/d$D;->D:Ljava/lang/Boolean;

    .line 893
    .line 894
    iput-object v1, v0, Ll3/d$D;->D:Ljava/lang/Boolean;

    .line 895
    .line 896
    :cond_36
    const-wide/32 v0, 0x100000

    .line 897
    .line 898
    .line 899
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 900
    .line 901
    .line 902
    move-result v0

    .line 903
    if-eqz v0, :cond_37

    .line 904
    .line 905
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 906
    .line 907
    iget-object v1, p2, Ll3/d$D;->w:Ll3/d$b;

    .line 908
    .line 909
    iput-object v1, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 910
    .line 911
    :cond_37
    const-wide/32 v0, 0x10000000

    .line 912
    .line 913
    .line 914
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 915
    .line 916
    .line 917
    move-result v0

    .line 918
    if-eqz v0, :cond_38

    .line 919
    .line 920
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 921
    .line 922
    iget-object v1, p2, Ll3/d$D;->I:Ljava/lang/String;

    .line 923
    .line 924
    iput-object v1, v0, Ll3/d$D;->I:Ljava/lang/String;

    .line 925
    .line 926
    :cond_38
    const-wide/32 v0, 0x20000000

    .line 927
    .line 928
    .line 929
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 930
    .line 931
    .line 932
    move-result v0

    .line 933
    if-eqz v0, :cond_39

    .line 934
    .line 935
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 936
    .line 937
    iget-object v1, p2, Ll3/d$D;->K:Ll3/d$D$a;

    .line 938
    .line 939
    iput-object v1, v0, Ll3/d$D;->K:Ll3/d$D$a;

    .line 940
    .line 941
    :cond_39
    const-wide/32 v0, 0x40000000

    .line 942
    .line 943
    .line 944
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 945
    .line 946
    .line 947
    move-result v0

    .line 948
    if-eqz v0, :cond_3a

    .line 949
    .line 950
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 951
    .line 952
    iget-object v1, p2, Ll3/d$D;->L:Ljava/lang/String;

    .line 953
    .line 954
    iput-object v1, v0, Ll3/d$D;->L:Ljava/lang/String;

    .line 955
    .line 956
    :cond_3a
    const-wide/32 v0, 0x4000000

    .line 957
    .line 958
    .line 959
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 960
    .line 961
    .line 962
    move-result v0

    .line 963
    if-eqz v0, :cond_3b

    .line 964
    .line 965
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 966
    .line 967
    iget-object v1, p2, Ll3/d$D;->E:Ll3/d$N;

    .line 968
    .line 969
    iput-object v1, v0, Ll3/d$D;->E:Ll3/d$N;

    .line 970
    .line 971
    :cond_3b
    const-wide/32 v0, 0x8000000

    .line 972
    .line 973
    .line 974
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 975
    .line 976
    .line 977
    move-result v0

    .line 978
    if-eqz v0, :cond_3c

    .line 979
    .line 980
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 981
    .line 982
    iget-object v1, p2, Ll3/d$D;->H:Ljava/lang/Float;

    .line 983
    .line 984
    iput-object v1, v0, Ll3/d$D;->H:Ljava/lang/Float;

    .line 985
    .line 986
    :cond_3c
    const-wide v0, 0x200000000L

    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 992
    .line 993
    .line 994
    move-result v0

    .line 995
    if-eqz v0, :cond_3d

    .line 996
    .line 997
    iget-object v0, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 998
    .line 999
    iget-object v1, p2, Ll3/d$D;->Q:Ll3/d$N;

    .line 1000
    .line 1001
    iput-object v1, v0, Ll3/d$D;->Q:Ll3/d$N;

    .line 1002
    .line 1003
    :cond_3d
    const-wide v0, 0x400000000L

    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {p0, p2, v0, v1}, Ll3/e;->e0(Ll3/d$D;J)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v0

    .line 1012
    if-eqz v0, :cond_3e

    .line 1013
    .line 1014
    iget-object p1, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 1015
    .line 1016
    iget-object p2, p2, Ll3/d$D;->T:Ljava/lang/Float;

    .line 1017
    .line 1018
    iput-object p2, p1, Ll3/d$D;->T:Ljava/lang/Float;

    .line 1019
    .line 1020
    :cond_3e
    return-void
.end method

.method public a0()Ll3/d$a;
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v1, v0, Ll3/e$g;->g:Ll3/d$a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-object v1

    .line 8
    :cond_0
    iget-object v0, v0, Ll3/e$g;->f:Ll3/d$a;

    .line 9
    .line 10
    return-object v0
.end method

.method public final a1(Ll3/e$g;Ll3/d$K;)V
    .locals 3

    .line 1
    iget-object v0, p2, Ll3/d$M;->b:Ll3/d$I;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ll3/d$D;->c(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p2, Ll3/d$K;->e:Ll3/d$D;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Ll3/e;->e:Ll3/d;

    .line 21
    .line 22
    invoke-virtual {v0}, Ll3/d;->A()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    iget-object v0, p0, Ll3/e;->e:Ll3/d;

    .line 29
    .line 30
    invoke-virtual {v0}, Ll3/d;->c()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Ll3/a$f;

    .line 50
    .line 51
    iget-object v2, v1, Ll3/a$f;->a:Ll3/a$h;

    .line 52
    .line 53
    invoke-static {v2, p2}, Ll3/a;->m(Ll3/a$h;Ll3/d$K;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    iget-object v1, v1, Ll3/a$f;->b:Ll3/d$D;

    .line 60
    .line 61
    invoke-virtual {p0, p1, v1}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    :goto_2
    iget-object p2, p2, Ll3/d$K;->f:Ll3/d$D;

    .line 66
    .line 67
    if-eqz p2, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, p1, p2}, Ll3/e;->Z0(Ll3/e$g;Ll3/d$D;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    return-void
.end method

.method public b0()F
    .locals 1

    .line 1
    iget v0, p0, Ll3/e;->c:F

    .line 2
    .line 3
    return v0
.end method

.method public final b1()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v1, v0, Ll3/d$D;->Q:Ll3/d$N;

    .line 6
    .line 7
    instance-of v2, v1, Ll3/d$e;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    check-cast v1, Ll3/d$e;

    .line 12
    .line 13
    iget v1, v1, Ll3/d$e;->a:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v1, v1, Ll3/d$f;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    iget-object v1, v0, Ll3/d$D;->n:Ll3/d$e;

    .line 21
    .line 22
    iget v1, v1, Ll3/d$e;->a:I

    .line 23
    .line 24
    :goto_0
    iget-object v0, v0, Ll3/d$D;->T:Ljava/lang/Float;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0, v0}, Ll3/e;->D(F)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    shl-int/lit8 v0, v0, 0x18

    .line 37
    .line 38
    or-int/2addr v1, v0

    .line 39
    :cond_1
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final c0()Landroid/graphics/Path$FillType;
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->c:Ll3/d$D$a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, Ll3/e;->b()[I

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 17
    .line 18
    iget-object v1, v1, Ll3/e$g;->a:Ll3/d$D;

    .line 19
    .line 20
    iget-object v1, v1, Ll3/d$D;->c:Ll3/d$D$a;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    aget v0, v0, v1

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    sget-object v0, Landroid/graphics/Path$FillType;->WINDING:Landroid/graphics/Path$FillType;

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    sget-object v0, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 35
    .line 36
    return-object v0
.end method

.method public final c1()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->D:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final e0(Ll3/d$D;J)Z
    .locals 2

    .line 1
    iget-wide v0, p1, Ll3/d$D;->a:J

    .line 2
    .line 3
    and-long p1, v0, p2

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long p3, p1, v0

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final f0(ZLl3/d$a;Ll3/d$L;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v3, v2, Ll3/d$i;->l:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3}, Ll3/e;->P(Ll3/d$i;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v3, v2, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x1

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v3, 0x0

    .line 29
    :goto_0
    iget-object v6, v0, Ll3/e;->f:Ll3/e$g;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object v6, v6, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-object v6, v6, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 37
    .line 38
    :goto_1
    const/4 v7, 0x0

    .line 39
    if-eqz v3, :cond_7

    .line 40
    .line 41
    invoke-virtual/range {p0 .. p0}, Ll3/e;->a0()Ll3/d$a;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    iget-object v9, v2, Ll3/d$L;->m:Ll3/d$o;

    .line 46
    .line 47
    if-eqz v9, :cond_3

    .line 48
    .line 49
    invoke-virtual {v9, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    const/4 v9, 0x0

    .line 55
    :goto_2
    iget-object v10, v2, Ll3/d$L;->n:Ll3/d$o;

    .line 56
    .line 57
    if-eqz v10, :cond_4

    .line 58
    .line 59
    invoke-virtual {v10, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/4 v10, 0x0

    .line 65
    :goto_3
    iget-object v11, v2, Ll3/d$L;->o:Ll3/d$o;

    .line 66
    .line 67
    if-eqz v11, :cond_5

    .line 68
    .line 69
    invoke-virtual {v11, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    goto :goto_4

    .line 74
    :cond_5
    iget v8, v8, Ll3/d$a;->c:F

    .line 75
    .line 76
    :goto_4
    iget-object v11, v2, Ll3/d$L;->p:Ll3/d$o;

    .line 77
    .line 78
    if-eqz v11, :cond_6

    .line 79
    .line 80
    invoke-virtual {v11, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    :cond_6
    move/from16 v16, v7

    .line 85
    .line 86
    move v15, v8

    .line 87
    move v13, v9

    .line 88
    move v14, v10

    .line 89
    goto :goto_8

    .line 90
    :cond_7
    iget-object v8, v2, Ll3/d$L;->m:Ll3/d$o;

    .line 91
    .line 92
    const/high16 v9, 0x3f800000    # 1.0f

    .line 93
    .line 94
    if-eqz v8, :cond_8

    .line 95
    .line 96
    invoke-virtual {v8, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/4 v8, 0x0

    .line 102
    :goto_5
    iget-object v10, v2, Ll3/d$L;->n:Ll3/d$o;

    .line 103
    .line 104
    if-eqz v10, :cond_9

    .line 105
    .line 106
    invoke-virtual {v10, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    goto :goto_6

    .line 111
    :cond_9
    const/4 v10, 0x0

    .line 112
    :goto_6
    iget-object v11, v2, Ll3/d$L;->o:Ll3/d$o;

    .line 113
    .line 114
    if-eqz v11, :cond_a

    .line 115
    .line 116
    invoke-virtual {v11, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    goto :goto_7

    .line 121
    :cond_a
    const/high16 v11, 0x3f800000    # 1.0f

    .line 122
    .line 123
    :goto_7
    iget-object v12, v2, Ll3/d$L;->p:Ll3/d$o;

    .line 124
    .line 125
    if-eqz v12, :cond_b

    .line 126
    .line 127
    invoke-virtual {v12, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    :cond_b
    move/from16 v16, v7

    .line 132
    .line 133
    move v13, v8

    .line 134
    move v14, v10

    .line 135
    move v15, v11

    .line 136
    :goto_8
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v2}, Ll3/e;->U(Ll3/d$M;)Ll3/e$g;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    iput-object v7, v0, Ll3/e;->f:Ll3/e$g;

    .line 144
    .line 145
    new-instance v7, Landroid/graphics/Matrix;

    .line 146
    .line 147
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 148
    .line 149
    .line 150
    if-nez v3, :cond_c

    .line 151
    .line 152
    iget v3, v1, Ll3/d$a;->a:F

    .line 153
    .line 154
    iget v8, v1, Ll3/d$a;->b:F

    .line 155
    .line 156
    invoke-virtual {v7, v3, v8}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 157
    .line 158
    .line 159
    iget v3, v1, Ll3/d$a;->c:F

    .line 160
    .line 161
    iget v1, v1, Ll3/d$a;->d:F

    .line 162
    .line 163
    invoke-virtual {v7, v3, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 164
    .line 165
    .line 166
    :cond_c
    iget-object v1, v2, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 167
    .line 168
    if-eqz v1, :cond_d

    .line 169
    .line 170
    invoke-virtual {v7, v1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 171
    .line 172
    .line 173
    :cond_d
    iget-object v1, v2, Ll3/d$i;->h:Ljava/util/List;

    .line 174
    .line 175
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-nez v1, :cond_f

    .line 180
    .line 181
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 182
    .line 183
    .line 184
    if-eqz p1, :cond_e

    .line 185
    .line 186
    iget-object v1, v0, Ll3/e;->f:Ll3/e$g;

    .line 187
    .line 188
    iput-boolean v4, v1, Ll3/e$g;->b:Z

    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_e
    iget-object v1, v0, Ll3/e;->f:Ll3/e$g;

    .line 192
    .line 193
    iput-boolean v4, v1, Ll3/e$g;->c:Z

    .line 194
    .line 195
    :goto_9
    return-void

    .line 196
    :cond_f
    new-array v3, v1, [I

    .line 197
    .line 198
    new-array v8, v1, [F

    .line 199
    .line 200
    iget-object v9, v2, Ll3/d$i;->h:Ljava/util/List;

    .line 201
    .line 202
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 203
    .line 204
    .line 205
    move-result-object v9

    .line 206
    const/high16 v10, -0x40800000    # -1.0f

    .line 207
    .line 208
    :goto_a
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v11

    .line 212
    if-nez v11, :cond_15

    .line 213
    .line 214
    cmpl-float v4, v13, v15

    .line 215
    .line 216
    if-nez v4, :cond_10

    .line 217
    .line 218
    cmpl-float v4, v14, v16

    .line 219
    .line 220
    if-eqz v4, :cond_11

    .line 221
    .line 222
    :cond_10
    if-ne v1, v5, :cond_12

    .line 223
    .line 224
    :cond_11
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 225
    .line 226
    .line 227
    sub-int/2addr v1, v5

    .line 228
    aget v1, v3, v1

    .line 229
    .line 230
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :cond_12
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 235
    .line 236
    iget-object v2, v2, Ll3/d$i;->k:Ll3/d$j;

    .line 237
    .line 238
    if-eqz v2, :cond_13

    .line 239
    .line 240
    sget-object v4, Ll3/d$j;->b:Ll3/d$j;

    .line 241
    .line 242
    if-ne v2, v4, :cond_14

    .line 243
    .line 244
    sget-object v1, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 245
    .line 246
    :cond_13
    :goto_b
    move-object/from16 v19, v1

    .line 247
    .line 248
    goto :goto_c

    .line 249
    :cond_14
    sget-object v4, Ll3/d$j;->c:Ll3/d$j;

    .line 250
    .line 251
    if-ne v2, v4, :cond_13

    .line 252
    .line 253
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 254
    .line 255
    goto :goto_b

    .line 256
    :goto_c
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 257
    .line 258
    .line 259
    new-instance v1, Landroid/graphics/LinearGradient;

    .line 260
    .line 261
    move-object v12, v1

    .line 262
    move-object/from16 v17, v3

    .line 263
    .line 264
    move-object/from16 v18, v8

    .line 265
    .line 266
    invoke-direct/range {v12 .. v19}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1, v7}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    :cond_15
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v11

    .line 280
    check-cast v11, Ll3/d$M;

    .line 281
    .line 282
    check-cast v11, Ll3/d$C;

    .line 283
    .line 284
    if-eqz v4, :cond_17

    .line 285
    .line 286
    iget-object v12, v11, Ll3/d$C;->h:Ljava/lang/Float;

    .line 287
    .line 288
    invoke-virtual {v12}, Ljava/lang/Float;->floatValue()F

    .line 289
    .line 290
    .line 291
    move-result v12

    .line 292
    cmpl-float v12, v12, v10

    .line 293
    .line 294
    if-ltz v12, :cond_16

    .line 295
    .line 296
    goto :goto_d

    .line 297
    :cond_16
    aput v10, v8, v4

    .line 298
    .line 299
    goto :goto_e

    .line 300
    :cond_17
    :goto_d
    iget-object v10, v11, Ll3/d$C;->h:Ljava/lang/Float;

    .line 301
    .line 302
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 303
    .line 304
    .line 305
    move-result v10

    .line 306
    aput v10, v8, v4

    .line 307
    .line 308
    iget-object v10, v11, Ll3/d$C;->h:Ljava/lang/Float;

    .line 309
    .line 310
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 311
    .line 312
    .line 313
    move-result v10

    .line 314
    :goto_e
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 315
    .line 316
    .line 317
    iget-object v12, v0, Ll3/e;->f:Ll3/e$g;

    .line 318
    .line 319
    invoke-virtual {v0, v12, v11}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 320
    .line 321
    .line 322
    iget-object v11, v0, Ll3/e;->f:Ll3/e$g;

    .line 323
    .line 324
    iget-object v11, v11, Ll3/e$g;->a:Ll3/d$D;

    .line 325
    .line 326
    iget-object v12, v11, Ll3/d$D;->E:Ll3/d$N;

    .line 327
    .line 328
    check-cast v12, Ll3/d$e;

    .line 329
    .line 330
    if-nez v12, :cond_18

    .line 331
    .line 332
    sget-object v12, Ll3/d$e;->b:Ll3/d$e;

    .line 333
    .line 334
    :cond_18
    iget-object v11, v11, Ll3/d$D;->H:Ljava/lang/Float;

    .line 335
    .line 336
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 337
    .line 338
    .line 339
    move-result v11

    .line 340
    invoke-virtual {v0, v11}, Ll3/e;->D(F)I

    .line 341
    .line 342
    .line 343
    move-result v11

    .line 344
    shl-int/lit8 v11, v11, 0x18

    .line 345
    .line 346
    iget v12, v12, Ll3/d$e;->a:I

    .line 347
    .line 348
    or-int/2addr v11, v12

    .line 349
    aput v11, v3, v4

    .line 350
    .line 351
    add-int/lit8 v4, v4, 0x1

    .line 352
    .line 353
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 354
    .line 355
    .line 356
    goto/16 :goto_a
.end method

.method public final g0(Ll3/d$c;)Landroid/graphics/Path;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Ll3/d$c;->o:Ll3/d$o;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    iget-object v4, v1, Ll3/d$c;->p:Ll3/d$o;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    invoke-virtual {v4, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    :cond_1
    iget-object v4, v1, Ll3/d$c;->q:Ll3/d$o;

    .line 25
    .line 26
    invoke-virtual {v4, v0}, Ll3/d$o;->d(Ll3/e;)F

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    sub-float v11, v2, v4

    .line 31
    .line 32
    sub-float v12, v3, v4

    .line 33
    .line 34
    add-float v13, v2, v4

    .line 35
    .line 36
    add-float v14, v3, v4

    .line 37
    .line 38
    iget-object v5, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 39
    .line 40
    if-nez v5, :cond_2

    .line 41
    .line 42
    new-instance v5, Ll3/d$a;

    .line 43
    .line 44
    const/high16 v6, 0x40000000    # 2.0f

    .line 45
    .line 46
    mul-float v6, v6, v4

    .line 47
    .line 48
    invoke-direct {v5, v11, v12, v6, v6}, Ll3/d$a;-><init>(FFFF)V

    .line 49
    .line 50
    .line 51
    iput-object v5, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 52
    .line 53
    :cond_2
    const v1, 0x3f0d6289

    .line 54
    .line 55
    .line 56
    mul-float v1, v1, v4

    .line 57
    .line 58
    new-instance v15, Landroid/graphics/Path;

    .line 59
    .line 60
    invoke-direct {v15}, Landroid/graphics/Path;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v15, v2, v12}, Landroid/graphics/Path;->moveTo(FF)V

    .line 64
    .line 65
    .line 66
    add-float v16, v2, v1

    .line 67
    .line 68
    sub-float v17, v3, v1

    .line 69
    .line 70
    move-object v4, v15

    .line 71
    move/from16 v5, v16

    .line 72
    .line 73
    move v6, v12

    .line 74
    move v7, v13

    .line 75
    move/from16 v8, v17

    .line 76
    .line 77
    move v9, v13

    .line 78
    move v10, v3

    .line 79
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 80
    .line 81
    .line 82
    add-float v18, v3, v1

    .line 83
    .line 84
    move v5, v13

    .line 85
    move/from16 v6, v18

    .line 86
    .line 87
    move/from16 v7, v16

    .line 88
    .line 89
    move v8, v14

    .line 90
    move v9, v2

    .line 91
    move v10, v14

    .line 92
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 93
    .line 94
    .line 95
    sub-float v1, v2, v1

    .line 96
    .line 97
    move v5, v1

    .line 98
    move v6, v14

    .line 99
    move v7, v11

    .line 100
    move/from16 v8, v18

    .line 101
    .line 102
    move v9, v11

    .line 103
    move v10, v3

    .line 104
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 105
    .line 106
    .line 107
    move v5, v11

    .line 108
    move/from16 v6, v17

    .line 109
    .line 110
    move v7, v1

    .line 111
    move v8, v12

    .line 112
    move v9, v2

    .line 113
    move v10, v12

    .line 114
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v15}, Landroid/graphics/Path;->close()V

    .line 118
    .line 119
    .line 120
    return-object v15
.end method

.method public final h0(Ll3/d$h;)Landroid/graphics/Path;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Ll3/d$h;->o:Ll3/d$o;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    iget-object v4, v1, Ll3/d$h;->p:Ll3/d$o;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    invoke-virtual {v4, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    :cond_1
    iget-object v4, v1, Ll3/d$h;->q:Ll3/d$o;

    .line 25
    .line 26
    invoke-virtual {v4, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    iget-object v5, v1, Ll3/d$h;->r:Ll3/d$o;

    .line 31
    .line 32
    invoke-virtual {v5, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-float v11, v2, v4

    .line 37
    .line 38
    sub-float v12, v3, v5

    .line 39
    .line 40
    add-float v13, v2, v4

    .line 41
    .line 42
    add-float v14, v3, v5

    .line 43
    .line 44
    iget-object v6, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 45
    .line 46
    if-nez v6, :cond_2

    .line 47
    .line 48
    new-instance v6, Ll3/d$a;

    .line 49
    .line 50
    const/high16 v7, 0x40000000    # 2.0f

    .line 51
    .line 52
    mul-float v8, v4, v7

    .line 53
    .line 54
    mul-float v7, v7, v5

    .line 55
    .line 56
    invoke-direct {v6, v11, v12, v8, v7}, Ll3/d$a;-><init>(FFFF)V

    .line 57
    .line 58
    .line 59
    iput-object v6, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 60
    .line 61
    :cond_2
    const v1, 0x3f0d6289

    .line 62
    .line 63
    .line 64
    mul-float v15, v4, v1

    .line 65
    .line 66
    mul-float v1, v1, v5

    .line 67
    .line 68
    new-instance v10, Landroid/graphics/Path;

    .line 69
    .line 70
    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10, v2, v12}, Landroid/graphics/Path;->moveTo(FF)V

    .line 74
    .line 75
    .line 76
    add-float v16, v2, v15

    .line 77
    .line 78
    sub-float v17, v3, v1

    .line 79
    .line 80
    move-object v4, v10

    .line 81
    move/from16 v5, v16

    .line 82
    .line 83
    move v6, v12

    .line 84
    move v7, v13

    .line 85
    move/from16 v8, v17

    .line 86
    .line 87
    move v9, v13

    .line 88
    move-object/from16 v18, v10

    .line 89
    .line 90
    move v10, v3

    .line 91
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 92
    .line 93
    .line 94
    add-float/2addr v1, v3

    .line 95
    move-object/from16 v4, v18

    .line 96
    .line 97
    move v5, v13

    .line 98
    move v6, v1

    .line 99
    move/from16 v7, v16

    .line 100
    .line 101
    move v8, v14

    .line 102
    move v9, v2

    .line 103
    move v10, v14

    .line 104
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 105
    .line 106
    .line 107
    sub-float v13, v2, v15

    .line 108
    .line 109
    move v5, v13

    .line 110
    move v6, v14

    .line 111
    move v7, v11

    .line 112
    move v8, v1

    .line 113
    move v9, v11

    .line 114
    move v10, v3

    .line 115
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 116
    .line 117
    .line 118
    move v5, v11

    .line 119
    move/from16 v6, v17

    .line 120
    .line 121
    move v7, v13

    .line 122
    move v8, v12

    .line 123
    move v9, v2

    .line 124
    move v10, v12

    .line 125
    invoke-virtual/range {v4 .. v10}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 126
    .line 127
    .line 128
    invoke-virtual/range {v18 .. v18}, Landroid/graphics/Path;->close()V

    .line 129
    .line 130
    .line 131
    return-object v18
.end method

.method public final i0(Ll3/d$p;)Landroid/graphics/Path;
    .locals 9

    .line 1
    iget-object v0, p1, Ll3/d$p;->o:Ll3/d$o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    iget-object v2, p1, Ll3/d$p;->p:Ll3/d$o;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {v2, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    :goto_1
    iget-object v3, p1, Ll3/d$p;->q:Ll3/d$o;

    .line 23
    .line 24
    if-nez v3, :cond_2

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {v3, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    :goto_2
    iget-object v4, p1, Ll3/d$p;->r:Ll3/d$o;

    .line 33
    .line 34
    if-nez v4, :cond_3

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_3
    invoke-virtual {v4, p0}, Ll3/d$o;->d(Ll3/e;)F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    :goto_3
    iget-object v4, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 42
    .line 43
    if-nez v4, :cond_4

    .line 44
    .line 45
    new-instance v4, Ll3/d$a;

    .line 46
    .line 47
    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    sub-float v7, v3, v0

    .line 56
    .line 57
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    sub-float v8, v1, v2

    .line 62
    .line 63
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    invoke-direct {v4, v5, v6, v7, v8}, Ll3/d$a;-><init>(FFFF)V

    .line 68
    .line 69
    .line 70
    iput-object v4, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 71
    .line 72
    :cond_4
    new-instance p1, Landroid/graphics/Path;

    .line 73
    .line 74
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 81
    .line 82
    .line 83
    return-object p1
.end method

.method public final j0(Ll3/d$y;)Landroid/graphics/Path;
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Ll3/d$y;->o:[F

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aget v2, v1, v2

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    aget v1, v1, v3

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    :goto_0
    iget-object v2, p1, Ll3/d$y;->o:[F

    .line 19
    .line 20
    array-length v3, v2

    .line 21
    if-lt v1, v3, :cond_2

    .line 22
    .line 23
    instance-of v1, p1, Ll3/d$z;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ll3/e;->u(Landroid/graphics/Path;)Ll3/d$a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0}, Ll3/e;->X()Landroid/graphics/Path$FillType;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    aget v3, v2, v1

    .line 49
    .line 50
    add-int/lit8 v4, v1, 0x1

    .line 51
    .line 52
    aget v2, v2, v4

    .line 53
    .line 54
    invoke-virtual {v0, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v1, v1, 0x2

    .line 58
    .line 59
    goto :goto_0
.end method

.method public final k0(Ll3/d$A;)Landroid/graphics/Path;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, Ll3/d$A;->s:Ll3/d$o;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    iget-object v4, v1, Ll3/d$A;->t:Ll3/d$o;

    .line 11
    .line 12
    if-nez v4, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    if-nez v2, :cond_1

    .line 18
    .line 19
    iget-object v2, v1, Ll3/d$A;->t:Ll3/d$o;

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    :goto_0
    move v4, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object v4, v1, Ll3/d$A;->t:Ll3/d$o;

    .line 28
    .line 29
    if-nez v4, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {v2, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iget-object v4, v1, Ll3/d$A;->t:Ll3/d$o;

    .line 41
    .line 42
    invoke-virtual {v4, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    :goto_1
    iget-object v5, v1, Ll3/d$A;->q:Ll3/d$o;

    .line 47
    .line 48
    invoke-virtual {v5, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    const/high16 v6, 0x40000000    # 2.0f

    .line 53
    .line 54
    div-float/2addr v5, v6

    .line 55
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iget-object v5, v1, Ll3/d$A;->r:Ll3/d$o;

    .line 60
    .line 61
    invoke-virtual {v5, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    div-float/2addr v5, v6

    .line 66
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    iget-object v5, v1, Ll3/d$A;->o:Ll3/d$o;

    .line 71
    .line 72
    if-eqz v5, :cond_3

    .line 73
    .line 74
    invoke-virtual {v5, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    const/4 v5, 0x0

    .line 80
    :goto_2
    iget-object v6, v1, Ll3/d$A;->p:Ll3/d$o;

    .line 81
    .line 82
    if-eqz v6, :cond_4

    .line 83
    .line 84
    invoke-virtual {v6, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    move v13, v6

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    const/4 v13, 0x0

    .line 91
    :goto_3
    iget-object v6, v1, Ll3/d$A;->q:Ll3/d$o;

    .line 92
    .line 93
    invoke-virtual {v6, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    iget-object v7, v1, Ll3/d$A;->r:Ll3/d$o;

    .line 98
    .line 99
    invoke-virtual {v7, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    iget-object v8, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 104
    .line 105
    if-nez v8, :cond_5

    .line 106
    .line 107
    new-instance v8, Ll3/d$a;

    .line 108
    .line 109
    invoke-direct {v8, v5, v13, v6, v7}, Ll3/d$a;-><init>(FFFF)V

    .line 110
    .line 111
    .line 112
    iput-object v8, v1, Ll3/d$J;->h:Ll3/d$a;

    .line 113
    .line 114
    :cond_5
    add-float v15, v5, v6

    .line 115
    .line 116
    add-float v1, v13, v7

    .line 117
    .line 118
    new-instance v14, Landroid/graphics/Path;

    .line 119
    .line 120
    invoke-direct {v14}, Landroid/graphics/Path;-><init>()V

    .line 121
    .line 122
    .line 123
    cmpl-float v6, v2, v3

    .line 124
    .line 125
    if-eqz v6, :cond_6

    .line 126
    .line 127
    cmpl-float v3, v4, v3

    .line 128
    .line 129
    if-nez v3, :cond_7

    .line 130
    .line 131
    :cond_6
    move-object v3, v14

    .line 132
    goto/16 :goto_4

    .line 133
    .line 134
    :cond_7
    const v3, 0x3f0d6289

    .line 135
    .line 136
    .line 137
    mul-float v16, v2, v3

    .line 138
    .line 139
    mul-float v3, v3, v4

    .line 140
    .line 141
    add-float v12, v13, v4

    .line 142
    .line 143
    invoke-virtual {v14, v5, v12}, Landroid/graphics/Path;->moveTo(FF)V

    .line 144
    .line 145
    .line 146
    sub-float v17, v12, v3

    .line 147
    .line 148
    add-float v11, v5, v2

    .line 149
    .line 150
    sub-float v21, v11, v16

    .line 151
    .line 152
    move-object v6, v14

    .line 153
    move v7, v5

    .line 154
    move/from16 v8, v17

    .line 155
    .line 156
    move/from16 v9, v21

    .line 157
    .line 158
    move v10, v13

    .line 159
    move/from16 p1, v11

    .line 160
    .line 161
    move/from16 v22, v12

    .line 162
    .line 163
    move v12, v13

    .line 164
    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 165
    .line 166
    .line 167
    sub-float v2, v15, v2

    .line 168
    .line 169
    invoke-virtual {v14, v2, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 170
    .line 171
    .line 172
    add-float v6, v2, v16

    .line 173
    .line 174
    move-object v7, v14

    .line 175
    move v8, v6

    .line 176
    move v9, v13

    .line 177
    move v10, v15

    .line 178
    move/from16 v11, v17

    .line 179
    .line 180
    move v12, v15

    .line 181
    move/from16 v13, v22

    .line 182
    .line 183
    invoke-virtual/range {v7 .. v13}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 184
    .line 185
    .line 186
    sub-float v12, v1, v4

    .line 187
    .line 188
    invoke-virtual {v14, v15, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 189
    .line 190
    .line 191
    add-float v10, v12, v3

    .line 192
    .line 193
    move-object v3, v14

    .line 194
    move/from16 v16, v10

    .line 195
    .line 196
    move/from16 v17, v6

    .line 197
    .line 198
    move/from16 v18, v1

    .line 199
    .line 200
    move/from16 v19, v2

    .line 201
    .line 202
    move/from16 v20, v1

    .line 203
    .line 204
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 205
    .line 206
    .line 207
    move/from16 v2, p1

    .line 208
    .line 209
    invoke-virtual {v3, v2, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 210
    .line 211
    .line 212
    move-object v6, v3

    .line 213
    move/from16 v7, v21

    .line 214
    .line 215
    move v8, v1

    .line 216
    move v9, v5

    .line 217
    move v11, v5

    .line 218
    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v3, v5, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 222
    .line 223
    .line 224
    goto :goto_5

    .line 225
    :goto_4
    invoke-virtual {v3, v5, v13}, Landroid/graphics/Path;->moveTo(FF)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v3, v15, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v3, v15, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3, v5, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3, v5, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 238
    .line 239
    .line 240
    :goto_5
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 241
    .line 242
    .line 243
    return-object v3
.end method

.method public final l(Ll3/d$k;Landroid/graphics/Path;Landroid/graphics/Matrix;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p3, v0}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 25
    .line 26
    .line 27
    :cond_2
    instance-of v0, p1, Ll3/d$A;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    move-object v0, p1

    .line 32
    check-cast v0, Ll3/d$A;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ll3/e;->k0(Ll3/d$A;)Landroid/graphics/Path;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    instance-of v0, p1, Ll3/d$c;

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    move-object v0, p1

    .line 44
    check-cast v0, Ll3/d$c;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Ll3/e;->g0(Ll3/d$c;)Landroid/graphics/Path;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_0

    .line 51
    :cond_4
    instance-of v0, p1, Ll3/d$h;

    .line 52
    .line 53
    if-eqz v0, :cond_5

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Ll3/d$h;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Ll3/e;->h0(Ll3/d$h;)Landroid/graphics/Path;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_0

    .line 63
    :cond_5
    instance-of v0, p1, Ll3/d$y;

    .line 64
    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    move-object v0, p1

    .line 68
    check-cast v0, Ll3/d$y;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Ll3/e;->j0(Ll3/d$y;)Landroid/graphics/Path;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :goto_0
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/graphics/Path;->getFillType()Landroid/graphics/Path$FillType;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0, p3}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 85
    .line 86
    .line 87
    :cond_6
    return-void
.end method

.method public final l0(ZLl3/d$a;Ll3/d$P;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v3, v2, Ll3/d$i;->l:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3}, Ll3/e;->P(Ll3/d$i;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v3, v2, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x1

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v3, 0x0

    .line 29
    :goto_0
    iget-object v6, v0, Ll3/e;->f:Ll3/e$g;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object v6, v6, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-object v6, v6, Ll3/e$g;->e:Landroid/graphics/Paint;

    .line 37
    .line 38
    :goto_1
    if-eqz v3, :cond_6

    .line 39
    .line 40
    new-instance v7, Ll3/d$o;

    .line 41
    .line 42
    const/high16 v8, 0x42480000    # 50.0f

    .line 43
    .line 44
    sget-object v9, Ll3/d$c0;->i:Ll3/d$c0;

    .line 45
    .line 46
    invoke-direct {v7, v8, v9}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 47
    .line 48
    .line 49
    iget-object v8, v2, Ll3/d$P;->m:Ll3/d$o;

    .line 50
    .line 51
    if-eqz v8, :cond_3

    .line 52
    .line 53
    invoke-virtual {v8, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-virtual {v7, v0}, Ll3/d$o;->f(Ll3/e;)F

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    :goto_2
    iget-object v9, v2, Ll3/d$P;->n:Ll3/d$o;

    .line 63
    .line 64
    if-eqz v9, :cond_4

    .line 65
    .line 66
    invoke-virtual {v9, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    invoke-virtual {v7, v0}, Ll3/d$o;->g(Ll3/e;)F

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    :goto_3
    iget-object v10, v2, Ll3/d$P;->o:Ll3/d$o;

    .line 76
    .line 77
    if-eqz v10, :cond_5

    .line 78
    .line 79
    invoke-virtual {v10, v0}, Ll3/d$o;->d(Ll3/e;)F

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    invoke-virtual {v7, v0}, Ll3/d$o;->d(Ll3/e;)F

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    :goto_4
    move v14, v7

    .line 89
    move v12, v8

    .line 90
    move v13, v9

    .line 91
    goto :goto_7

    .line 92
    :cond_6
    iget-object v7, v2, Ll3/d$P;->m:Ll3/d$o;

    .line 93
    .line 94
    const/high16 v8, 0x3f000000    # 0.5f

    .line 95
    .line 96
    const/high16 v9, 0x3f800000    # 1.0f

    .line 97
    .line 98
    if-eqz v7, :cond_7

    .line 99
    .line 100
    invoke-virtual {v7, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    goto :goto_5

    .line 105
    :cond_7
    const/high16 v7, 0x3f000000    # 0.5f

    .line 106
    .line 107
    :goto_5
    iget-object v10, v2, Ll3/d$P;->n:Ll3/d$o;

    .line 108
    .line 109
    if-eqz v10, :cond_8

    .line 110
    .line 111
    invoke-virtual {v10, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    goto :goto_6

    .line 116
    :cond_8
    const/high16 v10, 0x3f000000    # 0.5f

    .line 117
    .line 118
    :goto_6
    iget-object v11, v2, Ll3/d$P;->o:Ll3/d$o;

    .line 119
    .line 120
    if-eqz v11, :cond_9

    .line 121
    .line 122
    invoke-virtual {v11, v0, v9}, Ll3/d$o;->e(Ll3/e;F)F

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    :cond_9
    move v12, v7

    .line 127
    move v14, v8

    .line 128
    move v13, v10

    .line 129
    :goto_7
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ll3/e;->U(Ll3/d$M;)Ll3/e$g;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    iput-object v7, v0, Ll3/e;->f:Ll3/e$g;

    .line 137
    .line 138
    new-instance v7, Landroid/graphics/Matrix;

    .line 139
    .line 140
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 141
    .line 142
    .line 143
    if-nez v3, :cond_a

    .line 144
    .line 145
    iget v3, v1, Ll3/d$a;->a:F

    .line 146
    .line 147
    iget v8, v1, Ll3/d$a;->b:F

    .line 148
    .line 149
    invoke-virtual {v7, v3, v8}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 150
    .line 151
    .line 152
    iget v3, v1, Ll3/d$a;->c:F

    .line 153
    .line 154
    iget v1, v1, Ll3/d$a;->d:F

    .line 155
    .line 156
    invoke-virtual {v7, v3, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 157
    .line 158
    .line 159
    :cond_a
    iget-object v1, v2, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 160
    .line 161
    if-eqz v1, :cond_b

    .line 162
    .line 163
    invoke-virtual {v7, v1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 164
    .line 165
    .line 166
    :cond_b
    iget-object v1, v2, Ll3/d$i;->h:Ljava/util/List;

    .line 167
    .line 168
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_d

    .line 173
    .line 174
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 175
    .line 176
    .line 177
    if-eqz p1, :cond_c

    .line 178
    .line 179
    iget-object v1, v0, Ll3/e;->f:Ll3/e$g;

    .line 180
    .line 181
    iput-boolean v4, v1, Ll3/e$g;->b:Z

    .line 182
    .line 183
    goto :goto_8

    .line 184
    :cond_c
    iget-object v1, v0, Ll3/e;->f:Ll3/e$g;

    .line 185
    .line 186
    iput-boolean v4, v1, Ll3/e$g;->c:Z

    .line 187
    .line 188
    :goto_8
    return-void

    .line 189
    :cond_d
    new-array v15, v1, [I

    .line 190
    .line 191
    new-array v3, v1, [F

    .line 192
    .line 193
    iget-object v8, v2, Ll3/d$i;->h:Ljava/util/List;

    .line 194
    .line 195
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    const/high16 v9, -0x40800000    # -1.0f

    .line 200
    .line 201
    :goto_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v10

    .line 205
    if-nez v10, :cond_12

    .line 206
    .line 207
    const/4 v4, 0x0

    .line 208
    cmpl-float v4, v14, v4

    .line 209
    .line 210
    if-eqz v4, :cond_11

    .line 211
    .line 212
    if-ne v1, v5, :cond_e

    .line 213
    .line 214
    goto :goto_c

    .line 215
    :cond_e
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 216
    .line 217
    iget-object v2, v2, Ll3/d$i;->k:Ll3/d$j;

    .line 218
    .line 219
    if-eqz v2, :cond_f

    .line 220
    .line 221
    sget-object v4, Ll3/d$j;->b:Ll3/d$j;

    .line 222
    .line 223
    if-ne v2, v4, :cond_10

    .line 224
    .line 225
    sget-object v1, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 226
    .line 227
    :cond_f
    :goto_a
    move-object/from16 v17, v1

    .line 228
    .line 229
    goto :goto_b

    .line 230
    :cond_10
    sget-object v4, Ll3/d$j;->c:Ll3/d$j;

    .line 231
    .line 232
    if-ne v2, v4, :cond_f

    .line 233
    .line 234
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 235
    .line 236
    goto :goto_a

    .line 237
    :goto_b
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 238
    .line 239
    .line 240
    new-instance v1, Landroid/graphics/RadialGradient;

    .line 241
    .line 242
    move-object v11, v1

    .line 243
    move-object/from16 v16, v3

    .line 244
    .line 245
    invoke-direct/range {v11 .. v17}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v7}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_11
    :goto_c
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 256
    .line 257
    .line 258
    sub-int/2addr v1, v5

    .line 259
    aget v1, v15, v1

    .line 260
    .line 261
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :cond_12
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    check-cast v10, Ll3/d$M;

    .line 270
    .line 271
    check-cast v10, Ll3/d$C;

    .line 272
    .line 273
    if-eqz v4, :cond_14

    .line 274
    .line 275
    iget-object v11, v10, Ll3/d$C;->h:Ljava/lang/Float;

    .line 276
    .line 277
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 278
    .line 279
    .line 280
    move-result v11

    .line 281
    cmpl-float v11, v11, v9

    .line 282
    .line 283
    if-ltz v11, :cond_13

    .line 284
    .line 285
    goto :goto_d

    .line 286
    :cond_13
    aput v9, v3, v4

    .line 287
    .line 288
    goto :goto_e

    .line 289
    :cond_14
    :goto_d
    iget-object v9, v10, Ll3/d$C;->h:Ljava/lang/Float;

    .line 290
    .line 291
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 292
    .line 293
    .line 294
    move-result v9

    .line 295
    aput v9, v3, v4

    .line 296
    .line 297
    iget-object v9, v10, Ll3/d$C;->h:Ljava/lang/Float;

    .line 298
    .line 299
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 300
    .line 301
    .line 302
    move-result v9

    .line 303
    :goto_e
    invoke-virtual/range {p0 .. p0}, Ll3/e;->W0()V

    .line 304
    .line 305
    .line 306
    iget-object v11, v0, Ll3/e;->f:Ll3/e$g;

    .line 307
    .line 308
    invoke-virtual {v0, v11, v10}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 309
    .line 310
    .line 311
    iget-object v10, v0, Ll3/e;->f:Ll3/e$g;

    .line 312
    .line 313
    iget-object v10, v10, Ll3/e$g;->a:Ll3/d$D;

    .line 314
    .line 315
    iget-object v11, v10, Ll3/d$D;->E:Ll3/d$N;

    .line 316
    .line 317
    check-cast v11, Ll3/d$e;

    .line 318
    .line 319
    if-nez v11, :cond_15

    .line 320
    .line 321
    sget-object v11, Ll3/d$e;->b:Ll3/d$e;

    .line 322
    .line 323
    :cond_15
    iget-object v10, v10, Ll3/d$D;->H:Ljava/lang/Float;

    .line 324
    .line 325
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 326
    .line 327
    .line 328
    move-result v10

    .line 329
    invoke-virtual {v0, v10}, Ll3/e;->D(F)I

    .line 330
    .line 331
    .line 332
    move-result v10

    .line 333
    shl-int/lit8 v10, v10, 0x18

    .line 334
    .line 335
    iget v11, v11, Ll3/d$e;->a:I

    .line 336
    .line 337
    or-int/2addr v10, v11

    .line 338
    aput v10, v15, v4

    .line 339
    .line 340
    add-int/lit8 v4, v4, 0x1

    .line 341
    .line 342
    invoke-virtual/range {p0 .. p0}, Ll3/e;->V0()V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_9
.end method

.method public final m(Ll3/d$u;Landroid/graphics/Path;Landroid/graphics/Matrix;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p3, v0}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 25
    .line 26
    .line 27
    :cond_2
    new-instance v0, Ll3/e$c;

    .line 28
    .line 29
    iget-object v1, p1, Ll3/d$u;->o:Ll3/d$v;

    .line 30
    .line 31
    invoke-direct {v0, p0, v1}, Ll3/e$c;-><init>(Ll3/e;Ll3/d$v;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ll3/e$c;->f()Landroid/graphics/Path;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 39
    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ll3/e;->u(Landroid/graphics/Path;)Ll3/d$a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 47
    .line 48
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Ll3/e;->X()Landroid/graphics/Path$FillType;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0, p3}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final m0()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->h:Ljava/util/Stack;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ll3/e;->i:Ljava/util/Stack;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final n(Ll3/d$M;ZLandroid/graphics/Path;Landroid/graphics/Matrix;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Ll3/e;->F()V

    .line 10
    .line 11
    .line 12
    instance-of v1, p1, Ll3/d$d0;

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    check-cast p1, Ll3/d$d0;

    .line 19
    .line 20
    invoke-virtual {p0, p1, p3, p4}, Ll3/e;->p(Ll3/d$d0;Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    new-array p1, v0, [Ljava/lang/Object;

    .line 25
    .line 26
    const-string p2, "<use> elements inside a <clipPath> cannot reference another <use>"

    .line 27
    .line 28
    invoke-static {p2, p1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    instance-of p2, p1, Ll3/d$u;

    .line 33
    .line 34
    if-eqz p2, :cond_3

    .line 35
    .line 36
    check-cast p1, Ll3/d$u;

    .line 37
    .line 38
    invoke-virtual {p0, p1, p3, p4}, Ll3/e;->m(Ll3/d$u;Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    instance-of p2, p1, Ll3/d$V;

    .line 43
    .line 44
    if-eqz p2, :cond_4

    .line 45
    .line 46
    check-cast p1, Ll3/d$V;

    .line 47
    .line 48
    invoke-virtual {p0, p1, p3, p4}, Ll3/e;->o(Ll3/d$V;Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    instance-of p2, p1, Ll3/d$k;

    .line 53
    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    check-cast p1, Ll3/d$k;

    .line 57
    .line 58
    invoke-virtual {p0, p1, p3, p4}, Ll3/e;->l(Ll3/d$k;Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const/4 p2, 0x1

    .line 71
    new-array p2, p2, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p1, p2, v0

    .line 74
    .line 75
    const-string p1, "Invalid %s element found in clipPath definition"

    .line 76
    .line 77
    invoke-static {p1, p2}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {p0}, Ll3/e;->E()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final n0(Ll3/d$I;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/e;->h:Ljava/util/Stack;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ll3/e;->i:Ljava/util/Stack;

    .line 7
    .line 8
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getMatrix()Landroid/graphics/Matrix;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final o(Ll3/d$V;Landroid/graphics/Path;Landroid/graphics/Matrix;)V
    .locals 9

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p1, Ll3/d$V;->s:Landroid/graphics/Matrix;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p3, v0}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v0, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    iget-object v0, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ll3/d$o;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 47
    :goto_1
    iget-object v3, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 48
    .line 49
    if-eqz v3, :cond_5

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_4

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    iget-object v3, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Ll3/d$o;

    .line 65
    .line 66
    invoke-virtual {v3, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    goto :goto_3

    .line 71
    :cond_5
    :goto_2
    const/4 v3, 0x0

    .line 72
    :goto_3
    iget-object v4, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 73
    .line 74
    if-eqz v4, :cond_7

    .line 75
    .line 76
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_6

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    iget-object v4, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Ll3/d$o;

    .line 90
    .line 91
    invoke-virtual {v4, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    :goto_4
    const/4 v4, 0x0

    .line 97
    :goto_5
    iget-object v5, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 98
    .line 99
    if-eqz v5, :cond_9

    .line 100
    .line 101
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-nez v5, :cond_8

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_8
    iget-object v1, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ll3/d$o;

    .line 115
    .line 116
    invoke-virtual {v1, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    :cond_9
    :goto_6
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 121
    .line 122
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 123
    .line 124
    iget-object v2, v2, Ll3/d$D;->u:Ll3/d$D$e;

    .line 125
    .line 126
    sget-object v5, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 127
    .line 128
    if-eq v2, v5, :cond_b

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Ll3/e;->v(Ll3/d$X;)F

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 135
    .line 136
    iget-object v5, v5, Ll3/e$g;->a:Ll3/d$D;

    .line 137
    .line 138
    iget-object v5, v5, Ll3/d$D;->u:Ll3/d$D$e;

    .line 139
    .line 140
    sget-object v6, Ll3/d$D$e;->b:Ll3/d$D$e;

    .line 141
    .line 142
    if-ne v5, v6, :cond_a

    .line 143
    .line 144
    const/high16 v5, 0x40000000    # 2.0f

    .line 145
    .line 146
    div-float/2addr v2, v5

    .line 147
    :cond_a
    sub-float/2addr v0, v2

    .line 148
    :cond_b
    iget-object v2, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 149
    .line 150
    if-nez v2, :cond_c

    .line 151
    .line 152
    new-instance v2, Ll3/e$h;

    .line 153
    .line 154
    invoke-direct {v2, p0, v0, v3}, Ll3/e$h;-><init>(Ll3/e;FF)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, p1, v2}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 158
    .line 159
    .line 160
    new-instance v5, Ll3/d$a;

    .line 161
    .line 162
    iget-object v6, v2, Ll3/e$h;->d:Landroid/graphics/RectF;

    .line 163
    .line 164
    iget v7, v6, Landroid/graphics/RectF;->left:F

    .line 165
    .line 166
    iget v8, v6, Landroid/graphics/RectF;->top:F

    .line 167
    .line 168
    invoke-virtual {v6}, Landroid/graphics/RectF;->width()F

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    iget-object v2, v2, Ll3/e$h;->d:Landroid/graphics/RectF;

    .line 173
    .line 174
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    invoke-direct {v5, v7, v8, v6, v2}, Ll3/d$a;-><init>(FFFF)V

    .line 179
    .line 180
    .line 181
    iput-object v5, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 182
    .line 183
    :cond_c
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 184
    .line 185
    .line 186
    new-instance v2, Landroid/graphics/Path;

    .line 187
    .line 188
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance v5, Ll3/e$f;

    .line 192
    .line 193
    add-float/2addr v0, v4

    .line 194
    add-float/2addr v3, v1

    .line 195
    invoke-direct {v5, p0, v0, v3, v2}, Ll3/e$f;-><init>(Ll3/e;FFLandroid/graphics/Path;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, p1, v5}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Ll3/e;->X()Landroid/graphics/Path$FillType;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v2, p3}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 209
    .line 210
    .line 211
    return-void
.end method

.method public final o0(Ll3/d$J;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v1, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v1, v1, Ll3/d$D;->L:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, v0, Ll3/e$g;->i:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Ll3/e;->e:Ll3/d;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Ll3/e;->L()V

    .line 20
    .line 21
    .line 22
    check-cast v0, Ll3/d$r;

    .line 23
    .line 24
    invoke-virtual {p0, v0, p1}, Ll3/e;->N0(Ll3/d$r;Ll3/d$J;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ll3/e;->p0()Landroid/graphics/Bitmap;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Ll3/e;->j:Ljava/util/Stack;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/graphics/Canvas;

    .line 38
    .line 39
    iput-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 45
    .line 46
    new-instance v1, Landroid/graphics/Matrix;

    .line 47
    .line 48
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 55
    .line 56
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 57
    .line 58
    iget-object v1, v1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-virtual {v0, p1, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 70
    .line 71
    .line 72
    :cond_0
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final p(Ll3/d$d0;Landroid/graphics/Path;Landroid/graphics/Matrix;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 3
    .line 4
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v1, p1, Ll3/d$l;->o:Landroid/graphics/Matrix;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p3, v1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v1, p1, Ll3/d$M;->a:Ll3/d;

    .line 29
    .line 30
    iget-object v2, p1, Ll3/d$d0;->p:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    iget-object p1, p1, Ll3/d$d0;->p:Ljava/lang/String;

    .line 39
    .line 40
    const/4 p2, 0x1

    .line 41
    new-array p2, p2, [Ljava/lang/Object;

    .line 42
    .line 43
    aput-object p1, p2, v0

    .line 44
    .line 45
    const-string p1, "Use reference \'%s\' not found"

    .line 46
    .line 47
    invoke-static {p1, p2}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v1, v0, p2, p3}, Ll3/e;->n(Ll3/d$M;ZLandroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final p0()Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ll3/e;->k:Ljava/util/Stack;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/graphics/Bitmap;

    .line 10
    .line 11
    iget-object v2, v0, Ll3/e;->k:Ljava/util/Stack;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    move-object v11, v2

    .line 18
    check-cast v11, Landroid/graphics/Bitmap;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v12

    .line 24
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v13

    .line 28
    new-array v14, v12, [I

    .line 29
    .line 30
    new-array v15, v12, [I

    .line 31
    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    const/4 v10, 0x0

    .line 35
    :goto_0
    if-lt v10, v13, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 38
    .line 39
    .line 40
    return-object v11

    .line 41
    :cond_0
    const/4 v6, 0x0

    .line 42
    const/4 v9, 0x1

    .line 43
    const/4 v4, 0x0

    .line 44
    move-object v2, v1

    .line 45
    move-object v3, v14

    .line 46
    move v5, v12

    .line 47
    move v7, v10

    .line 48
    move v8, v12

    .line 49
    invoke-virtual/range {v2 .. v9}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 50
    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v2, 0x1

    .line 54
    const/4 v5, 0x0

    .line 55
    move-object v3, v11

    .line 56
    move-object v4, v15

    .line 57
    move v6, v12

    .line 58
    move v8, v10

    .line 59
    move v9, v12

    .line 60
    move/from16 v17, v10

    .line 61
    .line 62
    move v10, v2

    .line 63
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 64
    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    :goto_1
    if-lt v2, v12, :cond_1

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    const/4 v10, 0x1

    .line 71
    const/4 v5, 0x0

    .line 72
    move-object v3, v11

    .line 73
    move-object v4, v15

    .line 74
    move v6, v12

    .line 75
    move/from16 v8, v17

    .line 76
    .line 77
    move v9, v12

    .line 78
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 79
    .line 80
    .line 81
    add-int/lit8 v10, v17, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    aget v3, v14, v2

    .line 85
    .line 86
    and-int/lit16 v4, v3, 0xff

    .line 87
    .line 88
    shr-int/lit8 v5, v3, 0x8

    .line 89
    .line 90
    and-int/lit16 v5, v5, 0xff

    .line 91
    .line 92
    shr-int/lit8 v6, v3, 0x10

    .line 93
    .line 94
    and-int/lit16 v6, v6, 0xff

    .line 95
    .line 96
    shr-int/lit8 v3, v3, 0x18

    .line 97
    .line 98
    and-int/lit16 v3, v3, 0xff

    .line 99
    .line 100
    if-nez v3, :cond_2

    .line 101
    .line 102
    aput v16, v15, v2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    mul-int/lit16 v6, v6, 0x1b33

    .line 106
    .line 107
    mul-int/lit16 v5, v5, 0x5b92

    .line 108
    .line 109
    add-int/2addr v6, v5

    .line 110
    mul-int/lit16 v4, v4, 0x93a

    .line 111
    .line 112
    add-int/2addr v6, v4

    .line 113
    mul-int v6, v6, v3

    .line 114
    .line 115
    const v3, 0x7f8000

    .line 116
    .line 117
    .line 118
    div-int/2addr v6, v3

    .line 119
    aget v3, v15, v2

    .line 120
    .line 121
    shr-int/lit8 v4, v3, 0x18

    .line 122
    .line 123
    and-int/lit16 v4, v4, 0xff

    .line 124
    .line 125
    mul-int v4, v4, v6

    .line 126
    .line 127
    div-int/lit16 v4, v4, 0xff

    .line 128
    .line 129
    const v5, 0xffffff

    .line 130
    .line 131
    .line 132
    and-int/2addr v3, v5

    .line 133
    shl-int/lit8 v4, v4, 0x18

    .line 134
    .line 135
    or-int/2addr v3, v4

    .line 136
    aput v3, v15, v2

    .line 137
    .line 138
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 139
    .line 140
    goto :goto_1
.end method

.method public final q0(Ll3/d$M;Ll3/e$i;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, p1

    .line 3
    check-cast v1, Ll3/d$X;

    .line 4
    .line 5
    invoke-virtual {p2, v1}, Ll3/e$i;->a(Ll3/d$X;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    instance-of v1, p1, Ll3/d$Y;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 17
    .line 18
    .line 19
    check-cast p1, Ll3/d$Y;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ll3/e;->P0(Ll3/d$Y;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_9

    .line 28
    .line 29
    :cond_1
    instance-of v1, p1, Ll3/d$U;

    .line 30
    .line 31
    if-eqz v1, :cond_d

    .line 32
    .line 33
    const-string v1, "TSpan render"

    .line 34
    .line 35
    new-array v2, v0, [Ljava/lang/Object;

    .line 36
    .line 37
    invoke-static {v1, v2}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 41
    .line 42
    .line 43
    check-cast p1, Ll3/d$U;

    .line 44
    .line 45
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 46
    .line 47
    invoke-virtual {p0, v1, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_c

    .line 55
    .line 56
    instance-of v1, p2, Ll3/e$e;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    if-eqz v1, :cond_a

    .line 60
    .line 61
    iget-object v3, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 62
    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    iget-object v3, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ll3/d$o;

    .line 79
    .line 80
    invoke-virtual {v3, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    :goto_0
    move-object v3, p2

    .line 86
    check-cast v3, Ll3/e$e;

    .line 87
    .line 88
    iget v3, v3, Ll3/e$e;->b:F

    .line 89
    .line 90
    :goto_1
    iget-object v4, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 91
    .line 92
    if-eqz v4, :cond_5

    .line 93
    .line 94
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-nez v4, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    iget-object v4, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    check-cast v4, Ll3/d$o;

    .line 108
    .line 109
    invoke-virtual {v4, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    goto :goto_3

    .line 114
    :cond_5
    :goto_2
    move-object v4, p2

    .line 115
    check-cast v4, Ll3/e$e;

    .line 116
    .line 117
    iget v4, v4, Ll3/e$e;->c:F

    .line 118
    .line 119
    :goto_3
    iget-object v5, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 120
    .line 121
    if-eqz v5, :cond_7

    .line 122
    .line 123
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-nez v5, :cond_6

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_6
    iget-object v5, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    check-cast v5, Ll3/d$o;

    .line 137
    .line 138
    invoke-virtual {v5, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    goto :goto_5

    .line 143
    :cond_7
    :goto_4
    const/4 v5, 0x0

    .line 144
    :goto_5
    iget-object v6, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 145
    .line 146
    if-eqz v6, :cond_9

    .line 147
    .line 148
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    if-nez v6, :cond_8

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_8
    iget-object v2, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 156
    .line 157
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Ll3/d$o;

    .line 162
    .line 163
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    :cond_9
    :goto_6
    move v0, v2

    .line 168
    move v2, v3

    .line 169
    goto :goto_7

    .line 170
    :cond_a
    const/4 v0, 0x0

    .line 171
    const/4 v4, 0x0

    .line 172
    const/4 v5, 0x0

    .line 173
    :goto_7
    invoke-virtual {p1}, Ll3/d$U;->e()Ll3/d$a0;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    check-cast v3, Ll3/d$J;

    .line 178
    .line 179
    invoke-virtual {p0, v3}, Ll3/e;->z(Ll3/d$J;)V

    .line 180
    .line 181
    .line 182
    if-eqz v1, :cond_b

    .line 183
    .line 184
    move-object v1, p2

    .line 185
    check-cast v1, Ll3/e$e;

    .line 186
    .line 187
    add-float/2addr v2, v5

    .line 188
    iput v2, v1, Ll3/e$e;->b:F

    .line 189
    .line 190
    add-float/2addr v4, v0

    .line 191
    iput v4, v1, Ll3/e$e;->c:F

    .line 192
    .line 193
    :cond_b
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    invoke-virtual {p0, p1, p2}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 198
    .line 199
    .line 200
    if-eqz v0, :cond_c

    .line 201
    .line 202
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 203
    .line 204
    .line 205
    :cond_c
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 206
    .line 207
    .line 208
    goto :goto_9

    .line 209
    :cond_d
    instance-of v1, p1, Ll3/d$T;

    .line 210
    .line 211
    if-eqz v1, :cond_10

    .line 212
    .line 213
    invoke-virtual {p0}, Ll3/e;->W0()V

    .line 214
    .line 215
    .line 216
    move-object v1, p1

    .line 217
    check-cast v1, Ll3/d$T;

    .line 218
    .line 219
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 220
    .line 221
    invoke-virtual {p0, v2, v1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_f

    .line 229
    .line 230
    invoke-virtual {v1}, Ll3/d$T;->e()Ll3/d$a0;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    check-cast v2, Ll3/d$J;

    .line 235
    .line 236
    invoke-virtual {p0, v2}, Ll3/e;->z(Ll3/d$J;)V

    .line 237
    .line 238
    .line 239
    iget-object p1, p1, Ll3/d$M;->a:Ll3/d;

    .line 240
    .line 241
    iget-object v2, v1, Ll3/d$T;->o:Ljava/lang/String;

    .line 242
    .line 243
    invoke-virtual {p1, v2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    if-eqz p1, :cond_e

    .line 248
    .line 249
    instance-of v2, p1, Ll3/d$X;

    .line 250
    .line 251
    if-eqz v2, :cond_e

    .line 252
    .line 253
    new-instance v0, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    check-cast p1, Ll3/d$X;

    .line 259
    .line 260
    invoke-virtual {p0, p1, v0}, Ll3/e;->O(Ll3/d$X;Ljava/lang/StringBuilder;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    if-lez p1, :cond_f

    .line 268
    .line 269
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {p2, p1}, Ll3/e$i;->b(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    goto :goto_8

    .line 277
    :cond_e
    iget-object p1, v1, Ll3/d$T;->o:Ljava/lang/String;

    .line 278
    .line 279
    const/4 p2, 0x1

    .line 280
    new-array p2, p2, [Ljava/lang/Object;

    .line 281
    .line 282
    aput-object p1, p2, v0

    .line 283
    .line 284
    const-string p1, "Tref reference \'%s\' not found"

    .line 285
    .line 286
    invoke-static {p1, p2}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    :cond_f
    :goto_8
    invoke-virtual {p0}, Ll3/e;->V0()V

    .line 290
    .line 291
    .line 292
    :cond_10
    :goto_9
    return-void
.end method

.method public final r0()Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0}, Ll3/e;->Q0()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 11
    .line 12
    iget-object v3, p0, Ll3/e;->f:Ll3/e$g;

    .line 13
    .line 14
    iget-object v3, v3, Ll3/e$g;->a:Ll3/d$D;

    .line 15
    .line 16
    iget-object v3, v3, Ll3/d$D;->m:Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-virtual {p0, v3}, Ll3/e;->D(F)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x4

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-virtual {v2, v5, v3, v4}, Landroid/graphics/Canvas;->saveLayerAlpha(Landroid/graphics/RectF;II)I

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Ll3/e;->g:Ljava/util/Stack;

    .line 32
    .line 33
    iget-object v3, p0, Ll3/e;->f:Ll3/e$g;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 39
    .line 40
    invoke-virtual {v2}, Ll3/e$g;->clone()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ll3/e$g;

    .line 45
    .line 46
    iput-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 47
    .line 48
    iget-object v3, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 49
    .line 50
    iget-object v3, v3, Ll3/d$D;->L:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    iget-boolean v2, v2, Ll3/e$g;->i:Z

    .line 55
    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    iget-object v2, p0, Ll3/e;->e:Ll3/d;

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    instance-of v2, v2, Ll3/d$r;

    .line 67
    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    iget-object v1, p0, Ll3/e;->j:Ljava/util/Stack;

    .line 72
    .line 73
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Ll3/e;->L()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    :goto_0
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 83
    .line 84
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 85
    .line 86
    iget-object v2, v2, Ll3/d$D;->L:Ljava/lang/String;

    .line 87
    .line 88
    new-array v3, v0, [Ljava/lang/Object;

    .line 89
    .line 90
    aput-object v2, v3, v1

    .line 91
    .line 92
    const-string v1, "Mask reference \'%s\' not found"

    .line 93
    .line 94
    invoke-static {v1, v3}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object v1, p0, Ll3/e;->f:Ll3/e$g;

    .line 98
    .line 99
    iget-object v1, v1, Ll3/e$g;->a:Ll3/d$D;

    .line 100
    .line 101
    iput-object v5, v1, Ll3/d$D;->L:Ljava/lang/String;

    .line 102
    .line 103
    :cond_3
    :goto_1
    return v0
.end method

.method public final s(Ll3/d$p;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll3/d$p;",
            ")",
            "Ljava/util/List<",
            "Ll3/e$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Ll3/d$p;->o:Ll3/d$o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    move v4, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v4, 0x0

    .line 13
    :goto_0
    iget-object v0, p1, Ll3/d$p;->p:Ll3/d$o;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    move v5, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v5, 0x0

    .line 24
    :goto_1
    iget-object v0, p1, Ll3/d$p;->q:Ll3/d$o;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    move v8, v0

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    const/4 v8, 0x0

    .line 35
    :goto_2
    iget-object p1, p1, Ll3/d$p;->r:Ll3/d$o;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    move v9, v1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const/4 v9, 0x0

    .line 46
    :goto_3
    new-instance p1, Ljava/util/ArrayList;

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    new-instance v0, Ll3/e$b;

    .line 53
    .line 54
    sub-float v10, v8, v4

    .line 55
    .line 56
    sub-float v11, v9, v5

    .line 57
    .line 58
    move-object v2, v0

    .line 59
    move-object v3, p0

    .line 60
    move v6, v10

    .line 61
    move v7, v11

    .line 62
    invoke-direct/range {v2 .. v7}, Ll3/e$b;-><init>(Ll3/e;FFFF)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    new-instance v0, Ll3/e$b;

    .line 69
    .line 70
    move-object v6, v0

    .line 71
    move-object v7, p0

    .line 72
    invoke-direct/range {v6 .. v11}, Ll3/e$b;-><init>(Ll3/e;FFFF)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    return-object p1
.end method

.method public final s0(Ll3/d$c;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Circle render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Ll3/d$c;->q:Ll3/d$o;

    .line 10
    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    invoke-virtual {v0}, Ll3/d$o;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 21
    .line 22
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->g0(Ll3/d$c;)Landroid/graphics/Path;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 66
    .line 67
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 68
    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 75
    .line 76
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    if-eqz v1, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    :goto_0
    return-void
.end method

.method public final t(Ll3/d$y;)Ljava/util/List;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll3/d$y;",
            ")",
            "Ljava/util/List<",
            "Ll3/e$b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v1, v0, Ll3/d$y;->o:[F

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    const/4 v2, 0x2

    .line 7
    if-ge v1, v2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v10, Ll3/e$b;

    .line 17
    .line 18
    iget-object v4, v0, Ll3/d$y;->o:[F

    .line 19
    .line 20
    const/4 v11, 0x0

    .line 21
    aget v6, v4, v11

    .line 22
    .line 23
    const/4 v12, 0x1

    .line 24
    aget v7, v4, v12

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    move-object v4, v10

    .line 29
    move-object/from16 v5, p0

    .line 30
    .line 31
    invoke-direct/range {v4 .. v9}, Ll3/e$b;-><init>(Ll3/e;FFFF)V

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    :goto_0
    if-lt v2, v1, :cond_3

    .line 37
    .line 38
    instance-of v1, v0, Ll3/d$z;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v0, v0, Ll3/d$y;->o:[F

    .line 43
    .line 44
    aget v15, v0, v11

    .line 45
    .line 46
    cmpl-float v1, v4, v15

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    aget v0, v0, v12

    .line 51
    .line 52
    cmpl-float v1, v5, v0

    .line 53
    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v10, v15, v0}, Ll3/e$b;->a(FF)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    new-instance v1, Ll3/e$b;

    .line 63
    .line 64
    iget v2, v10, Ll3/e$b;->a:F

    .line 65
    .line 66
    sub-float v17, v15, v2

    .line 67
    .line 68
    iget v2, v10, Ll3/e$b;->b:F

    .line 69
    .line 70
    sub-float v18, v0, v2

    .line 71
    .line 72
    move-object v13, v1

    .line 73
    move-object/from16 v14, p0

    .line 74
    .line 75
    move/from16 v16, v0

    .line 76
    .line 77
    invoke-direct/range {v13 .. v18}, Ll3/e$b;-><init>(Ll3/e;FFFF)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ll3/e$b;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Ll3/e$b;->b(Ll3/e$b;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    invoke-interface {v3, v11, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    :goto_1
    return-object v3

    .line 100
    :cond_3
    iget-object v4, v0, Ll3/d$y;->o:[F

    .line 101
    .line 102
    aget v5, v4, v2

    .line 103
    .line 104
    add-int/lit8 v6, v2, 0x1

    .line 105
    .line 106
    aget v4, v4, v6

    .line 107
    .line 108
    invoke-virtual {v10, v5, v4}, Ll3/e$b;->a(FF)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    new-instance v6, Ll3/e$b;

    .line 115
    .line 116
    iget v7, v10, Ll3/e$b;->a:F

    .line 117
    .line 118
    sub-float v17, v5, v7

    .line 119
    .line 120
    iget v7, v10, Ll3/e$b;->b:F

    .line 121
    .line 122
    sub-float v18, v4, v7

    .line 123
    .line 124
    move-object v13, v6

    .line 125
    move-object/from16 v14, p0

    .line 126
    .line 127
    move v15, v5

    .line 128
    move/from16 v16, v4

    .line 129
    .line 130
    invoke-direct/range {v13 .. v18}, Ll3/e$b;-><init>(Ll3/e;FFFF)V

    .line 131
    .line 132
    .line 133
    add-int/lit8 v2, v2, 0x2

    .line 134
    .line 135
    move-object v10, v6

    .line 136
    move/from16 v19, v5

    .line 137
    .line 138
    move v5, v4

    .line 139
    move/from16 v4, v19

    .line 140
    .line 141
    goto :goto_0
.end method

.method public final t0(Ll3/d$h;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Ellipse render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Ll3/d$h;->q:Ll3/d$o;

    .line 10
    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    iget-object v1, p1, Ll3/d$h;->r:Ll3/d$o;

    .line 14
    .line 15
    if-eqz v1, :cond_6

    .line 16
    .line 17
    invoke-virtual {v0}, Ll3/d$o;->i()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_6

    .line 22
    .line 23
    iget-object v0, p1, Ll3/d$h;->r:Ll3/d$o;

    .line 24
    .line 25
    invoke-virtual {v0}, Ll3/d$o;->i()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 33
    .line 34
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->h0(Ll3/d$h;)Landroid/graphics/Path;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 78
    .line 79
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 80
    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 87
    .line 88
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 89
    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    if-eqz v1, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_0
    return-void
.end method

.method public final u(Landroid/graphics/Path;)Ll3/d$a;
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Ll3/d$a;

    .line 11
    .line 12
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 13
    .line 14
    iget v2, v0, Landroid/graphics/RectF;->top:F

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-direct {p1, v1, v2, v3, v0}, Ll3/d$a;-><init>(FFFF)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public final u0(Ll3/d$l;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Group render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p1, Ll3/d$l;->o:Landroid/graphics/Matrix;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {p0, p1, v1}, Ll3/e;->J0(Ll3/d$I;Z)V

    .line 39
    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final v(Ll3/d$X;)F
    .locals 2

    .line 1
    new-instance v0, Ll3/e$j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ll3/e$j;-><init>(Ll3/e;Ll3/e$j;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Ll3/e;->M(Ll3/d$X;Ll3/e$i;)V

    .line 8
    .line 9
    .line 10
    iget p1, v0, Ll3/e$j;->b:F

    .line 11
    .line 12
    return p1
.end method

.method public final v0(Ll3/d$n;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "Image render"

    .line 5
    .line 6
    invoke-static {v2, v1}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p1, Ll3/d$n;->s:Ll3/d$o;

    .line 10
    .line 11
    if-eqz v1, :cond_c

    .line 12
    .line 13
    invoke-virtual {v1}, Ll3/d$o;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_c

    .line 18
    .line 19
    iget-object v1, p1, Ll3/d$n;->t:Ll3/d$o;

    .line 20
    .line 21
    if-eqz v1, :cond_c

    .line 22
    .line 23
    invoke-virtual {v1}, Ll3/d$o;->i()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    iget-object v1, p1, Ll3/d$n;->p:Ljava/lang/String;

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v2, p1, Ll3/d$O;->o:Ll3/c;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object v2, Ll3/c;->e:Ll3/c;

    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0, v1}, Ll3/e;->A(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_4

    .line 48
    .line 49
    iget-object v1, p0, Ll3/e;->e:Ll3/d;

    .line 50
    .line 51
    invoke-virtual {v1}, Ll3/d;->q()Ll3/f;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-nez v1, :cond_3

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    iget-object v3, p1, Ll3/d$n;->p:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ll3/f;->c(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :cond_4
    if-nez v1, :cond_5

    .line 65
    .line 66
    iget-object p1, p1, Ll3/d$n;->p:Ljava/lang/String;

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    new-array v1, v1, [Ljava/lang/Object;

    .line 70
    .line 71
    aput-object p1, v1, v0

    .line 72
    .line 73
    const-string p1, "Could not locate image \'%s\'"

    .line 74
    .line 75
    invoke-static {p1, v1}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_5
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 80
    .line 81
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_6

    .line 89
    .line 90
    return-void

    .line 91
    :cond_6
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_7

    .line 96
    .line 97
    return-void

    .line 98
    :cond_7
    iget-object v0, p1, Ll3/d$n;->u:Landroid/graphics/Matrix;

    .line 99
    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    iget-object v3, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 103
    .line 104
    invoke-virtual {v3, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 105
    .line 106
    .line 107
    :cond_8
    iget-object v0, p1, Ll3/d$n;->q:Ll3/d$o;

    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    if-eqz v0, :cond_9

    .line 111
    .line 112
    invoke-virtual {v0, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    goto :goto_1

    .line 117
    :cond_9
    const/4 v0, 0x0

    .line 118
    :goto_1
    iget-object v4, p1, Ll3/d$n;->r:Ll3/d$o;

    .line 119
    .line 120
    if-eqz v4, :cond_a

    .line 121
    .line 122
    invoke-virtual {v4, p0}, Ll3/d$o;->g(Ll3/e;)F

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    goto :goto_2

    .line 127
    :cond_a
    const/4 v4, 0x0

    .line 128
    :goto_2
    iget-object v5, p1, Ll3/d$n;->s:Ll3/d$o;

    .line 129
    .line 130
    invoke-virtual {v5, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    iget-object v6, p1, Ll3/d$n;->t:Ll3/d$o;

    .line 135
    .line 136
    invoke-virtual {v6, p0}, Ll3/d$o;->f(Ll3/e;)F

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    iget-object v7, p0, Ll3/e;->f:Ll3/e$g;

    .line 141
    .line 142
    new-instance v8, Ll3/d$a;

    .line 143
    .line 144
    invoke-direct {v8, v0, v4, v5, v6}, Ll3/d$a;-><init>(FFFF)V

    .line 145
    .line 146
    .line 147
    iput-object v8, v7, Ll3/e$g;->f:Ll3/d$a;

    .line 148
    .line 149
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 150
    .line 151
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 152
    .line 153
    iget-object v0, v0, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_b

    .line 160
    .line 161
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 162
    .line 163
    iget-object v0, v0, Ll3/e$g;->f:Ll3/d$a;

    .line 164
    .line 165
    iget v4, v0, Ll3/d$a;->a:F

    .line 166
    .line 167
    iget v5, v0, Ll3/d$a;->b:F

    .line 168
    .line 169
    iget v6, v0, Ll3/d$a;->c:F

    .line 170
    .line 171
    iget v0, v0, Ll3/d$a;->d:F

    .line 172
    .line 173
    invoke-virtual {p0, v4, v5, v6, v0}, Ll3/e;->S0(FFFF)V

    .line 174
    .line 175
    .line 176
    :cond_b
    new-instance v0, Ll3/d$a;

    .line 177
    .line 178
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    int-to-float v4, v4

    .line 183
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    int-to-float v5, v5

    .line 188
    invoke-direct {v0, v3, v3, v4, v5}, Ll3/d$a;-><init>(FFFF)V

    .line 189
    .line 190
    .line 191
    iput-object v0, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 192
    .line 193
    iget-object v4, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 194
    .line 195
    iget-object v5, p0, Ll3/e;->f:Ll3/e$g;

    .line 196
    .line 197
    iget-object v5, v5, Ll3/e$g;->f:Ll3/d$a;

    .line 198
    .line 199
    invoke-virtual {p0, v5, v0, v2}, Ll3/e;->w(Ll3/d$a;Ll3/d$a;Ll3/c;)Landroid/graphics/Matrix;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v4, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    invoke-virtual {p0}, Ll3/e;->b1()V

    .line 217
    .line 218
    .line 219
    iget-object v2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 220
    .line 221
    iget-object v4, p0, Ll3/e;->f:Ll3/e$g;

    .line 222
    .line 223
    iget-object v4, v4, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 224
    .line 225
    invoke-virtual {v2, v1, v3, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 226
    .line 227
    .line 228
    if-eqz v0, :cond_c

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 231
    .line 232
    .line 233
    :cond_c
    :goto_3
    return-void
.end method

.method public final w(Ll3/d$a;Ll3/d$a;Ll3/c;)Landroid/graphics/Matrix;
    .locals 9

    .line 1
    new-instance v0, Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_5

    .line 7
    .line 8
    invoke-virtual {p3}, Ll3/c;->a()Ll3/c$a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_0
    iget v1, p1, Ll3/d$a;->c:F

    .line 17
    .line 18
    iget v2, p2, Ll3/d$a;->c:F

    .line 19
    .line 20
    div-float/2addr v1, v2

    .line 21
    iget v2, p1, Ll3/d$a;->d:F

    .line 22
    .line 23
    iget v3, p2, Ll3/d$a;->d:F

    .line 24
    .line 25
    div-float/2addr v2, v3

    .line 26
    iget v3, p2, Ll3/d$a;->a:F

    .line 27
    .line 28
    neg-float v3, v3

    .line 29
    iget v4, p2, Ll3/d$a;->b:F

    .line 30
    .line 31
    neg-float v4, v4

    .line 32
    sget-object v5, Ll3/c;->d:Ll3/c;

    .line 33
    .line 34
    invoke-virtual {p3, v5}, Ll3/c;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    iget p2, p1, Ll3/d$a;->a:F

    .line 41
    .line 42
    iget p1, p1, Ll3/d$a;->b:F

    .line 43
    .line 44
    invoke-virtual {v0, p2, p1}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_1
    invoke-virtual {p3}, Ll3/c;->b()Ll3/c$b;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    sget-object v6, Ll3/c$b;->b:Ll3/c$b;

    .line 59
    .line 60
    if-ne v5, v6, :cond_2

    .line 61
    .line 62
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    :goto_0
    iget v2, p1, Ll3/d$a;->c:F

    .line 72
    .line 73
    div-float/2addr v2, v1

    .line 74
    iget v5, p1, Ll3/d$a;->d:F

    .line 75
    .line 76
    div-float/2addr v5, v1

    .line 77
    invoke-static {}, Ll3/e;->a()[I

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {p3}, Ll3/c;->a()Ll3/c$a;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    aget v6, v6, v7

    .line 90
    .line 91
    const/4 v7, 0x3

    .line 92
    const/high16 v8, 0x40000000    # 2.0f

    .line 93
    .line 94
    if-eq v6, v7, :cond_4

    .line 95
    .line 96
    const/4 v7, 0x4

    .line 97
    if-eq v6, v7, :cond_3

    .line 98
    .line 99
    const/4 v7, 0x6

    .line 100
    if-eq v6, v7, :cond_4

    .line 101
    .line 102
    const/4 v7, 0x7

    .line 103
    if-eq v6, v7, :cond_3

    .line 104
    .line 105
    const/16 v7, 0x9

    .line 106
    .line 107
    if-eq v6, v7, :cond_4

    .line 108
    .line 109
    const/16 v7, 0xa

    .line 110
    .line 111
    if-eq v6, v7, :cond_3

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    iget v6, p2, Ll3/d$a;->c:F

    .line 115
    .line 116
    sub-float/2addr v6, v2

    .line 117
    :goto_1
    sub-float/2addr v3, v6

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    iget v6, p2, Ll3/d$a;->c:F

    .line 120
    .line 121
    sub-float/2addr v6, v2

    .line 122
    div-float/2addr v6, v8

    .line 123
    goto :goto_1

    .line 124
    :goto_2
    invoke-static {}, Ll3/e;->a()[I

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {p3}, Ll3/c;->a()Ll3/c$a;

    .line 129
    .line 130
    .line 131
    move-result-object p3

    .line 132
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    aget p3, v2, p3

    .line 137
    .line 138
    packed-switch p3, :pswitch_data_0

    .line 139
    .line 140
    .line 141
    goto :goto_4

    .line 142
    :pswitch_0
    iget p2, p2, Ll3/d$a;->d:F

    .line 143
    .line 144
    sub-float/2addr p2, v5

    .line 145
    :goto_3
    sub-float/2addr v4, p2

    .line 146
    goto :goto_4

    .line 147
    :pswitch_1
    iget p2, p2, Ll3/d$a;->d:F

    .line 148
    .line 149
    sub-float/2addr p2, v5

    .line 150
    div-float/2addr p2, v8

    .line 151
    goto :goto_3

    .line 152
    :goto_4
    iget p2, p1, Ll3/d$a;->a:F

    .line 153
    .line 154
    iget p1, p1, Ll3/d$a;->b:F

    .line 155
    .line 156
    invoke-virtual {v0, p2, p1}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 163
    .line 164
    .line 165
    :cond_5
    :goto_5
    return-object v0

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final w0(Ll3/d$p;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Line render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 29
    .line 30
    iget-boolean v0, v0, Ll3/e$g;->c:Z

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-virtual {p0, p1}, Ll3/e;->i0(Ll3/d$p;)Landroid/graphics/Path;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Ll3/e;->M0(Ll3/d$k;)V

    .line 65
    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    return-void
.end method

.method public final x(Ll3/d$J;)V
    .locals 1

    .line 1
    iget-object v0, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ll3/e;->y(Ll3/d$J;Ll3/d$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x0(Ll3/d$u;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Path render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 29
    .line 30
    iget-boolean v1, v0, Ll3/e$g;->c:Z

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    iget-boolean v0, v0, Ll3/e$g;->b:Z

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    new-instance v0, Ll3/e$c;

    .line 49
    .line 50
    iget-object v1, p1, Ll3/d$u;->o:Ll3/d$v;

    .line 51
    .line 52
    invoke-direct {v0, p0, v1}, Ll3/e$c;-><init>(Ll3/e;Ll3/d$v;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ll3/e$c;->f()Landroid/graphics/Path;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 60
    .line 61
    if-nez v1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Ll3/e;->u(Landroid/graphics/Path;)Ll3/d$a;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iput-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 68
    .line 69
    :cond_4
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 83
    .line 84
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, Ll3/e;->c0()Landroid/graphics/Path$FillType;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v0, v2}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 99
    .line 100
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 101
    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 105
    .line 106
    .line 107
    :cond_6
    invoke-virtual {p0, p1}, Ll3/e;->M0(Ll3/d$k;)V

    .line 108
    .line 109
    .line 110
    if-eqz v1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 113
    .line 114
    .line 115
    :cond_7
    return-void
.end method

.method public final y(Ll3/d$J;Ll3/d$a;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 4
    .line 5
    iget-object v2, v2, Ll3/e$g;->a:Ll3/d$D;

    .line 6
    .line 7
    iget-object v2, v2, Ll3/d$D;->I:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v3, p1, Ll3/d$M;->a:Ll3/d;

    .line 13
    .line 14
    invoke-virtual {v3, v2}, Ll3/d;->J(Ljava/lang/String;)Ll3/d$M;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 21
    .line 22
    iget-object p1, p1, Ll3/e$g;->a:Ll3/d$D;

    .line 23
    .line 24
    iget-object p1, p1, Ll3/d$D;->I:Ljava/lang/String;

    .line 25
    .line 26
    new-array p2, v1, [Ljava/lang/Object;

    .line 27
    .line 28
    aput-object p1, p2, v0

    .line 29
    .line 30
    const-string p1, "ClipPath reference \'%s\' not found"

    .line 31
    .line 32
    invoke-static {p1, p2}, Ll3/e;->N(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    check-cast v2, Ll3/d$d;

    .line 37
    .line 38
    iget-object v3, v2, Ll3/d$G;->i:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 47
    .line 48
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    iget-object v3, v2, Ll3/d$d;->p:Ljava/lang/Boolean;

    .line 53
    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-nez v3, :cond_3

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const/4 v3, 0x1

    .line 65
    :goto_0
    instance-of v4, p1, Ll3/d$l;

    .line 66
    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    if-nez v3, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-array p2, v1, [Ljava/lang/Object;

    .line 80
    .line 81
    aput-object p1, p2, v0

    .line 82
    .line 83
    const-string p1, "<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)"

    .line 84
    .line 85
    invoke-static {p1, p2}, Ll3/e;->d1(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_4
    invoke-virtual {p0}, Ll3/e;->F()V

    .line 90
    .line 91
    .line 92
    if-nez v3, :cond_5

    .line 93
    .line 94
    new-instance p1, Landroid/graphics/Matrix;

    .line 95
    .line 96
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 97
    .line 98
    .line 99
    iget v0, p2, Ll3/d$a;->a:F

    .line 100
    .line 101
    iget v3, p2, Ll3/d$a;->b:F

    .line 102
    .line 103
    invoke-virtual {p1, v0, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 104
    .line 105
    .line 106
    iget v0, p2, Ll3/d$a;->c:F

    .line 107
    .line 108
    iget p2, p2, Ll3/d$a;->d:F

    .line 109
    .line 110
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 111
    .line 112
    .line 113
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-object p1, v2, Ll3/d$l;->o:Landroid/graphics/Matrix;

    .line 119
    .line 120
    if-eqz p1, :cond_6

    .line 121
    .line 122
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 123
    .line 124
    invoke-virtual {p2, p1}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    invoke-virtual {p0, v2}, Ll3/e;->U(Ll3/d$M;)Ll3/e$g;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, Ll3/e;->f:Ll3/e$g;

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Ll3/e;->x(Ll3/d$J;)V

    .line 134
    .line 135
    .line 136
    new-instance p1, Landroid/graphics/Path;

    .line 137
    .line 138
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 139
    .line 140
    .line 141
    iget-object p2, v2, Ll3/d$G;->i:Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_7

    .line 152
    .line 153
    iget-object p2, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 154
    .line 155
    invoke-virtual {p2, p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Ll3/e;->E()V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_7
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    check-cast v0, Ll3/d$M;

    .line 167
    .line 168
    new-instance v2, Landroid/graphics/Matrix;

    .line 169
    .line 170
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0, v1, p1, v2}, Ll3/e;->n(Ll3/d$M;ZLandroid/graphics/Path;Landroid/graphics/Matrix;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1
.end method

.method public final y0(Ll3/d$y;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "PolyLine render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 29
    .line 30
    iget-boolean v1, v0, Ll3/e$g;->c:Z

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    iget-boolean v0, v0, Ll3/e$g;->b:Z

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p1, Ll3/d$y;->o:[F

    .line 49
    .line 50
    array-length v0, v0

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ge v0, v1, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    invoke-virtual {p0, p1}, Ll3/e;->j0(Ll3/d$y;)Landroid/graphics/Path;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 73
    .line 74
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 75
    .line 76
    if-eqz v2, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 82
    .line 83
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 84
    .line 85
    if-eqz v2, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    invoke-virtual {p0, p1}, Ll3/e;->M0(Ll3/d$k;)V

    .line 91
    .line 92
    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 96
    .line 97
    .line 98
    :cond_7
    return-void
.end method

.method public final z(Ll3/d$J;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 2
    .line 3
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 4
    .line 5
    iget-object v0, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 6
    .line 7
    instance-of v1, v0, Ll3/d$t;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 12
    .line 13
    check-cast v0, Ll3/d$t;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {p0, v2, v1, v0}, Ll3/e;->H(ZLl3/d$a;Ll3/d$t;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 20
    .line 21
    iget-object v0, v0, Ll3/e$g;->a:Ll3/d$D;

    .line 22
    .line 23
    iget-object v0, v0, Ll3/d$D;->e:Ll3/d$N;

    .line 24
    .line 25
    instance-of v1, v0, Ll3/d$t;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iget-object p1, p1, Ll3/d$J;->h:Ll3/d$a;

    .line 30
    .line 31
    check-cast v0, Ll3/d$t;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p0, v1, p1, v0}, Ll3/e;->H(ZLl3/d$a;Ll3/d$t;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final z0(Ll3/d$z;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Polygon render"

    .line 5
    .line 6
    invoke-static {v1, v0}, Ll3/e;->G(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Ll3/e;->a1(Ll3/e$g;Ll3/d$K;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ll3/e;->I()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Ll3/e;->c1()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Ll3/e;->f:Ll3/e$g;

    .line 29
    .line 30
    iget-boolean v1, v0, Ll3/e$g;->c:Z

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    iget-boolean v0, v0, Ll3/e$g;->b:Z

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, p1, Ll3/d$k;->n:Landroid/graphics/Matrix;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-object v1, p0, Ll3/e;->a:Landroid/graphics/Canvas;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p1, Ll3/d$y;->o:[F

    .line 49
    .line 50
    array-length v0, v0

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ge v0, v1, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    invoke-virtual {p0, p1}, Ll3/e;->j0(Ll3/d$y;)Landroid/graphics/Path;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, p1}, Ll3/e;->Y0(Ll3/d$J;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Ll3/e;->z(Ll3/d$J;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p1}, Ll3/e;->x(Ll3/d$J;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Ll3/e;->r0()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 73
    .line 74
    iget-boolean v2, v2, Ll3/e$g;->b:Z

    .line 75
    .line 76
    if-eqz v2, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, Ll3/e;->J(Ll3/d$J;Landroid/graphics/Path;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    iget-object v2, p0, Ll3/e;->f:Ll3/e$g;

    .line 82
    .line 83
    iget-boolean v2, v2, Ll3/e$g;->c:Z

    .line 84
    .line 85
    if-eqz v2, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Ll3/e;->K(Landroid/graphics/Path;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    invoke-virtual {p0, p1}, Ll3/e;->M0(Ll3/d$k;)V

    .line 91
    .line 92
    .line 93
    if-eqz v1, :cond_7

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Ll3/e;->o0(Ll3/d$J;)V

    .line 96
    .line 97
    .line 98
    :cond_7
    return-void
.end method
