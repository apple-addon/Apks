.class public final synthetic LJ4/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LJ4/G2$e;
.implements Lcom/airbnb/epoxy/e0;
.implements LVe/f;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c(LJ4/q2$d;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/r4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-interface {p1, p2, v0, p0}, LJ4/q2$d;->e(ILJ4/r4;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lz3/E;

    .line 11
    .line 12
    new-instance v1, Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 15
    .line 16
    .line 17
    sget-object v2, Lz3/E;->e:Ljava/lang/String;

    .line 18
    .line 19
    iget v3, p0, Lz3/E;->a:F

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 22
    .line 23
    .line 24
    sget-object v2, Lz3/E;->f:Ljava/lang/String;

    .line 25
    .line 26
    iget p0, p0, Lz3/E;->b:F

    .line 27
    .line 28
    invoke-virtual {v1, v2, p0}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 29
    .line 30
    .line 31
    iget-object p0, v0, LJ4/e1;->c:LJ4/z1;

    .line 32
    .line 33
    invoke-interface {p1, p0, p2, v1}, LJ4/r;->O(LJ4/q;ILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 6

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Lcom/apple/android/music/M;

    .line 3
    .line 4
    move-object v3, p2

    .line 5
    check-cast v3, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, LQ7/e;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    check-cast v1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 16
    .line 17
    move-object v4, p3

    .line 18
    move v5, p4

    .line 19
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->c(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LPe/a;

    .line 8
    .line 9
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->e(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Ljava/lang/Exception;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/S;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of p3, p2, Lq8/y2;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/y2;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object p2, p0, LJ4/J0;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object p0, p0, LJ4/J0;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p2, p0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const p2, 0x7f0a076a

    .line 42
    .line 43
    .line 44
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 45
    .line 46
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method
