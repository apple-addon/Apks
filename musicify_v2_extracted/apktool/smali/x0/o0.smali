.class public final synthetic Lx0/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/a;


# direct methods
.method public synthetic constructor <init>(Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/o0;->a:Loi/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    iget-object p0, p0, Lx0/o0;->a:Loi/a;

    .line 8
    .line 9
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LO1/f;

    .line 14
    .line 15
    iget p0, p0, LO1/f;->a:F

    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 20
    .line 21
    invoke-static {p0, v2}, LO1/f;->e(FF)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    invoke-interface {p1, p0}, LO1/c;->x0(F)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    invoke-static {p0, v0, v1}, LO1/b;->f(IJ)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    iget-wide v2, p3, LO1/a;->a:J

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/16 v8, 0xb

    .line 43
    .line 44
    invoke-static/range {v2 .. v8}, LO1/a;->a(JIIIII)J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget p2, p0, Lm1/y0;->a:I

    .line 53
    .line 54
    iget p3, p0, Lm1/y0;->b:I

    .line 55
    .line 56
    new-instance v0, LD0/g;

    .line 57
    .line 58
    const/16 v1, 0xa

    .line 59
    .line 60
    invoke-direct {v0, p0, v1}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 64
    .line 65
    invoke-interface {p1, p2, p3, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method
