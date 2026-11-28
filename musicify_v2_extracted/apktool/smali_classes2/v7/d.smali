.class public final synthetic Lv7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lv7/d;->a:F

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    const-string v0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-float v0, v0

    .line 24
    iget p0, p0, Lv7/d;->a:F

    .line 25
    .line 26
    mul-float/2addr v0, p0

    .line 27
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-wide v1, p3, LO1/a;->a:J

    .line 32
    .line 33
    invoke-static {v1, v2}, LO1/a;->g(J)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    int-to-float v3, v3

    .line 38
    mul-float/2addr v3, p0

    .line 39
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x1

    .line 45
    if-ltz v0, :cond_0

    .line 46
    .line 47
    move v5, v4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v5, v3

    .line 50
    :goto_0
    if-ltz p0, :cond_1

    .line 51
    .line 52
    move v3, v4

    .line 53
    :cond_1
    and-int/2addr v3, v5

    .line 54
    if-nez v3, :cond_2

    .line 55
    .line 56
    const-string v3, "width and height must be >= 0"

    .line 57
    .line 58
    invoke-static {v3}, LO1/i;->a(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    invoke-static {v0, v0, p0, p0}, LO1/b;->h(IIII)J

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    invoke-interface {p2, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-static {v1, v2}, LO1/a;->h(J)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-static {v1, v2}, LO1/a;->g(J)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    new-instance v2, Lv7/h;

    .line 78
    .line 79
    invoke-direct {v2, p2, p3, v0, p0}, Lv7/h;-><init>(Lm1/y0;LO1/a;II)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 83
    .line 84
    invoke-interface {p1, v3, v1, p0, v2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method
