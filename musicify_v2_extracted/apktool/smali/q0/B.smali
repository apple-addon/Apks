.class public final Lq0/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lq0/P;


# static fields
.field public static final a:Lq0/B;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lq0/B;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq0/B;->a:Lq0/B;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(JFLz0/n;I)J
    .locals 2

    .line 1
    const p0, -0x648f4fbd

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p0, Lq0/p;->a:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p4, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lq0/o;

    .line 14
    .line 15
    const/4 p5, 0x0

    .line 16
    int-to-float p5, p5

    .line 17
    invoke-static {p3, p5}, LO1/f;->a(FF)I

    .line 18
    .line 19
    .line 20
    move-result p5

    .line 21
    if-lez p5, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/o;->d()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const p0, -0x414df4ca

    .line 30
    .line 31
    .line 32
    invoke-interface {p4, p0}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lq0/Q;->a:Lz0/E1;

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    int-to-float p0, p0

    .line 39
    add-float/2addr p3, p0

    .line 40
    float-to-double v0, p3

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    double-to-float p0, v0

    .line 46
    const/high16 p3, 0x40900000    # 4.5f

    .line 47
    .line 48
    mul-float/2addr p0, p3

    .line 49
    const/high16 p3, 0x40000000    # 2.0f

    .line 50
    .line 51
    add-float/2addr p0, p3

    .line 52
    const/high16 p3, 0x42c80000    # 100.0f

    .line 53
    .line 54
    div-float/2addr p0, p3

    .line 55
    invoke-static {p1, p2, p4}, Lq0/p;->a(JLz0/n;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    invoke-static {v0, v1, p0}, LV0/y;->b(JF)J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    invoke-static {v0, v1, p1, p2}, LF3/m;->A(JJ)J

    .line 64
    .line 65
    .line 66
    move-result-wide p1

    .line 67
    invoke-interface {p4}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const p0, -0x414bd7be

    .line 72
    .line 73
    .line 74
    invoke-interface {p4, p0}, Lz0/n;->P(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p4}, Lz0/n;->J()V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-interface {p4}, Lz0/n;->J()V

    .line 81
    .line 82
    .line 83
    return-wide p1
.end method
