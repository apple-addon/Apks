.class public final Lq8/Q0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/View;I)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    if-lez p1, :cond_1

    .line 11
    .line 12
    check-cast p0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x1

    .line 20
    if-gt v2, v0, :cond_0

    .line 21
    .line 22
    if-gt v0, p1, :cond_0

    .line 23
    .line 24
    move v1, v2

    .line 25
    :cond_0
    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->a(IZ)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    check-cast p0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lvf/b;->setProgress(I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static final b(Landroid/view/View;FFZZ)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, LBf/n;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, LBf/n;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, LBf/j;->g()LBf/j$a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, LV7/a;

    .line 26
    .line 27
    invoke-direct {v1, p1, p2, p4}, LV7/a;-><init>(FFZ)V

    .line 28
    .line 29
    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    iput-object v1, p0, LBf/j$a;->i:LBf/f;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iput-object v1, p0, LBf/j$a;->k:LBf/f;

    .line 36
    .line 37
    :goto_1
    invoke-virtual {p0}, LBf/j$a;->a()LBf/j;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {v0, p0}, LBf/n;->setShapeAppearanceModel(LBf/j;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    return-void
.end method
