.class public final Lm1/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/Z;


# instance fields
.field public final a:Lm1/u;

.field public final b:Lm1/h0;

.field public final c:Lm1/i0;


# direct methods
.method public constructor <init>(Lm1/u;Lm1/h0;Lm1/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/f0;->a:Lm1/u;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/f0;->b:Lm1/h0;

    .line 7
    .line 8
    iput-object p3, p0, Lm1/f0;->c:Lm1/i0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/u;->d()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lm1/u;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final o(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lm1/u;->o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final v(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lm1/u;->v(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final x(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lm1/u;->x(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final z(J)Lm1/y0;
    .locals 4

    .line 1
    sget-object v0, Lm1/i0;->Width:Lm1/i0;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/f0;->c:Lm1/i0;

    .line 4
    .line 5
    const/16 v2, 0x7fff

    .line 6
    .line 7
    iget-object v3, p0, Lm1/f0;->b:Lm1/h0;

    .line 8
    .line 9
    iget-object p0, p0, Lm1/f0;->a:Lm1/u;

    .line 10
    .line 11
    if-ne v1, v0, :cond_2

    .line 12
    .line 13
    sget-object v0, Lm1/h0;->Max:Lm1/h0;

    .line 14
    .line 15
    if-ne v3, v0, :cond_0

    .line 16
    .line 17
    invoke-static {p1, p2}, LO1/a;->g(J)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-interface {p0, v0}, Lm1/u;->x(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p1, p2}, LO1/a;->g(J)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-interface {p0, v0}, Lm1/u;->v(I)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    :goto_0
    invoke-static {p1, p2}, LO1/a;->c(J)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-static {p1, p2}, LO1/a;->g(J)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    :cond_1
    new-instance p1, Lm1/g0;

    .line 45
    .line 46
    invoke-direct {p1, p0, v2}, Lm1/g0;-><init>(II)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_2
    sget-object v0, Lm1/h0;->Max:Lm1/h0;

    .line 51
    .line 52
    if-ne v3, v0, :cond_3

    .line 53
    .line 54
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-interface {p0, v0}, Lm1/u;->f(I)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-interface {p0, v0}, Lm1/u;->o(I)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    :goto_1
    invoke-static {p1, p2}, LO1/a;->d(J)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :cond_4
    new-instance p1, Lm1/g0;

    .line 82
    .line 83
    invoke-direct {p1, v2, p0}, Lm1/g0;-><init>(II)V

    .line 84
    .line 85
    .line 86
    return-object p1
.end method
