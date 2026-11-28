.class public abstract Lׅ/u5;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/s40;

.field public static final B:Lׅ/s40;

.field public static final А:Lׅ/s40;

.field public static final В:Landroid/view/animation/LinearInterpolator;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/animation/LinearInterpolator;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/u5;->В:Landroid/view/animation/LinearInterpolator;

    .line 7
    .line 8
    new-instance v0, Lׅ/s40;

    .line 9
    .line 10
    invoke-direct {v0}, Lׅ/s40;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/u5;->B:Lׅ/s40;

    .line 14
    .line 15
    new-instance v0, Lׅ/s40;

    .line 16
    .line 17
    sget-object v1, Lׅ/s40;->А:[F

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lׅ/co0;-><init>([F)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lׅ/u5;->А:Lׅ/s40;

    .line 23
    .line 24
    new-instance v0, Lׅ/s40;

    .line 25
    .line 26
    sget-object v1, Lׅ/s40;->х:[F

    .line 27
    .line 28
    invoke-direct {v0, v1}, Lׅ/co0;-><init>([F)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lׅ/u5;->A:Lׅ/s40;

    .line 32
    .line 33
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static В(FFF)F
    .locals 0

    .line 1
    invoke-static {p1, p0, p2, p0}, Lׅ/fw1;->А(FFFF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
