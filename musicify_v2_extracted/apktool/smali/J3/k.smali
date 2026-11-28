.class public final synthetic LJ3/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lcom/airbnb/epoxy/w$b;
.implements Lp0/E;


# direct methods
.method public static a(IIIII)I
    .locals 0

    .line 1
    mul-int/2addr p0, p1

    .line 2
    div-int/2addr p0, p2

    .line 3
    add-int/2addr p0, p3

    .line 4
    invoke-static {p0, p4}, Ljava/lang/Math;->max(II)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method


# virtual methods
.method public b(III)I
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->h(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public c(Lp0/d0;)Lp0/D;
    .locals 3

    .line 1
    new-instance p0, Lp0/D;

    .line 2
    .line 3
    iget-object v0, p1, Lp0/d0;->c:Lp0/B;

    .line 4
    .line 5
    iget v1, v0, Lp0/B;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lp0/B;->a(I)Lp0/D$a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget v2, v0, Lp0/B;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lp0/B;->a(I)Lp0/D$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lp0/d0;->a()Lp0/n;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v2, Lp0/n;->CROSSED:Lp0/n;

    .line 22
    .line 23
    if-ne p1, v2, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    invoke-direct {p0, v1, v0, p1}, Lp0/D;-><init>(Lp0/D$a;Lp0/D$a;Z)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
