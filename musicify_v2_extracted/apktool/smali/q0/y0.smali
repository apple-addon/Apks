.class public final Lq0/y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS/R0;


# instance fields
.field public final b:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    int-to-float v0, v0

    .line 6
    new-instance v1, LS/T0;

    .line 7
    .line 8
    invoke-direct {v1, v0, v0, v0, v0}, LS/T0;-><init>(FFFF)V

    .line 9
    .line 10
    .line 11
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lq0/y0;->b:Lz0/C0;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/y0;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/R0;

    .line 8
    .line 9
    invoke-interface {p0}, LS/R0;->a()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final b(LO1/n;)F
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/y0;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/R0;

    .line 8
    .line 9
    invoke-interface {p0, p1}, LS/R0;->b(LO1/n;)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final c(LO1/n;)F
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/y0;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/R0;

    .line 8
    .line 9
    invoke-interface {p0, p1}, LS/R0;->c(LO1/n;)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()F
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/y0;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/R0;

    .line 8
    .line 9
    invoke-interface {p0}, LS/R0;->d()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
