.class public final Lׅ/ng;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final x:Lׅ/ag;


# instance fields
.field public A:F

.field public B:Landroid/graphics/drawable/Drawable;

.field public final X:Lׅ/ty;

.field public А:Landroid/graphics/drawable/Drawable;

.field public В:Lׅ/mg;

.field public Х:Z

.field public х:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lׅ/uy0;->В:Lׅ/ag;

    .line 2
    .line 3
    sput-object v0, Lׅ/ng;->x:Lׅ/ag;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Lׅ/ty;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ng;->X:Lׅ/ty;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final В(Lׅ/zn1;ILandroid/util/AttributeSet;IILׅ/zn1;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ng;->X:Lׅ/ty;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lׅ/wa1;->x:[I

    .line 8
    .line 9
    invoke-virtual {v0, p3, v1, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-object p4, p1, Lׅ/zn1;->С:Lׅ/zn1;

    .line 14
    .line 15
    iget-object p5, p4, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p5, Lׅ/mg;

    .line 18
    .line 19
    if-nez p5, :cond_0

    .line 20
    .line 21
    new-instance p5, Lׅ/mg;

    .line 22
    .line 23
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    iput-object v0, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    iput-object p5, p4, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 31
    .line 32
    :cond_0
    iget p4, p1, Lׅ/zn1;->о:I

    .line 33
    .line 34
    if-nez p4, :cond_1

    .line 35
    .line 36
    const p4, 0x7f0d0133

    .line 37
    .line 38
    .line 39
    if-ne p2, p4, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p5, Lׅ/mg;

    .line 43
    .line 44
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    if-eqz p6, :cond_2

    .line 48
    .line 49
    iget-object p2, p6, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lׅ/mg;

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    iget-object p2, p2, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    iput-object p2, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    :cond_2
    :goto_0
    iput-object p5, p1, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->getType(I)I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    const/16 p4, 0x10

    .line 67
    .line 68
    const/4 p6, 0x0

    .line 69
    if-lt p2, p4, :cond_3

    .line 70
    .line 71
    const/16 p4, 0x1f

    .line 72
    .line 73
    if-gt p2, p4, :cond_3

    .line 74
    .line 75
    invoke-virtual {p3, p1, p1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 76
    .line 77
    .line 78
    move-result p4

    .line 79
    if-nez p4, :cond_3

    .line 80
    .line 81
    iput-object p6, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    if-eqz p2, :cond_4

    .line 85
    .line 86
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iput-object p1, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 94
    .line 95
    const/16 p4, 0x16

    .line 96
    .line 97
    if-lt p2, p4, :cond_5

    .line 98
    .line 99
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->hasValueOrEmpty(I)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_5

    .line 104
    .line 105
    iput-object p6, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    iget-object p1, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    if-nez p1, :cond_6

    .line 111
    .line 112
    sget-object p1, Lׅ/ng;->x:Lׅ/ag;

    .line 113
    .line 114
    iput-object p1, p5, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 115
    .line 116
    :cond_6
    :goto_1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 117
    .line 118
    .line 119
    return-void
.end method
