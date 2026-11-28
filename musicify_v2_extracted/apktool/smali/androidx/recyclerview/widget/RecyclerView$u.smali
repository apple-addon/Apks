.class public final Landroidx/recyclerview/widget/RecyclerView$u;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "u"
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$D;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$D;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView$D;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$D;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:I

.field public g:Landroidx/recyclerview/widget/RecyclerView$t;

.field public final synthetic h:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->d:Ljava/util/List;

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->e:I

    .line 31
    .line 32
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->f:I

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView$D;Z)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->l(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->R0:Landroidx/recyclerview/widget/D;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Landroidx/recyclerview/widget/D;->j()Lx2/a;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v3, v1, Landroidx/recyclerview/widget/D$a;

    .line 16
    .line 17
    iget-object v4, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    check-cast v1, Landroidx/recyclerview/widget/D$a;

    .line 22
    .line 23
    iget-object v1, v1, Landroidx/recyclerview/widget/D$a;->e:Ljava/util/WeakHashMap;

    .line 24
    .line 25
    invoke-virtual {v1, v4}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lx2/a;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v1, v2

    .line 33
    :goto_0
    invoke-static {v4, v1}, Lx2/E;->k(Landroid/view/View;Lx2/a;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    if-eqz p2, :cond_5

    .line 37
    .line 38
    iget-object p2, v0, Landroidx/recyclerview/widget/RecyclerView;->L:Landroidx/recyclerview/widget/RecyclerView$v;

    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-interface {p2}, Landroidx/recyclerview/widget/RecyclerView$v;->a()V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-object p2, v0, Landroidx/recyclerview/widget/RecyclerView;->M:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_1
    if-ge v3, v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView$v;

    .line 59
    .line 60
    invoke-interface {v4}, Landroidx/recyclerview/widget/RecyclerView$v;->a()V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget-object p2, v0, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 67
    .line 68
    if-eqz p2, :cond_4

    .line 69
    .line 70
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->s(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    iget-object p2, v0, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 74
    .line 75
    if-eqz p2, :cond_5

    .line 76
    .line 77
    iget-object p2, v0, Landroidx/recyclerview/widget/RecyclerView;->g:Landroidx/recyclerview/widget/J;

    .line 78
    .line 79
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/J;->d(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 80
    .line 81
    .line 82
    :cond_5
    iput-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$D;->s:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 83
    .line 84
    iput-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$D;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$u;->d()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$t;->d(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$u;->h()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final c(I)I
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-ltz p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 14
    .line 15
    iget-boolean v0, v0, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/a;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/a;->f(II)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    const-string v1, "invalid position "

    .line 31
    .line 32
    const-string v2, ". State item count is "

    .line 33
    .line 34
    invoke-static {p1, v1, v2}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 39
    .line 40
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public final d()Landroidx/recyclerview/widget/RecyclerView$t;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$u;->f()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 16
    .line 17
    return-object p0
.end method

.method public final e(I)Landroid/view/View;
    .locals 2

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->n(IJ)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 11
    .line 12
    return-object p0
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-boolean p0, p0, Landroidx/recyclerview/widget/RecyclerView;->V:Z

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, v0, Landroidx/recyclerview/widget/RecyclerView$t;->c:Ljava/util/Set;

    .line 16
    .line 17
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView$f;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$f<",
            "*>;Z)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$t;->c:Ljava/util/Set;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    move p2, p1

    .line 20
    :goto_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$t;->a:Landroid/util/SparseArray;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-ge p2, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$t$a;

    .line 37
    .line 38
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$t$a;->a:Ljava/util/ArrayList;

    .line 39
    .line 40
    move v1, p1

    .line 41
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-ge v1, v2, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 52
    .line 53
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 54
    .line 55
    invoke-static {v2}, LF2/a;->c(Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return-void
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->i(I)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->h1:Z

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView;->J0:Landroidx/recyclerview/widget/o$b;

    .line 27
    .line 28
    iget-object v0, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    const/4 v1, -0x1

    .line 33
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    iput v0, p0, Landroidx/recyclerview/widget/o$b;->d:I

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final i(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p0, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$u;->a(Landroidx/recyclerview/widget/RecyclerView$D;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final j(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->l()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v2, p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->k()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$u;->o(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget p1, v0, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 36
    .line 37
    and-int/lit8 p1, p1, -0x21

    .line 38
    .line 39
    iput p1, v0, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 40
    .line 41
    :cond_2
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$u;->k(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, v2, Landroidx/recyclerview/widget/RecyclerView;->s0:Landroidx/recyclerview/widget/RecyclerView$k;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->i()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-nez p0, :cond_3

    .line 53
    .line 54
    iget-object p0, v2, Landroidx/recyclerview/widget/RecyclerView;->s0:Landroidx/recyclerview/widget/RecyclerView$k;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$k;->e(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public final k(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    iget-object v4, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 10
    .line 11
    if-nez v0, :cond_10

    .line 12
    .line 13
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto/16 :goto_a

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->l()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_f

    .line 26
    .line 27
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->q()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_e

    .line 32
    .line 33
    iget v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 34
    .line 35
    and-int/lit8 v0, v0, 0x10

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 40
    .line 41
    invoke-virtual {v4}, Landroid/view/View;->hasTransientState()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    move v0, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move v0, v2

    .line 50
    :goto_0
    iget-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 51
    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v5, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->p(Landroidx/recyclerview/widget/RecyclerView$D;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->i()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_c

    .line 68
    .line 69
    :goto_1
    iget v5, p0, Landroidx/recyclerview/widget/RecyclerView$u;->f:I

    .line 70
    .line 71
    if-lez v5, :cond_a

    .line 72
    .line 73
    iget v5, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 74
    .line 75
    and-int/lit16 v5, v5, 0x20e

    .line 76
    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    goto :goto_6

    .line 80
    :cond_3
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    iget v7, p0, Landroidx/recyclerview/widget/RecyclerView$u;->f:I

    .line 87
    .line 88
    if-lt v6, v7, :cond_4

    .line 89
    .line 90
    if-lez v6, :cond_4

    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$u;->i(I)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v6, v6, -0x1

    .line 96
    .line 97
    :cond_4
    sget-boolean v7, Landroidx/recyclerview/widget/RecyclerView;->h1:Z

    .line 98
    .line 99
    if-eqz v7, :cond_9

    .line 100
    .line 101
    if-lez v6, :cond_9

    .line 102
    .line 103
    iget-object v7, v1, Landroidx/recyclerview/widget/RecyclerView;->J0:Landroidx/recyclerview/widget/o$b;

    .line 104
    .line 105
    iget v8, p1, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 106
    .line 107
    iget-object v9, v7, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 108
    .line 109
    if-eqz v9, :cond_6

    .line 110
    .line 111
    iget v9, v7, Landroidx/recyclerview/widget/o$b;->d:I

    .line 112
    .line 113
    mul-int/lit8 v9, v9, 0x2

    .line 114
    .line 115
    move v10, v2

    .line 116
    :goto_2
    if-ge v10, v9, :cond_6

    .line 117
    .line 118
    iget-object v11, v7, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 119
    .line 120
    aget v11, v11, v10

    .line 121
    .line 122
    if-ne v11, v8, :cond_5

    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_5
    add-int/lit8 v10, v10, 0x2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    sub-int/2addr v6, v3

    .line 129
    :goto_3
    if-ltz v6, :cond_8

    .line 130
    .line 131
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    check-cast v7, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 136
    .line 137
    iget v7, v7, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 138
    .line 139
    iget-object v8, v1, Landroidx/recyclerview/widget/RecyclerView;->J0:Landroidx/recyclerview/widget/o$b;

    .line 140
    .line 141
    iget-object v9, v8, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 142
    .line 143
    if-eqz v9, :cond_8

    .line 144
    .line 145
    iget v9, v8, Landroidx/recyclerview/widget/o$b;->d:I

    .line 146
    .line 147
    mul-int/lit8 v9, v9, 0x2

    .line 148
    .line 149
    move v10, v2

    .line 150
    :goto_4
    if-ge v10, v9, :cond_8

    .line 151
    .line 152
    iget-object v11, v8, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 153
    .line 154
    aget v11, v11, v10

    .line 155
    .line 156
    if-ne v11, v7, :cond_7

    .line 157
    .line 158
    add-int/lit8 v6, v6, -0x1

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    add-int/lit8 v10, v10, 0x2

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_8
    add-int/2addr v6, v3

    .line 165
    :cond_9
    :goto_5
    invoke-virtual {v5, v6, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    move v5, v3

    .line 169
    goto :goto_7

    .line 170
    :cond_a
    :goto_6
    move v5, v2

    .line 171
    :goto_7
    if-nez v5, :cond_b

    .line 172
    .line 173
    invoke-virtual {p0, p1, v3}, Landroidx/recyclerview/widget/RecyclerView$u;->a(Landroidx/recyclerview/widget/RecyclerView$D;Z)V

    .line 174
    .line 175
    .line 176
    :goto_8
    move v2, v5

    .line 177
    goto :goto_9

    .line 178
    :cond_b
    move v3, v2

    .line 179
    goto :goto_8

    .line 180
    :cond_c
    move v3, v2

    .line 181
    :goto_9
    iget-object p0, v1, Landroidx/recyclerview/widget/RecyclerView;->g:Landroidx/recyclerview/widget/J;

    .line 182
    .line 183
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/J;->d(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 184
    .line 185
    .line 186
    if-nez v2, :cond_d

    .line 187
    .line 188
    if-nez v3, :cond_d

    .line 189
    .line 190
    if-eqz v0, :cond_d

    .line 191
    .line 192
    invoke-static {v4}, LF2/a;->c(Landroid/view/View;)V

    .line 193
    .line 194
    .line 195
    const/4 p0, 0x0

    .line 196
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->s:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 197
    .line 198
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 199
    .line 200
    :cond_d
    return-void

    .line 201
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 202
    .line 203
    new-instance p1, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    const-string v0, "Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle."

    .line 206
    .line 207
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v1, p1}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    throw p0

    .line 218
    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 219
    .line 220
    new-instance v0, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string v2, "Tmp detached view should be removed from RecyclerView before it can be recycled: "

    .line 223
    .line 224
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-static {v1, v0}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0

    .line 238
    :cond_10
    :goto_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 239
    .line 240
    new-instance v0, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    const-string v5, "Scrapped or attached views may not be recycled. isScrap:"

    .line 243
    .line 244
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->k()Z

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string p1, " isAttached:"

    .line 255
    .line 256
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    if-eqz p1, :cond_11

    .line 264
    .line 265
    move v2, v3

    .line 266
    :cond_11
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw p0
.end method

.method public final l(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0xc

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    if-nez v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->m()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget-object v0, v3, Landroidx/recyclerview/widget/RecyclerView;->s0:Landroidx/recyclerview/widget/RecyclerView$k;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->e()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v0, p1, v4}, Landroidx/recyclerview/widget/RecyclerView$k;->b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/List;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 51
    .line 52
    :cond_2
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 53
    .line 54
    iput-boolean v2, p1, Landroidx/recyclerview/widget/RecyclerView$D;->o:Z

    .line 55
    .line 56
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_5

    .line 73
    .line 74
    iget-object v0, v3, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 75
    .line 76
    iget-boolean v0, v0, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    new-instance p1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string v0, "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool."

    .line 86
    .line 87
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v3, p1}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0

    .line 98
    :cond_5
    :goto_2
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 99
    .line 100
    iput-boolean v1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->o:Z

    .line 101
    .line 102
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->a:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$D;IIJ)Z
    .locals 13

    .line 1
    move v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    iput-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->s:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$D;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    iget v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    const-wide v6, 0x7fffffffffffffffL

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    cmp-long v6, p4, v6

    .line 21
    .line 22
    const-wide/16 v7, 0x0

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    if-eqz v6, :cond_1

    .line 26
    .line 27
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 28
    .line 29
    invoke-virtual {v6, v3}, Landroidx/recyclerview/widget/RecyclerView$t;->c(I)Landroidx/recyclerview/widget/RecyclerView$t$a;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-wide v10, v3, Landroidx/recyclerview/widget/RecyclerView$t$a;->d:J

    .line 34
    .line 35
    cmp-long v3, v10, v7

    .line 36
    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    add-long/2addr v10, v4

    .line 40
    cmp-long v3, v10, p4

    .line 41
    .line 42
    if-gez v3, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return v9

    .line 46
    :cond_1
    :goto_0
    iget-object v3, v2, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object v6, p1, Landroidx/recyclerview/widget/RecyclerView$D;->s:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 52
    .line 53
    const/4 v10, 0x1

    .line 54
    if-nez v6, :cond_2

    .line 55
    .line 56
    move v9, v10

    .line 57
    :cond_2
    if-eqz v9, :cond_4

    .line 58
    .line 59
    iput v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 60
    .line 61
    iget-boolean v6, v3, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 62
    .line 63
    if-eqz v6, :cond_3

    .line 64
    .line 65
    invoke-virtual {v3, p2}, Landroidx/recyclerview/widget/RecyclerView$f;->e(I)J

    .line 66
    .line 67
    .line 68
    move-result-wide v11

    .line 69
    iput-wide v11, p1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 70
    .line 71
    :cond_3
    iget v6, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 72
    .line 73
    and-int/lit16 v6, v6, -0x208

    .line 74
    .line 75
    or-int/2addr v6, v10

    .line 76
    iput v6, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 77
    .line 78
    const-string v6, "RV OnBindView"

    .line 79
    .line 80
    invoke-static {v6}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iput-object v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->s:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->e()Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v3, p1, p2, v6}, Landroidx/recyclerview/widget/RecyclerView$f;->m(Landroidx/recyclerview/widget/RecyclerView$D;ILjava/util/List;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 93
    .line 94
    if-eqz v9, :cond_7

    .line 95
    .line 96
    iget-object v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->k:Ljava/util/ArrayList;

    .line 97
    .line 98
    if-eqz v3, :cond_5

    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 101
    .line 102
    .line 103
    :cond_5
    iget v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 104
    .line 105
    and-int/lit16 v3, v3, -0x401

    .line 106
    .line 107
    iput v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    instance-of v6, v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 114
    .line 115
    if-eqz v6, :cond_6

    .line 116
    .line 117
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 118
    .line 119
    iput-boolean v10, v3, Landroidx/recyclerview/widget/RecyclerView$o;->c:Z

    .line 120
    .line 121
    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 122
    .line 123
    .line 124
    :cond_7
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    .line 125
    .line 126
    .line 127
    move-result-wide v11

    .line 128
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 129
    .line 130
    iget v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 131
    .line 132
    sub-long/2addr v11, v4

    .line 133
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$t;->c(I)Landroidx/recyclerview/widget/RecyclerView$t$a;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    iget-wide v3, p0, Landroidx/recyclerview/widget/RecyclerView$t$a;->d:J

    .line 138
    .line 139
    cmp-long v5, v3, v7

    .line 140
    .line 141
    if-nez v5, :cond_8

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_8
    const-wide/16 v5, 0x4

    .line 145
    .line 146
    div-long/2addr v3, v5

    .line 147
    const-wide/16 v7, 0x3

    .line 148
    .line 149
    mul-long/2addr v3, v7

    .line 150
    div-long/2addr v11, v5

    .line 151
    add-long/2addr v11, v3

    .line 152
    :goto_1
    iput-wide v11, p0, Landroidx/recyclerview/widget/RecyclerView$t$a;->d:J

    .line 153
    .line 154
    iget-object p0, v2, Landroidx/recyclerview/widget/RecyclerView;->h0:Landroid/view/accessibility/AccessibilityManager;

    .line 155
    .line 156
    if-eqz p0, :cond_e

    .line 157
    .line 158
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    if-eqz p0, :cond_e

    .line 163
    .line 164
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/view/View;->getImportantForAccessibility()I

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    if-nez p0, :cond_9

    .line 171
    .line 172
    invoke-virtual {v0, v10}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 173
    .line 174
    .line 175
    :cond_9
    iget-object p0, v2, Landroidx/recyclerview/widget/RecyclerView;->R0:Landroidx/recyclerview/widget/D;

    .line 176
    .line 177
    if-nez p0, :cond_a

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_a
    invoke-virtual {p0}, Landroidx/recyclerview/widget/D;->j()Lx2/a;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    instance-of v3, p0, Landroidx/recyclerview/widget/D$a;

    .line 185
    .line 186
    if-eqz v3, :cond_d

    .line 187
    .line 188
    move-object v3, p0

    .line 189
    check-cast v3, Landroidx/recyclerview/widget/D$a;

    .line 190
    .line 191
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    invoke-static {v0}, Lx2/E$i;->a(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    if-nez v4, :cond_b

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_b
    instance-of v1, v4, Lx2/a$a;

    .line 202
    .line 203
    if-eqz v1, :cond_c

    .line 204
    .line 205
    check-cast v4, Lx2/a$a;

    .line 206
    .line 207
    iget-object v1, v4, Lx2/a$a;->a:Lx2/a;

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_c
    new-instance v1, Lx2/a;

    .line 211
    .line 212
    invoke-direct {v1, v4}, Lx2/a;-><init>(Landroid/view/View$AccessibilityDelegate;)V

    .line 213
    .line 214
    .line 215
    :goto_2
    if-eqz v1, :cond_d

    .line 216
    .line 217
    if-eq v1, v3, :cond_d

    .line 218
    .line 219
    iget-object v3, v3, Landroidx/recyclerview/widget/D$a;->e:Ljava/util/WeakHashMap;

    .line 220
    .line 221
    invoke-virtual {v3, v0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    :cond_d
    invoke-static {v0, p0}, Lx2/E;->k(Landroid/view/View;Lx2/a;)V

    .line 225
    .line 226
    .line 227
    :cond_e
    :goto_3
    iget-object p0, v2, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 228
    .line 229
    iget-boolean p0, p0, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 230
    .line 231
    if-eqz p0, :cond_f

    .line 232
    .line 233
    move/from16 p0, p3

    .line 234
    .line 235
    iput p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->g:I

    .line 236
    .line 237
    :cond_f
    return v10
.end method

.method public final n(IJ)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v3, p1

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v6, 0x1

    .line 7
    iget-object v7, v0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    iget-object v2, v7, Landroidx/recyclerview/widget/RecyclerView;->K0:Landroidx/recyclerview/widget/RecyclerView$z;

    .line 10
    .line 11
    if-ltz v3, :cond_36

    .line 12
    .line 13
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-ge v3, v4, :cond_36

    .line 18
    .line 19
    iget-boolean v4, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const/16 v9, 0x20

    .line 23
    .line 24
    if-eqz v4, :cond_6

    .line 25
    .line 26
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 27
    .line 28
    if-eqz v4, :cond_4

    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    move v10, v8

    .line 38
    :goto_0
    if-ge v10, v4, :cond_2

    .line 39
    .line 40
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    check-cast v11, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 47
    .line 48
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 49
    .line 50
    .line 51
    move-result v12

    .line 52
    if-nez v12, :cond_1

    .line 53
    .line 54
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 55
    .line 56
    .line 57
    move-result v12

    .line 58
    if-ne v12, v3, :cond_1

    .line 59
    .line 60
    invoke-virtual {v11, v9}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_1
    add-int/2addr v10, v6

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v10, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 67
    .line 68
    iget-boolean v10, v10, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 69
    .line 70
    if-eqz v10, :cond_4

    .line 71
    .line 72
    iget-object v10, v7, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/a;

    .line 73
    .line 74
    invoke-virtual {v10, v3, v8}, Landroidx/recyclerview/widget/a;->f(II)I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-lez v10, :cond_4

    .line 79
    .line 80
    iget-object v11, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 81
    .line 82
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    if-ge v10, v11, :cond_4

    .line 87
    .line 88
    iget-object v11, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 89
    .line 90
    invoke-virtual {v11, v10}, Landroidx/recyclerview/widget/RecyclerView$f;->e(I)J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    move v12, v8

    .line 95
    :goto_1
    if-ge v12, v4, :cond_4

    .line 96
    .line 97
    iget-object v13, v0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    check-cast v13, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 104
    .line 105
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    if-nez v14, :cond_3

    .line 110
    .line 111
    iget-wide v14, v13, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 112
    .line 113
    cmp-long v14, v14, v10

    .line 114
    .line 115
    if-nez v14, :cond_3

    .line 116
    .line 117
    invoke-virtual {v13, v9}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 118
    .line 119
    .line 120
    move-object v11, v13

    .line 121
    goto :goto_3

    .line 122
    :cond_3
    add-int/2addr v12, v6

    .line 123
    goto :goto_1

    .line 124
    :cond_4
    :goto_2
    const/4 v11, 0x0

    .line 125
    :goto_3
    if-eqz v11, :cond_5

    .line 126
    .line 127
    move v4, v6

    .line 128
    goto :goto_4

    .line 129
    :cond_5
    move v4, v8

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    move v4, v8

    .line 132
    const/4 v11, 0x0

    .line 133
    :goto_4
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 134
    .line 135
    iget-object v12, v0, Landroidx/recyclerview/widget/RecyclerView$u;->a:Ljava/util/ArrayList;

    .line 136
    .line 137
    if-nez v11, :cond_1a

    .line 138
    .line 139
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result v11

    .line 143
    move v13, v8

    .line 144
    :goto_5
    if-ge v13, v11, :cond_9

    .line 145
    .line 146
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v14

    .line 150
    check-cast v14, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 151
    .line 152
    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 153
    .line 154
    .line 155
    move-result v15

    .line 156
    if-nez v15, :cond_8

    .line 157
    .line 158
    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 159
    .line 160
    .line 161
    move-result v15

    .line 162
    if-ne v15, v3, :cond_8

    .line 163
    .line 164
    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 165
    .line 166
    .line 167
    move-result v15

    .line 168
    if-nez v15, :cond_8

    .line 169
    .line 170
    iget-boolean v15, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 171
    .line 172
    if-nez v15, :cond_7

    .line 173
    .line 174
    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    if-nez v15, :cond_8

    .line 179
    .line 180
    :cond_7
    invoke-virtual {v14, v9}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 181
    .line 182
    .line 183
    move/from16 v17, v6

    .line 184
    .line 185
    move-object v11, v14

    .line 186
    goto/16 :goto_9

    .line 187
    .line 188
    :cond_8
    add-int/2addr v13, v6

    .line 189
    goto :goto_5

    .line 190
    :cond_9
    iget-object v11, v7, Landroidx/recyclerview/widget/RecyclerView;->f:Landroidx/recyclerview/widget/f;

    .line 191
    .line 192
    iget-object v11, v11, Landroidx/recyclerview/widget/f;->c:Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 195
    .line 196
    .line 197
    move-result v13

    .line 198
    move v14, v8

    .line 199
    :goto_6
    if-ge v14, v13, :cond_b

    .line 200
    .line 201
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v15

    .line 205
    check-cast v15, Landroid/view/View;

    .line 206
    .line 207
    invoke-static {v15}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 208
    .line 209
    .line 210
    move-result-object v16

    .line 211
    move/from16 v17, v6

    .line 212
    .line 213
    invoke-virtual/range {v16 .. v16}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-ne v6, v3, :cond_a

    .line 218
    .line 219
    invoke-virtual/range {v16 .. v16}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-nez v6, :cond_a

    .line 224
    .line 225
    invoke-virtual/range {v16 .. v16}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    if-nez v6, :cond_a

    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_a
    add-int/lit8 v14, v14, 0x1

    .line 233
    .line 234
    move/from16 v6, v17

    .line 235
    .line 236
    goto :goto_6

    .line 237
    :cond_b
    move/from16 v17, v6

    .line 238
    .line 239
    const/4 v15, 0x0

    .line 240
    :goto_7
    if-eqz v15, :cond_f

    .line 241
    .line 242
    invoke-static {v15}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    iget-object v11, v7, Landroidx/recyclerview/widget/RecyclerView;->f:Landroidx/recyclerview/widget/f;

    .line 247
    .line 248
    iget-object v13, v11, Landroidx/recyclerview/widget/f;->a:Landroidx/recyclerview/widget/B;

    .line 249
    .line 250
    iget-object v13, v13, Landroidx/recyclerview/widget/B;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 251
    .line 252
    invoke-virtual {v13, v15}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 253
    .line 254
    .line 255
    move-result v13

    .line 256
    if-ltz v13, :cond_e

    .line 257
    .line 258
    iget-object v14, v11, Landroidx/recyclerview/widget/f;->b:Landroidx/recyclerview/widget/f$a;

    .line 259
    .line 260
    invoke-virtual {v14, v13}, Landroidx/recyclerview/widget/f$a;->d(I)Z

    .line 261
    .line 262
    .line 263
    move-result v16

    .line 264
    if-eqz v16, :cond_d

    .line 265
    .line 266
    invoke-virtual {v14, v13}, Landroidx/recyclerview/widget/f$a;->a(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v11, v15}, Landroidx/recyclerview/widget/f;->l(Landroid/view/View;)V

    .line 270
    .line 271
    .line 272
    iget-object v11, v7, Landroidx/recyclerview/widget/RecyclerView;->f:Landroidx/recyclerview/widget/f;

    .line 273
    .line 274
    invoke-virtual {v11, v15}, Landroidx/recyclerview/widget/f;->j(Landroid/view/View;)I

    .line 275
    .line 276
    .line 277
    move-result v11

    .line 278
    if-eq v11, v1, :cond_c

    .line 279
    .line 280
    iget-object v13, v7, Landroidx/recyclerview/widget/RecyclerView;->f:Landroidx/recyclerview/widget/f;

    .line 281
    .line 282
    invoke-virtual {v13, v11}, Landroidx/recyclerview/widget/f;->c(I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v15}, Landroidx/recyclerview/widget/RecyclerView$u;->l(Landroid/view/View;)V

    .line 286
    .line 287
    .line 288
    const/16 v11, 0x2020

    .line 289
    .line 290
    invoke-virtual {v6, v11}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 291
    .line 292
    .line 293
    move-object v11, v6

    .line 294
    goto :goto_9

    .line 295
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 296
    .line 297
    new-instance v1, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    const-string v2, "layout index should not be -1 after unhiding a view:"

    .line 300
    .line 301
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-static {v7, v1}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_d
    new-instance v0, Ljava/lang/RuntimeException;

    .line 316
    .line 317
    new-instance v1, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    const-string v2, "trying to unhide a view that was not hidden"

    .line 320
    .line 321
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw v0

    .line 335
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 336
    .line 337
    new-instance v1, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    const-string v2, "view is not a child, cannot hide "

    .line 340
    .line 341
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    throw v0

    .line 355
    :cond_f
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 356
    .line 357
    .line 358
    move-result v6

    .line 359
    move v11, v8

    .line 360
    :goto_8
    if-ge v11, v6, :cond_11

    .line 361
    .line 362
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v13

    .line 366
    check-cast v13, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 367
    .line 368
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 369
    .line 370
    .line 371
    move-result v14

    .line 372
    if-nez v14, :cond_10

    .line 373
    .line 374
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->d()I

    .line 375
    .line 376
    .line 377
    move-result v14

    .line 378
    if-ne v14, v3, :cond_10

    .line 379
    .line 380
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$D;->f()Z

    .line 381
    .line 382
    .line 383
    move-result v14

    .line 384
    if-nez v14, :cond_10

    .line 385
    .line 386
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-object v11, v13

    .line 390
    goto :goto_9

    .line 391
    :cond_10
    add-int/lit8 v11, v11, 0x1

    .line 392
    .line 393
    goto :goto_8

    .line 394
    :cond_11
    const/4 v11, 0x0

    .line 395
    :goto_9
    if-eqz v11, :cond_1b

    .line 396
    .line 397
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 398
    .line 399
    .line 400
    move-result v6

    .line 401
    if-eqz v6, :cond_12

    .line 402
    .line 403
    iget-boolean v6, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_12
    iget v6, v11, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 407
    .line 408
    if-ltz v6, :cond_19

    .line 409
    .line 410
    iget-object v13, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 411
    .line 412
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 413
    .line 414
    .line 415
    move-result v13

    .line 416
    if-ge v6, v13, :cond_19

    .line 417
    .line 418
    iget-boolean v6, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 419
    .line 420
    if-nez v6, :cond_14

    .line 421
    .line 422
    iget-object v6, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 423
    .line 424
    iget v13, v11, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 425
    .line 426
    invoke-virtual {v6, v13}, Landroidx/recyclerview/widget/RecyclerView$f;->f(I)I

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    iget v13, v11, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 431
    .line 432
    if-eq v6, v13, :cond_14

    .line 433
    .line 434
    :cond_13
    move v6, v8

    .line 435
    goto :goto_a

    .line 436
    :cond_14
    iget-object v6, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 437
    .line 438
    iget-boolean v13, v6, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 439
    .line 440
    if-eqz v13, :cond_15

    .line 441
    .line 442
    iget-wide v13, v11, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 443
    .line 444
    iget v15, v11, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 445
    .line 446
    invoke-virtual {v6, v15}, Landroidx/recyclerview/widget/RecyclerView$f;->e(I)J

    .line 447
    .line 448
    .line 449
    move-result-wide v15

    .line 450
    cmp-long v6, v13, v15

    .line 451
    .line 452
    if-nez v6, :cond_13

    .line 453
    .line 454
    :cond_15
    move/from16 v6, v17

    .line 455
    .line 456
    :goto_a
    if-nez v6, :cond_18

    .line 457
    .line 458
    const/4 v6, 0x4

    .line 459
    invoke-virtual {v11, v6}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$D;->k()Z

    .line 463
    .line 464
    .line 465
    move-result v6

    .line 466
    if-eqz v6, :cond_16

    .line 467
    .line 468
    iget-object v6, v11, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 469
    .line 470
    invoke-virtual {v7, v6, v8}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 471
    .line 472
    .line 473
    iget-object v6, v11, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 474
    .line 475
    invoke-virtual {v6, v11}, Landroidx/recyclerview/widget/RecyclerView$u;->o(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 476
    .line 477
    .line 478
    goto :goto_b

    .line 479
    :cond_16
    invoke-virtual {v11}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 480
    .line 481
    .line 482
    move-result v6

    .line 483
    if-eqz v6, :cond_17

    .line 484
    .line 485
    iget v6, v11, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 486
    .line 487
    and-int/lit8 v6, v6, -0x21

    .line 488
    .line 489
    iput v6, v11, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 490
    .line 491
    :cond_17
    :goto_b
    invoke-virtual {v0, v11}, Landroidx/recyclerview/widget/RecyclerView$u;->k(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 492
    .line 493
    .line 494
    const/4 v11, 0x0

    .line 495
    goto :goto_c

    .line 496
    :cond_18
    move/from16 v4, v17

    .line 497
    .line 498
    goto :goto_c

    .line 499
    :cond_19
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 500
    .line 501
    new-instance v1, Ljava/lang/StringBuilder;

    .line 502
    .line 503
    const-string v2, "Inconsistency detected. Invalid view holder adapter position"

    .line 504
    .line 505
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    .line 511
    invoke-static {v7, v1}, LH/a;->c(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    throw v0

    .line 519
    :cond_1a
    move/from16 v17, v6

    .line 520
    .line 521
    :cond_1b
    :goto_c
    if-nez v11, :cond_2b

    .line 522
    .line 523
    iget-object v6, v7, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/a;

    .line 524
    .line 525
    invoke-virtual {v6, v3, v8}, Landroidx/recyclerview/widget/a;->f(II)I

    .line 526
    .line 527
    .line 528
    move-result v6

    .line 529
    if-ltz v6, :cond_2c

    .line 530
    .line 531
    iget-object v13, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 532
    .line 533
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 534
    .line 535
    .line 536
    move-result v13

    .line 537
    if-ge v6, v13, :cond_2c

    .line 538
    .line 539
    iget-object v13, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 540
    .line 541
    invoke-virtual {v13, v6}, Landroidx/recyclerview/widget/RecyclerView$f;->f(I)I

    .line 542
    .line 543
    .line 544
    move-result v13

    .line 545
    iget-object v14, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 546
    .line 547
    iget-boolean v15, v14, Landroidx/recyclerview/widget/RecyclerView$f;->b:Z

    .line 548
    .line 549
    if-eqz v15, :cond_23

    .line 550
    .line 551
    invoke-virtual {v14, v6}, Landroidx/recyclerview/widget/RecyclerView$f;->e(I)J

    .line 552
    .line 553
    .line 554
    move-result-wide v14

    .line 555
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 556
    .line 557
    .line 558
    move-result v11

    .line 559
    add-int/lit8 v11, v11, -0x1

    .line 560
    .line 561
    :goto_d
    if-ltz v11, :cond_1f

    .line 562
    .line 563
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v16

    .line 567
    move/from16 v18, v1

    .line 568
    .line 569
    move-object/from16 v1, v16

    .line 570
    .line 571
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 572
    .line 573
    move/from16 v19, v6

    .line 574
    .line 575
    iget-wide v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 576
    .line 577
    cmp-long v5, v5, v14

    .line 578
    .line 579
    if-nez v5, :cond_1e

    .line 580
    .line 581
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->r()Z

    .line 582
    .line 583
    .line 584
    move-result v5

    .line 585
    if-nez v5, :cond_1e

    .line 586
    .line 587
    iget v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 588
    .line 589
    if-ne v13, v5, :cond_1d

    .line 590
    .line 591
    invoke-virtual {v1, v9}, Landroidx/recyclerview/widget/RecyclerView$D;->a(I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->j()Z

    .line 595
    .line 596
    .line 597
    move-result v5

    .line 598
    if-eqz v5, :cond_1c

    .line 599
    .line 600
    iget-boolean v5, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 601
    .line 602
    if-nez v5, :cond_1c

    .line 603
    .line 604
    iget v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 605
    .line 606
    and-int/lit8 v5, v5, -0xf

    .line 607
    .line 608
    or-int/lit8 v5, v5, 0x2

    .line 609
    .line 610
    iput v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 611
    .line 612
    :cond_1c
    move-object v11, v1

    .line 613
    goto :goto_f

    .line 614
    :cond_1d
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 618
    .line 619
    invoke-virtual {v7, v1, v8}, Landroidx/recyclerview/widget/RecyclerView;->removeDetachedView(Landroid/view/View;Z)V

    .line 620
    .line 621
    .line 622
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->O(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    const/4 v5, 0x0

    .line 627
    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 628
    .line 629
    iput-boolean v8, v1, Landroidx/recyclerview/widget/RecyclerView$D;->o:Z

    .line 630
    .line 631
    iget v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 632
    .line 633
    and-int/lit8 v5, v5, -0x21

    .line 634
    .line 635
    iput v5, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 636
    .line 637
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->k(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 638
    .line 639
    .line 640
    :cond_1e
    add-int/lit8 v11, v11, -0x1

    .line 641
    .line 642
    move/from16 v1, v18

    .line 643
    .line 644
    move/from16 v6, v19

    .line 645
    .line 646
    goto :goto_d

    .line 647
    :cond_1f
    move/from16 v18, v1

    .line 648
    .line 649
    move/from16 v19, v6

    .line 650
    .line 651
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 652
    .line 653
    .line 654
    move-result v1

    .line 655
    add-int/lit8 v1, v1, -0x1

    .line 656
    .line 657
    :goto_e
    if-ltz v1, :cond_21

    .line 658
    .line 659
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v5

    .line 663
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 664
    .line 665
    iget-wide v11, v5, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 666
    .line 667
    cmp-long v6, v11, v14

    .line 668
    .line 669
    if-nez v6, :cond_22

    .line 670
    .line 671
    invoke-virtual {v5}, Landroidx/recyclerview/widget/RecyclerView$D;->f()Z

    .line 672
    .line 673
    .line 674
    move-result v6

    .line 675
    if-nez v6, :cond_22

    .line 676
    .line 677
    iget v6, v5, Landroidx/recyclerview/widget/RecyclerView$D;->f:I

    .line 678
    .line 679
    if-ne v13, v6, :cond_20

    .line 680
    .line 681
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-object v11, v5

    .line 685
    goto :goto_f

    .line 686
    :cond_20
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->i(I)V

    .line 687
    .line 688
    .line 689
    :cond_21
    const/4 v11, 0x0

    .line 690
    goto :goto_f

    .line 691
    :cond_22
    add-int/lit8 v1, v1, -0x1

    .line 692
    .line 693
    goto :goto_e

    .line 694
    :goto_f
    if-eqz v11, :cond_23

    .line 695
    .line 696
    move/from16 v1, v19

    .line 697
    .line 698
    iput v1, v11, Landroidx/recyclerview/widget/RecyclerView$D;->c:I

    .line 699
    .line 700
    move/from16 v4, v17

    .line 701
    .line 702
    :cond_23
    if-nez v11, :cond_25

    .line 703
    .line 704
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$u;->d()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    invoke-virtual {v1, v13}, Landroidx/recyclerview/widget/RecyclerView$t;->b(I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 709
    .line 710
    .line 711
    move-result-object v1

    .line 712
    if-eqz v1, :cond_24

    .line 713
    .line 714
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->o()V

    .line 715
    .line 716
    .line 717
    sget-object v5, Landroidx/recyclerview/widget/RecyclerView;->d1:[I

    .line 718
    .line 719
    :cond_24
    move-object v11, v1

    .line 720
    :cond_25
    if-nez v11, :cond_2b

    .line 721
    .line 722
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    .line 723
    .line 724
    .line 725
    move-result-wide v5

    .line 726
    const-wide v9, 0x7fffffffffffffffL

    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    cmp-long v1, p2, v9

    .line 732
    .line 733
    const-wide/16 v9, 0x0

    .line 734
    .line 735
    if-eqz v1, :cond_28

    .line 736
    .line 737
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 738
    .line 739
    invoke-virtual {v1, v13}, Landroidx/recyclerview/widget/RecyclerView$t;->c(I)Landroidx/recyclerview/widget/RecyclerView$t$a;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    iget-wide v11, v1, Landroidx/recyclerview/widget/RecyclerView$t$a;->c:J

    .line 744
    .line 745
    cmp-long v1, v11, v9

    .line 746
    .line 747
    if-eqz v1, :cond_27

    .line 748
    .line 749
    add-long/2addr v11, v5

    .line 750
    cmp-long v1, v11, p2

    .line 751
    .line 752
    if-gez v1, :cond_26

    .line 753
    .line 754
    goto :goto_10

    .line 755
    :cond_26
    move v1, v8

    .line 756
    goto :goto_11

    .line 757
    :cond_27
    :goto_10
    move/from16 v1, v17

    .line 758
    .line 759
    :goto_11
    if-nez v1, :cond_28

    .line 760
    .line 761
    const/16 v16, 0x0

    .line 762
    .line 763
    return-object v16

    .line 764
    :cond_28
    iget-object v1, v7, Landroidx/recyclerview/widget/RecyclerView;->y:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 765
    .line 766
    invoke-virtual {v1, v7, v13}, Landroidx/recyclerview/widget/RecyclerView$f;->c(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 767
    .line 768
    .line 769
    move-result-object v11

    .line 770
    sget-boolean v1, Landroidx/recyclerview/widget/RecyclerView;->h1:Z

    .line 771
    .line 772
    if-eqz v1, :cond_29

    .line 773
    .line 774
    iget-object v1, v11, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 775
    .line 776
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->I(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 777
    .line 778
    .line 779
    move-result-object v1

    .line 780
    if-eqz v1, :cond_29

    .line 781
    .line 782
    new-instance v12, Ljava/lang/ref/WeakReference;

    .line 783
    .line 784
    invoke-direct {v12, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 785
    .line 786
    .line 787
    iput-object v12, v11, Landroidx/recyclerview/widget/RecyclerView$D;->b:Ljava/lang/ref/WeakReference;

    .line 788
    .line 789
    :cond_29
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    .line 790
    .line 791
    .line 792
    move-result-wide v14

    .line 793
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$u;->g:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 794
    .line 795
    sub-long/2addr v14, v5

    .line 796
    invoke-virtual {v1, v13}, Landroidx/recyclerview/widget/RecyclerView$t;->c(I)Landroidx/recyclerview/widget/RecyclerView$t$a;

    .line 797
    .line 798
    .line 799
    move-result-object v1

    .line 800
    iget-wide v5, v1, Landroidx/recyclerview/widget/RecyclerView$t$a;->c:J

    .line 801
    .line 802
    cmp-long v9, v5, v9

    .line 803
    .line 804
    if-nez v9, :cond_2a

    .line 805
    .line 806
    goto :goto_12

    .line 807
    :cond_2a
    const-wide/16 v9, 0x4

    .line 808
    .line 809
    div-long/2addr v5, v9

    .line 810
    const-wide/16 v12, 0x3

    .line 811
    .line 812
    mul-long/2addr v5, v12

    .line 813
    div-long/2addr v14, v9

    .line 814
    add-long/2addr v14, v5

    .line 815
    :goto_12
    iput-wide v14, v1, Landroidx/recyclerview/widget/RecyclerView$t$a;->c:J

    .line 816
    .line 817
    :cond_2b
    move v6, v4

    .line 818
    move-object v1, v11

    .line 819
    goto :goto_13

    .line 820
    :cond_2c
    move v1, v6

    .line 821
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 822
    .line 823
    const-string v4, "Inconsistency detected. Invalid item position "

    .line 824
    .line 825
    const-string v5, "(offset:"

    .line 826
    .line 827
    const-string v6, ").state:"

    .line 828
    .line 829
    invoke-static {v4, v3, v5, v1, v6}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 830
    .line 831
    .line 832
    move-result-object v1

    .line 833
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 834
    .line 835
    .line 836
    move-result v2

    .line 837
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 838
    .line 839
    .line 840
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 841
    .line 842
    .line 843
    move-result-object v2

    .line 844
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 845
    .line 846
    .line 847
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v1

    .line 851
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 852
    .line 853
    .line 854
    throw v0

    .line 855
    :goto_13
    if-eqz v6, :cond_2e

    .line 856
    .line 857
    iget-boolean v4, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 858
    .line 859
    if-nez v4, :cond_2e

    .line 860
    .line 861
    iget v4, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 862
    .line 863
    and-int/lit16 v5, v4, 0x2000

    .line 864
    .line 865
    if-eqz v5, :cond_2d

    .line 866
    .line 867
    move/from16 v5, v17

    .line 868
    .line 869
    goto :goto_14

    .line 870
    :cond_2d
    move v5, v8

    .line 871
    :goto_14
    if-eqz v5, :cond_2e

    .line 872
    .line 873
    and-int/lit16 v4, v4, -0x2001

    .line 874
    .line 875
    iput v4, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 876
    .line 877
    iget-boolean v4, v2, Landroidx/recyclerview/widget/RecyclerView$z;->j:Z

    .line 878
    .line 879
    if-eqz v4, :cond_2e

    .line 880
    .line 881
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView$k;->a(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 882
    .line 883
    .line 884
    iget-object v4, v7, Landroidx/recyclerview/widget/RecyclerView;->s0:Landroidx/recyclerview/widget/RecyclerView$k;

    .line 885
    .line 886
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->e()Ljava/util/List;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 890
    .line 891
    .line 892
    new-instance v4, Landroidx/recyclerview/widget/RecyclerView$k$b;

    .line 893
    .line 894
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 895
    .line 896
    .line 897
    invoke-virtual {v4, v1}, Landroidx/recyclerview/widget/RecyclerView$k$b;->a(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v7, v1, v4}, Landroidx/recyclerview/widget/RecyclerView;->f0(Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$k$b;)V

    .line 901
    .line 902
    .line 903
    :cond_2e
    iget-boolean v2, v2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 904
    .line 905
    if-eqz v2, :cond_2f

    .line 906
    .line 907
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->g()Z

    .line 908
    .line 909
    .line 910
    move-result v2

    .line 911
    if-eqz v2, :cond_2f

    .line 912
    .line 913
    iput v3, v1, Landroidx/recyclerview/widget/RecyclerView$D;->g:I

    .line 914
    .line 915
    goto :goto_16

    .line 916
    :cond_2f
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->g()Z

    .line 917
    .line 918
    .line 919
    move-result v2

    .line 920
    if-eqz v2, :cond_32

    .line 921
    .line 922
    iget v2, v1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 923
    .line 924
    and-int/lit8 v2, v2, 0x2

    .line 925
    .line 926
    if-eqz v2, :cond_30

    .line 927
    .line 928
    move/from16 v2, v17

    .line 929
    .line 930
    goto :goto_15

    .line 931
    :cond_30
    move v2, v8

    .line 932
    :goto_15
    if-nez v2, :cond_32

    .line 933
    .line 934
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->h()Z

    .line 935
    .line 936
    .line 937
    move-result v2

    .line 938
    if-eqz v2, :cond_31

    .line 939
    .line 940
    goto :goto_17

    .line 941
    :cond_31
    :goto_16
    move v0, v8

    .line 942
    goto :goto_18

    .line 943
    :cond_32
    :goto_17
    iget-object v2, v7, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/a;

    .line 944
    .line 945
    invoke-virtual {v2, v3, v8}, Landroidx/recyclerview/widget/a;->f(II)I

    .line 946
    .line 947
    .line 948
    move-result v2

    .line 949
    move-wide/from16 v4, p2

    .line 950
    .line 951
    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/RecyclerView$u;->m(Landroidx/recyclerview/widget/RecyclerView$D;IIJ)Z

    .line 952
    .line 953
    .line 954
    move-result v0

    .line 955
    :goto_18
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 956
    .line 957
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 958
    .line 959
    .line 960
    move-result-object v3

    .line 961
    if-nez v3, :cond_33

    .line 962
    .line 963
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView;->generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 964
    .line 965
    .line 966
    move-result-object v3

    .line 967
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 968
    .line 969
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 970
    .line 971
    .line 972
    goto :goto_19

    .line 973
    :cond_33
    invoke-virtual {v7, v3}, Landroidx/recyclerview/widget/RecyclerView;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 974
    .line 975
    .line 976
    move-result v4

    .line 977
    if-nez v4, :cond_34

    .line 978
    .line 979
    invoke-virtual {v7, v3}, Landroidx/recyclerview/widget/RecyclerView;->generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;

    .line 980
    .line 981
    .line 982
    move-result-object v3

    .line 983
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 984
    .line 985
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 986
    .line 987
    .line 988
    goto :goto_19

    .line 989
    :cond_34
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 990
    .line 991
    :goto_19
    iput-object v1, v3, Landroidx/recyclerview/widget/RecyclerView$o;->a:Landroidx/recyclerview/widget/RecyclerView$D;

    .line 992
    .line 993
    if-eqz v6, :cond_35

    .line 994
    .line 995
    if-eqz v0, :cond_35

    .line 996
    .line 997
    move/from16 v6, v17

    .line 998
    .line 999
    goto :goto_1a

    .line 1000
    :cond_35
    move v6, v8

    .line 1001
    :goto_1a
    iput-boolean v6, v3, Landroidx/recyclerview/widget/RecyclerView$o;->d:Z

    .line 1002
    .line 1003
    return-object v1

    .line 1004
    :cond_36
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 1005
    .line 1006
    const-string v1, "Invalid item position "

    .line 1007
    .line 1008
    const-string v4, "("

    .line 1009
    .line 1010
    const-string v5, "). Item count:"

    .line 1011
    .line 1012
    invoke-static {v1, v3, v4, v3, v5}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v1

    .line 1016
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 1017
    .line 1018
    .line 1019
    move-result v2

    .line 1020
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1021
    .line 1022
    .line 1023
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v2

    .line 1027
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1028
    .line 1029
    .line 1030
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v1

    .line 1034
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 1035
    .line 1036
    .line 1037
    throw v0
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    iget-boolean v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->b:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    const/4 p0, 0x0

    .line 17
    iput-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->n:Landroidx/recyclerview/widget/RecyclerView$u;

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    iput-boolean p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->o:Z

    .line 21
    .line 22
    iget p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 23
    .line 24
    and-int/lit8 p0, p0, -0x21

    .line 25
    .line 26
    iput p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->j:I

    .line 27
    .line 28
    return-void
.end method

.method public final p()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->H:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, v0, Landroidx/recyclerview/widget/RecyclerView$n;->k:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->e:I

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView$u;->f:I

    .line 15
    .line 16
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$u;->c:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    :goto_1
    if-ltz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget v3, p0, Landroidx/recyclerview/widget/RecyclerView$u;->f:I

    .line 31
    .line 32
    if-le v2, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView$u;->i(I)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    return-void
.end method
