.class public final Lm1/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/d0;
.implements Lm1/v;


# instance fields
.field public final synthetic a:Lm1/v;

.field public final b:LO1/n;


# direct methods
.method public constructor <init>(Lm1/v;LO1/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/z;->a:Lm1/v;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/z;->b:LO1/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->A1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final B(F)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->B(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final C(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->C(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final H0(J)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->H0(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final K(J)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->K(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final U(F)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->U(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final U1(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LO1/c;->U1(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public final e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    if-gez p1, :cond_0

    .line 3
    .line 4
    move p1, p0

    .line 5
    :cond_0
    if-gez p2, :cond_1

    .line 6
    .line 7
    move p2, p0

    .line 8
    :cond_1
    const/high16 p0, -0x1000000

    .line 9
    .line 10
    and-int p5, p1, p0

    .line 11
    .line 12
    if-nez p5, :cond_2

    .line 13
    .line 14
    and-int/2addr p0, p2

    .line 15
    if-nez p0, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string p5, "Size("

    .line 21
    .line 22
    invoke-direct {p0, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p5, " x "

    .line 29
    .line 30
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p5, ") is out of range. Each dimension must be between 0 and 16777215."

    .line 37
    .line 38
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    new-instance p0, Lm1/y;

    .line 49
    .line 50
    invoke-direct {p0, p1, p2, p3, p4}, Lm1/y;-><init>(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;)V

    .line 51
    .line 52
    .line 53
    return-object p0
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->b:LO1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/v;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q1(I)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->q1(I)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final r1(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->r1(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final x0(F)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO1/c;->x0(F)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/z;->a:Lm1/v;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
