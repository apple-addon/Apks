.class public Ll3/d$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "o"
.end annotation


# static fields
.field public static synthetic c:[I


# instance fields
.field public a:F

.field public b:Ll3/d$c0;


# direct methods
.method public constructor <init>(F)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Ll3/d$o;->a:F

    .line 8
    sget-object v0, Ll3/d$c0;->a:Ll3/d$c0;

    .line 9
    iput p1, p0, Ll3/d$o;->a:F

    .line 10
    iput-object v0, p0, Ll3/d$o;->b:Ll3/d$c0;

    return-void
.end method

.method public constructor <init>(FLl3/d$c0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Ll3/d$o;->a:F

    .line 3
    sget-object v0, Ll3/d$c0;->a:Ll3/d$c0;

    .line 4
    iput p1, p0, Ll3/d$o;->a:F

    .line 5
    iput-object p2, p0, Ll3/d$o;->b:Ll3/d$c0;

    return-void
.end method

.method public static synthetic a()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/d$o;->c:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/d$c0;->values()[Ll3/d$c0;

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
    sget-object v1, Ll3/d$c0;->e:Ll3/d$c0;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x5

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/d$c0;->b:Ll3/d$c0;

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
    sget-object v1, Ll3/d$c0;->c:Ll3/d$c0;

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
    :try_start_3
    sget-object v1, Ll3/d$c0;->d:Ll3/d$c0;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x4

    .line 47
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 48
    .line 49
    :catch_3
    :try_start_4
    sget-object v1, Ll3/d$c0;->f:Ll3/d$c0;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x6

    .line 56
    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 57
    .line 58
    :catch_4
    :try_start_5
    sget-object v1, Ll3/d$c0;->h:Ll3/d$c0;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    const/16 v2, 0x8

    .line 65
    .line 66
    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 67
    .line 68
    :catch_5
    :try_start_6
    sget-object v1, Ll3/d$c0;->i:Ll3/d$c0;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const/16 v2, 0x9

    .line 75
    .line 76
    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 77
    .line 78
    :catch_6
    :try_start_7
    sget-object v1, Ll3/d$c0;->g:Ll3/d$c0;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/4 v2, 0x7

    .line 85
    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 86
    .line 87
    :catch_7
    :try_start_8
    sget-object v1, Ll3/d$c0;->a:Ll3/d$c0;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    const/4 v2, 0x1

    .line 94
    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 95
    .line 96
    :catch_8
    sput-object v0, Ll3/d$o;->c:[I

    .line 97
    .line 98
    return-object v0
.end method


# virtual methods
.method public b()F
    .locals 1

    .line 1
    iget v0, p0, Ll3/d$o;->a:F

    .line 2
    .line 3
    return v0
.end method

.method public c(F)F
    .locals 2

    .line 1
    invoke-static {}, Ll3/d$o;->a()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    iget p1, p0, Ll3/d$o;->a:F

    .line 20
    .line 21
    return p1

    .line 22
    :pswitch_0
    iget v0, p0, Ll3/d$o;->a:F

    .line 23
    .line 24
    mul-float v0, v0, p1

    .line 25
    .line 26
    const/high16 p1, 0x40c00000    # 6.0f

    .line 27
    .line 28
    div-float/2addr v0, p1

    .line 29
    return v0

    .line 30
    :pswitch_1
    iget v0, p0, Ll3/d$o;->a:F

    .line 31
    .line 32
    mul-float v0, v0, p1

    .line 33
    .line 34
    const/high16 p1, 0x42900000    # 72.0f

    .line 35
    .line 36
    div-float/2addr v0, p1

    .line 37
    return v0

    .line 38
    :pswitch_2
    iget v0, p0, Ll3/d$o;->a:F

    .line 39
    .line 40
    mul-float v0, v0, p1

    .line 41
    .line 42
    const p1, 0x41cb3333    # 25.4f

    .line 43
    .line 44
    .line 45
    div-float/2addr v0, p1

    .line 46
    return v0

    .line 47
    :pswitch_3
    iget v0, p0, Ll3/d$o;->a:F

    .line 48
    .line 49
    mul-float v0, v0, p1

    .line 50
    .line 51
    const p1, 0x40228f5c    # 2.54f

    .line 52
    .line 53
    .line 54
    div-float/2addr v0, p1

    .line 55
    return v0

    .line 56
    :pswitch_4
    iget v0, p0, Ll3/d$o;->a:F

    .line 57
    .line 58
    mul-float v0, v0, p1

    .line 59
    .line 60
    return v0

    .line 61
    :cond_0
    iget p1, p0, Ll3/d$o;->a:F

    .line 62
    .line 63
    return p1

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(Ll3/e;)F
    .locals 6

    .line 1
    iget-object v0, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 2
    .line 3
    sget-object v1, Ll3/d$c0;->i:Ll3/d$c0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Ll3/e;->a0()Ll3/d$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget p1, p0, Ll3/d$o;->a:F

    .line 14
    .line 15
    return p1

    .line 16
    :cond_0
    iget v0, p1, Ll3/d$a;->c:F

    .line 17
    .line 18
    iget p1, p1, Ll3/d$a;->d:F

    .line 19
    .line 20
    const/high16 v1, 0x42c80000    # 100.0f

    .line 21
    .line 22
    cmpl-float v2, v0, p1

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget p1, p0, Ll3/d$o;->a:F

    .line 27
    .line 28
    mul-float p1, p1, v0

    .line 29
    .line 30
    div-float/2addr p1, v1

    .line 31
    return p1

    .line 32
    :cond_1
    mul-float v0, v0, v0

    .line 33
    .line 34
    mul-float p1, p1, p1

    .line 35
    .line 36
    add-float/2addr v0, p1

    .line 37
    float-to-double v2, v0

    .line 38
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    const-wide v4, 0x3ff6a09e667f3bccL    # 1.414213562373095

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    div-double/2addr v2, v4

    .line 48
    double-to-float p1, v2

    .line 49
    iget v0, p0, Ll3/d$o;->a:F

    .line 50
    .line 51
    mul-float v0, v0, p1

    .line 52
    .line 53
    div-float/2addr v0, v1

    .line 54
    return v0

    .line 55
    :cond_2
    invoke-virtual {p0, p1}, Ll3/d$o;->f(Ll3/e;)F

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method public e(Ll3/e;F)F
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 2
    .line 3
    sget-object v1, Ll3/d$c0;->i:Ll3/d$c0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget p1, p0, Ll3/d$o;->a:F

    .line 8
    .line 9
    mul-float p1, p1, p2

    .line 10
    .line 11
    const/high16 p2, 0x42c80000    # 100.0f

    .line 12
    .line 13
    div-float/2addr p1, p2

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Ll3/d$o;->f(Ll3/e;)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public f(Ll3/e;)F
    .locals 2

    .line 1
    invoke-static {}, Ll3/d$o;->a()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    iget p1, p0, Ll3/d$o;->a:F

    .line 17
    .line 18
    return p1

    .line 19
    :pswitch_0
    invoke-virtual {p1}, Ll3/e;->a0()Ll3/d$a;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    iget p1, p0, Ll3/d$o;->a:F

    .line 26
    .line 27
    return p1

    .line 28
    :cond_0
    iget v0, p0, Ll3/d$o;->a:F

    .line 29
    .line 30
    iget p1, p1, Ll3/d$a;->c:F

    .line 31
    .line 32
    mul-float v0, v0, p1

    .line 33
    .line 34
    const/high16 p1, 0x42c80000    # 100.0f

    .line 35
    .line 36
    div-float/2addr v0, p1

    .line 37
    return v0

    .line 38
    :pswitch_1
    iget v0, p0, Ll3/d$o;->a:F

    .line 39
    .line 40
    invoke-virtual {p1}, Ll3/e;->b0()F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    mul-float v0, v0, p1

    .line 45
    .line 46
    const/high16 p1, 0x40c00000    # 6.0f

    .line 47
    .line 48
    div-float/2addr v0, p1

    .line 49
    return v0

    .line 50
    :pswitch_2
    iget v0, p0, Ll3/d$o;->a:F

    .line 51
    .line 52
    invoke-virtual {p1}, Ll3/e;->b0()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    mul-float v0, v0, p1

    .line 57
    .line 58
    const/high16 p1, 0x42900000    # 72.0f

    .line 59
    .line 60
    div-float/2addr v0, p1

    .line 61
    return v0

    .line 62
    :pswitch_3
    iget v0, p0, Ll3/d$o;->a:F

    .line 63
    .line 64
    invoke-virtual {p1}, Ll3/e;->b0()F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    mul-float v0, v0, p1

    .line 69
    .line 70
    const p1, 0x41cb3333    # 25.4f

    .line 71
    .line 72
    .line 73
    div-float/2addr v0, p1

    .line 74
    return v0

    .line 75
    :pswitch_4
    iget v0, p0, Ll3/d$o;->a:F

    .line 76
    .line 77
    invoke-virtual {p1}, Ll3/e;->b0()F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    mul-float v0, v0, p1

    .line 82
    .line 83
    const p1, 0x40228f5c    # 2.54f

    .line 84
    .line 85
    .line 86
    div-float/2addr v0, p1

    .line 87
    return v0

    .line 88
    :pswitch_5
    iget v0, p0, Ll3/d$o;->a:F

    .line 89
    .line 90
    invoke-virtual {p1}, Ll3/e;->b0()F

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    mul-float v0, v0, p1

    .line 95
    .line 96
    return v0

    .line 97
    :pswitch_6
    iget v0, p0, Ll3/d$o;->a:F

    .line 98
    .line 99
    invoke-virtual {p1}, Ll3/e;->Z()F

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    mul-float v0, v0, p1

    .line 104
    .line 105
    return v0

    .line 106
    :pswitch_7
    iget v0, p0, Ll3/d$o;->a:F

    .line 107
    .line 108
    invoke-virtual {p1}, Ll3/e;->Y()F

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    mul-float v0, v0, p1

    .line 113
    .line 114
    return v0

    .line 115
    :pswitch_8
    iget p1, p0, Ll3/d$o;->a:F

    .line 116
    .line 117
    return p1

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Ll3/e;)F
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 2
    .line 3
    sget-object v1, Ll3/d$c0;->i:Ll3/d$c0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ll3/e;->a0()Ll3/d$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget p1, p0, Ll3/d$o;->a:F

    .line 14
    .line 15
    return p1

    .line 16
    :cond_0
    iget v0, p0, Ll3/d$o;->a:F

    .line 17
    .line 18
    iget p1, p1, Ll3/d$a;->d:F

    .line 19
    .line 20
    mul-float v0, v0, p1

    .line 21
    .line 22
    const/high16 p1, 0x42c80000    # 100.0f

    .line 23
    .line 24
    div-float/2addr v0, p1

    .line 25
    return v0

    .line 26
    :cond_1
    invoke-virtual {p0, p1}, Ll3/d$o;->f(Ll3/e;)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public h()Z
    .locals 2

    .line 1
    iget v0, p0, Ll3/d$o;->a:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 5
    .line 6
    if-gez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public i()Z
    .locals 2

    .line 1
    iget v0, p0, Ll3/d$o;->a:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v0, v0, v1

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    iget v1, p0, Ll3/d$o;->a:F

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Ll3/d$o;->b:Ll3/d$c0;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
