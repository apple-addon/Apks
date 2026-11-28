.class public final Lv5/c$a;
.super Landroid/util/Property;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/Property<",
        "Lv5/c$h;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv5/c$h;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0
.end method

.method public final set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lv5/c$h;

    .line 2
    .line 3
    check-cast p2, Landroid/graphics/PointF;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget p0, p2, Landroid/graphics/PointF;->x:F

    .line 9
    .line 10
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    iput p0, p1, Lv5/c$h;->a:I

    .line 15
    .line 16
    iget p0, p2, Landroid/graphics/PointF;->y:F

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    iput p0, p1, Lv5/c$h;->b:I

    .line 23
    .line 24
    iget p2, p1, Lv5/c$h;->f:I

    .line 25
    .line 26
    add-int/lit8 p2, p2, 0x1

    .line 27
    .line 28
    iput p2, p1, Lv5/c$h;->f:I

    .line 29
    .line 30
    iget v0, p1, Lv5/c$h;->g:I

    .line 31
    .line 32
    if-ne p2, v0, :cond_0

    .line 33
    .line 34
    iget p2, p1, Lv5/c$h;->a:I

    .line 35
    .line 36
    iget v0, p1, Lv5/c$h;->c:I

    .line 37
    .line 38
    iget v1, p1, Lv5/c$h;->d:I

    .line 39
    .line 40
    sget-object v2, Lv5/x;->a:Lv5/x$a;

    .line 41
    .line 42
    iget-object v2, p1, Lv5/c$h;->e:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v2, p2, p0, v0, v1}, Landroid/view/View;->setLeftTopRightBottom(IIII)V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x0

    .line 48
    iput p0, p1, Lv5/c$h;->f:I

    .line 49
    .line 50
    iput p0, p1, Lv5/c$h;->g:I

    .line 51
    .line 52
    :cond_0
    return-void
.end method
