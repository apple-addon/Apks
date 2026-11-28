.class public Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;
.super Landroid/app/ListActivity;
.source "SourceFile"

# interfaces
.implements Lq7/a;


# instance fields
.field public a:Lq7/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/ListActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public K0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq7/b;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public O0()Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq7/b;->c()Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public S1(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lq7/b;->i(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a2(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->setBehindContentView(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq7/b;->l()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public findViewById(I)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/ListActivity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lq7/b;->b(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/ListActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lq7/b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lq7/b;-><init>(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lq7/b;->d(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Landroid/widget/ListView;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    const v0, 0x102000a

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setId(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->setContentView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lq7/b;->e(ILandroid/view/KeyEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/ListActivity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public onPostCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/ListActivity;->onPostCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lq7/b;->f(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/ListActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lq7/b;->g(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setBehindContentView(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->S1(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setContentView(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 2

    .line 2
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 3
    invoke-super {p0, p1, p2}, Landroid/app/ListActivity;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 4
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    invoke-virtual {v0, p1, p2}, Lq7/b;->h(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public toggle()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq7/b;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq7/b;->m()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/app/SlidingListActivity;->a:Lq7/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lq7/b;->k(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
