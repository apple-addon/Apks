.class public final LS/y0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B0;


# instance fields
.field public L:F

.field public M:Z


# virtual methods
.method public final q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    instance-of p1, p2, LS/X0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    check-cast p2, LS/X0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p2, 0x0

    .line 9
    :goto_0
    if-nez p2, :cond_1

    .line 10
    .line 11
    new-instance p2, LS/X0;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p2, p1}, LS/X0;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget p1, p0, LS/y0;->L:F

    .line 18
    .line 19
    iput p1, p2, LS/X0;->a:F

    .line 20
    .line 21
    iget-boolean p0, p0, LS/y0;->M:Z

    .line 22
    .line 23
    iput-boolean p0, p2, LS/X0;->b:Z

    .line 24
    .line 25
    return-object p2
.end method
