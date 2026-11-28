.class public final Lv5/e$c;
.super Lv5/s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Lv5/l;


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lv5/e$c;->b:Lv5/l;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-virtual {p0, v0}, Lv5/l;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object p0, p0, Lv5/e$c;->b:Lv5/l;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lv5/l;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e(Lv5/p;)V
    .locals 1

    .line 1
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lv5/e$c;->a:Landroid/view/View;

    .line 5
    .line 6
    sget p1, Lv5/l;->g:I

    .line 7
    .line 8
    const p1, 0x7f0a0410

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lv5/l;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget v0, p1, Lv5/l;->d:I

    .line 20
    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    iput v0, p1, Lv5/l;->d:I

    .line 24
    .line 25
    if-gtz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lv5/k;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const p1, 0x7f0a0b20

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const p1, 0x7f0a08a3

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
