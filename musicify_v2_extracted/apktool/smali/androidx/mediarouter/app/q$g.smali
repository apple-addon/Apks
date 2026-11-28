.class public final Landroidx/mediarouter/app/q$g;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "g"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/q;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onRouteAdded(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->m()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 4
    .line 5
    if-ne p2, p1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, LN4/m$g;->b()LN4/i$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    iget-object p1, p2, LN4/m$g;->a:LN4/m$f;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, LN4/m;->b()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p1, LN4/m$f;->b:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, LN4/m$g;

    .line 45
    .line 46
    iget-object v0, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 47
    .line 48
    iget-object v0, v0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object v0, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 62
    .line 63
    invoke-virtual {v0}, LN4/m$g;->a()LN4/m$d;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_2

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-virtual {v0, p2}, LN4/m$d;->o(LN4/m$g;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    iget-object v0, p0, Landroidx/mediarouter/app/q;->l:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-nez p2, :cond_0

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->n()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->l()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->m()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final onRouteRemoved(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->m()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteSelected(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->n()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->l()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onRouteUnselected(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->m()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteVolumeChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget p1, p2, LN4/m$g;->p:I

    .line 2
    .line 3
    sget p1, Landroidx/mediarouter/app/q;->v0:I

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/mediarouter/app/q$g;->a:Landroidx/mediarouter/app/q;

    .line 6
    .line 7
    iget-object p1, p0, Landroidx/mediarouter/app/q;->Y:LN4/m$g;

    .line 8
    .line 9
    if-eq p1, p2, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 12
    .line 13
    iget-object p1, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/mediarouter/app/q$f;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 24
    .line 25
    iget p1, p1, LN4/m$g;->p:I

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p2, 0x0

    .line 32
    :goto_0
    invoke-virtual {p0, p2}, Landroidx/mediarouter/app/q$f;->t(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Landroidx/mediarouter/app/q$f;->w:Landroidx/mediarouter/app/MediaRouteVolumeSlider;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
