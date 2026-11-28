.class public final Lcf/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lrf/A$b;


# virtual methods
.method public final b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;
    .locals 4

    .line 1
    iget p0, p3, Lrf/A$c;->d:I

    .line 2
    .line 3
    invoke-virtual {p2}, Lx2/V;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p0

    .line 8
    iput v0, p3, Lrf/A$c;->d:I

    .line 9
    .line 10
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget v2, p3, Lrf/A$c;->a:I

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move v3, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v3, p0

    .line 36
    :goto_1
    add-int/2addr v2, v3

    .line 37
    iput v2, p3, Lrf/A$c;->a:I

    .line 38
    .line 39
    iget v3, p3, Lrf/A$c;->c:I

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move p0, v1

    .line 45
    :goto_2
    add-int/2addr v3, p0

    .line 46
    iput v3, p3, Lrf/A$c;->c:I

    .line 47
    .line 48
    iget p0, p3, Lrf/A$c;->d:I

    .line 49
    .line 50
    iget p3, p3, Lrf/A$c;->b:I

    .line 51
    .line 52
    invoke-virtual {p1, v2, p3, v3, p0}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 53
    .line 54
    .line 55
    return-object p2
.end method
