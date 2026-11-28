.class public final Lׅ/bl;
.super Lׅ/af0;
.source "_"


# static fields
.field public static final H:[I

.field public static final K:[I

.field public static final P:Lׅ/mk;

.field public static final Н:[I

.field public static final Р:Lׅ/mk;


# instance fields
.field public A:Landroid/animation/ObjectAnimator;

.field public final X:Lׅ/cl;

.field public x:I

.field public y:F

.field public К:Lׅ/fe;

.field public final Х:Lׅ/g30;

.field public у:F

.field public х:Landroid/animation/ObjectAnimator;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0xa8c

    .line 2
    .line 3
    const/16 v1, 0xfd2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/16 v3, 0x546

    .line 7
    .line 8
    filled-new-array {v2, v3, v0, v1}, [I

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lׅ/bl;->K:[I

    .line 13
    .line 14
    const/16 v0, 0xd27

    .line 15
    .line 16
    const/16 v1, 0x126d

    .line 17
    .line 18
    const/16 v2, 0x29b

    .line 19
    .line 20
    const/16 v3, 0x7e1

    .line 21
    .line 22
    filled-new-array {v2, v3, v0, v1}, [I

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lׅ/bl;->Н:[I

    .line 27
    .line 28
    const/16 v0, 0xe74

    .line 29
    .line 30
    const/16 v1, 0x13ba

    .line 31
    .line 32
    const/16 v2, 0x3e8

    .line 33
    .line 34
    const/16 v3, 0x92e

    .line 35
    .line 36
    filled-new-array {v2, v3, v0, v1}, [I

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lׅ/bl;->H:[I

    .line 41
    .line 42
    new-instance v0, Lׅ/mk;

    .line 43
    .line 44
    const-string v1, "animationFraction"

    .line 45
    .line 46
    const/4 v2, 0x5

    .line 47
    const-class v3, Ljava/lang/Float;

    .line 48
    .line 49
    invoke-direct {v0, v3, v1, v2}, Lׅ/mk;-><init>(Ljava/lang/Class;Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lׅ/bl;->Р:Lׅ/mk;

    .line 53
    .line 54
    new-instance v0, Lׅ/mk;

    .line 55
    .line 56
    const-string v1, "completeEndFraction"

    .line 57
    .line 58
    const/4 v2, 0x6

    .line 59
    invoke-direct {v0, v3, v1, v2}, Lׅ/mk;-><init>(Ljava/lang/Class;Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lׅ/bl;->P:Lׅ/mk;

    .line 63
    .line 64
    return-void
.end method

.method public constructor <init>(Lׅ/cl;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/af0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/bl;->x:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lׅ/bl;->К:Lׅ/fe;

    .line 9
    .line 10
    iput-object p1, p0, Lׅ/bl;->X:Lׅ/cl;

    .line 11
    .line 12
    new-instance p1, Lׅ/g30;

    .line 13
    .line 14
    invoke-direct {p1}, Lׅ/g30;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/bl;->Х:Lׅ/g30;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-array v0, v2, [F

    .line 8
    .line 9
    fill-array-data v0, :array_0

    .line 10
    .line 11
    .line 12
    sget-object v3, Lׅ/bl;->Р:Lׅ/mk;

    .line 13
    .line 14
    invoke-static {p0, v3, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 19
    .line 20
    const-wide/16 v3, 0x1518

    .line 21
    .line 22
    invoke-virtual {v0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v0, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 32
    .line 33
    const/4 v3, -0x1

    .line 34
    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 38
    .line 39
    new-instance v3, Lׅ/al;

    .line 40
    .line 41
    invoke-direct {v3, p0, v1}, Lׅ/al;-><init>(Lׅ/bl;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Lׅ/bl;->х:Landroid/animation/ObjectAnimator;

    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    new-array v0, v2, [F

    .line 52
    .line 53
    fill-array-data v0, :array_1

    .line 54
    .line 55
    .line 56
    sget-object v2, Lׅ/bl;->P:Lׅ/mk;

    .line 57
    .line 58
    invoke-static {p0, v2, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lׅ/bl;->х:Landroid/animation/ObjectAnimator;

    .line 63
    .line 64
    const-wide/16 v2, 0x14d

    .line 65
    .line 66
    invoke-virtual {v0, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lׅ/bl;->х:Landroid/animation/ObjectAnimator;

    .line 70
    .line 71
    iget-object v2, p0, Lׅ/bl;->Х:Lׅ/g30;

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lׅ/bl;->х:Landroid/animation/ObjectAnimator;

    .line 77
    .line 78
    new-instance v2, Lׅ/al;

    .line 79
    .line 80
    const/4 v3, 0x1

    .line 81
    invoke-direct {v2, p0, v3}, Lׅ/al;-><init>(Lׅ/bl;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    iput v1, p0, Lׅ/bl;->x:I

    .line 88
    .line 89
    iget-object v0, p0, Lׅ/bl;->X:Lׅ/cl;

    .line 90
    .line 91
    iget-object v0, v0, Lׅ/cl;->А:[I

    .line 92
    .line 93
    aget v0, v0, v1

    .line 94
    .line 95
    iget-object v2, p0, Lׅ/af0;->В:Lׅ/bf0;

    .line 96
    .line 97
    iget v2, v2, Lׅ/cw;->р:I

    .line 98
    .line 99
    invoke-static {v0, v2}, Lׅ/tt0;->X(II)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v2, p0, Lׅ/af0;->А:[I

    .line 104
    .line 105
    aput v0, v2, v1

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    iput v0, p0, Lׅ/bl;->у:F

    .line 109
    .line 110
    iget-object v0, p0, Lׅ/bl;->A:Landroid/animation/ObjectAnimator;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    nop

    .line 117
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
