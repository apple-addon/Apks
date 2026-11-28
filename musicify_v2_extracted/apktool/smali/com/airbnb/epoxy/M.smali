.class public Lcom/airbnb/epoxy/M;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/M$a;,
        Lcom/airbnb/epoxy/M$b;
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/L;

.field public final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/airbnb/epoxy/K;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/ArrayList;

.field public final d:Lcom/airbnb/epoxy/M$b;

.field public final e:Lcom/airbnb/epoxy/M$a;

.field public f:Landroidx/recyclerview/widget/RecyclerView;

.field public g:Landroidx/recyclerview/widget/RecyclerView$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/RecyclerView$f<",
            "*>;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/HashMap;

.field public i:Z

.field public final j:Z

.field public k:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/airbnb/epoxy/L;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/L;-><init>(Lcom/airbnb/epoxy/M;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->a:Lcom/airbnb/epoxy/L;

    .line 10
    .line 11
    new-instance v0, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->b:Landroid/util/SparseArray;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, Lcom/airbnb/epoxy/M$b;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/M$b;-><init>(Lcom/airbnb/epoxy/M;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->d:Lcom/airbnb/epoxy/M$b;

    .line 31
    .line 32
    new-instance v0, Lcom/airbnb/epoxy/M$a;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/M$a;-><init>(Lcom/airbnb/epoxy/M;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->e:Lcom/airbnb/epoxy/M$a;

    .line 38
    .line 39
    new-instance v0, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->h:Ljava/util/HashMap;

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p0, Lcom/airbnb/epoxy/M;->j:Z

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->d:Lcom/airbnb/epoxy/M$b;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroidx/recyclerview/widget/RecyclerView$p;)V

    .line 17
    .line 18
    .line 19
    const v0, 0x7f0a0368

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->b:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->d:Lcom/airbnb/epoxy/M$b;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->i0:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :goto_0
    const v0, 0x7f0a0368

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    return-void
.end method

.method public final d(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lcom/airbnb/epoxy/M;->a:Lcom/airbnb/epoxy/L;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lcom/airbnb/epoxy/M;->e(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void

    .line 27
    :cond_2
    invoke-virtual {p0, v1}, Lcom/airbnb/epoxy/M;->e(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final e(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    iget-object v2, p0, Lcom/airbnb/epoxy/M;->g:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 13
    .line 14
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_2

    .line 19
    .line 20
    iget-object v2, p0, Lcom/airbnb/epoxy/M;->g:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/airbnb/epoxy/M;->e:Lcom/airbnb/epoxy/M$a;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/airbnb/epoxy/M;->g:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 33
    .line 34
    :cond_2
    if-eqz p1, :cond_3

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {p0, p1, v1}, Lcom/airbnb/epoxy/M;->f(Landroid/view/View;Z)V

    .line 38
    .line 39
    .line 40
    :cond_3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x0

    .line 45
    move v3, v2

    .line 46
    :goto_0
    if-ge v3, v1, :cond_5

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    if-eqz v4, :cond_4

    .line 53
    .line 54
    if-eq v4, p1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0, v4, v2}, Lcom/airbnb/epoxy/M;->f(Landroid/view/View;Z)V

    .line 57
    .line 58
    .line 59
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    :goto_1
    return-void
.end method

.method public final f(Landroid/view/View;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_4

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-ne v1, v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v1, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_1
    instance-of v2, v1, Lcom/airbnb/epoxy/J;

    .line 26
    .line 27
    if-eqz v2, :cond_5

    .line 28
    .line 29
    check-cast v1, Lcom/airbnb/epoxy/J;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/airbnb/epoxy/J;->s()V

    .line 32
    .line 33
    .line 34
    iget-object v2, v1, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 35
    .line 36
    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/airbnb/epoxy/M;->g(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ZLcom/airbnb/epoxy/J;)V

    .line 37
    .line 38
    .line 39
    instance-of p1, v2, Lcom/airbnb/epoxy/Y;

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    check-cast v2, Lcom/airbnb/epoxy/Y;

    .line 44
    .line 45
    iget-object p1, v2, Lcom/airbnb/epoxy/Y;->b:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lcom/airbnb/epoxy/J;

    .line 62
    .line 63
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 64
    .line 65
    instance-of v3, v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    if-eqz v3, :cond_4

    .line 68
    .line 69
    const-string v3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView"

    .line 70
    .line 71
    if-eqz p2, :cond_3

    .line 72
    .line 73
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 77
    .line 78
    iget-object v3, p0, Lcom/airbnb/epoxy/M;->h:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_3
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Lcom/airbnb/epoxy/M;->h(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_3
    const-string v2, "groupChildHolder.itemView"

    .line 93
    .line 94
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 95
    .line 96
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0, v3, p2, v1}, Lcom/airbnb/epoxy/M;->g(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ZLcom/airbnb/epoxy/J;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    :goto_4
    return-void
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ZLcom/airbnb/epoxy/J;)V
    .locals 11

    .line 1
    iget-object v0, p4, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    const-string v1, "epoxyHolder.itemView"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lcom/airbnb/epoxy/M;->b:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    new-instance v3, Lcom/airbnb/epoxy/K;

    .line 21
    .line 22
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-direct {v3, v4}, Lcom/airbnb/epoxy/K;-><init>(Ljava/lang/Integer;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v1, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, -0x1

    .line 47
    if-eq v1, v2, :cond_1

    .line 48
    .line 49
    move-object v1, v3

    .line 50
    check-cast v1, Lcom/airbnb/epoxy/K;

    .line 51
    .line 52
    iget v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 53
    .line 54
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eq v2, v4, :cond_1

    .line 59
    .line 60
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    const/4 v4, 0x0

    .line 65
    iput-boolean v4, v1, Lcom/airbnb/epoxy/K;->j:Z

    .line 66
    .line 67
    iput-boolean v4, v1, Lcom/airbnb/epoxy/K;->k:Z

    .line 68
    .line 69
    iput-boolean v4, v1, Lcom/airbnb/epoxy/K;->l:Z

    .line 70
    .line 71
    iput v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    iput-object v2, v1, Lcom/airbnb/epoxy/K;->n:Ljava/lang/Integer;

    .line 75
    .line 76
    iput-object v2, v1, Lcom/airbnb/epoxy/K;->o:Ljava/lang/Integer;

    .line 77
    .line 78
    iput-object v2, v1, Lcom/airbnb/epoxy/K;->p:Ljava/lang/Integer;

    .line 79
    .line 80
    :cond_1
    :goto_0
    check-cast v3, Lcom/airbnb/epoxy/K;

    .line 81
    .line 82
    const-string v1, "parent"

    .line 83
    .line 84
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, v3, Lcom/airbnb/epoxy/K;->a:Landroid/graphics/Rect;

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/graphics/Rect;->setEmpty()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    const/4 v4, 0x1

    .line 97
    const/4 v8, 0x0

    .line 98
    if-eqz v2, :cond_2

    .line 99
    .line 100
    if-nez p3, :cond_2

    .line 101
    .line 102
    move v2, v4

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    move v2, v8

    .line 105
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    iput v5, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    iput v5, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    iput v5, v3, Lcom/airbnb/epoxy/K;->g:I

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    iput p1, v3, Lcom/airbnb/epoxy/K;->h:I

    .line 128
    .line 129
    if-eqz v2, :cond_3

    .line 130
    .line 131
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    goto :goto_2

    .line 136
    :cond_3
    move p1, v8

    .line 137
    :goto_2
    iput p1, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 138
    .line 139
    if-eqz v2, :cond_4

    .line 140
    .line 141
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    move p1, v8

    .line 147
    :goto_3
    iput p1, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 148
    .line 149
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    iput p1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 154
    .line 155
    iget v0, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 156
    .line 157
    if-lez v0, :cond_18

    .line 158
    .line 159
    iget v0, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 160
    .line 161
    if-lez v0, :cond_18

    .line 162
    .line 163
    iget-boolean v0, v3, Lcom/airbnb/epoxy/K;->k:Z

    .line 164
    .line 165
    if-nez p3, :cond_5

    .line 166
    .line 167
    if-nez p1, :cond_5

    .line 168
    .line 169
    iget p1, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 170
    .line 171
    if-lez p1, :cond_5

    .line 172
    .line 173
    iget p1, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 174
    .line 175
    if-lez p1, :cond_5

    .line 176
    .line 177
    move p1, v4

    .line 178
    goto :goto_4

    .line 179
    :cond_5
    move p1, v8

    .line 180
    :goto_4
    iput-boolean p1, v3, Lcom/airbnb/epoxy/K;->k:Z

    .line 181
    .line 182
    if-eq p1, v0, :cond_7

    .line 183
    .line 184
    if-eqz p1, :cond_6

    .line 185
    .line 186
    invoke-virtual {p4, v8}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 187
    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_6
    invoke-virtual {p4, v4}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 191
    .line 192
    .line 193
    :cond_7
    :goto_5
    iget-object p1, p0, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 194
    .line 195
    if-eqz p1, :cond_b

    .line 196
    .line 197
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    iget-boolean v0, v3, Lcom/airbnb/epoxy/K;->i:Z

    .line 202
    .line 203
    if-nez p3, :cond_9

    .line 204
    .line 205
    if-nez p1, :cond_8

    .line 206
    .line 207
    iget p1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 208
    .line 209
    if-nez p1, :cond_9

    .line 210
    .line 211
    iget p1, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 212
    .line 213
    if-lez p1, :cond_9

    .line 214
    .line 215
    iget p1, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 216
    .line 217
    if-lez p1, :cond_9

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_8
    iget v1, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 221
    .line 222
    iget v2, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 223
    .line 224
    mul-int/2addr v1, v2

    .line 225
    iget v2, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 226
    .line 227
    iget v5, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 228
    .line 229
    mul-int/2addr v2, v5

    .line 230
    int-to-float v2, v2

    .line 231
    int-to-float v1, v1

    .line 232
    div-float/2addr v2, v1

    .line 233
    const/16 v1, 0x64

    .line 234
    .line 235
    int-to-float v1, v1

    .line 236
    mul-float/2addr v2, v1

    .line 237
    iget v1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 238
    .line 239
    if-nez v1, :cond_9

    .line 240
    .line 241
    int-to-float p1, p1

    .line 242
    cmpl-float p1, v2, p1

    .line 243
    .line 244
    if-ltz p1, :cond_9

    .line 245
    .line 246
    :goto_6
    move p1, v4

    .line 247
    goto :goto_7

    .line 248
    :cond_9
    move p1, v8

    .line 249
    :goto_7
    iput-boolean p1, v3, Lcom/airbnb/epoxy/K;->i:Z

    .line 250
    .line 251
    if-eq p1, v0, :cond_b

    .line 252
    .line 253
    if-eqz p1, :cond_a

    .line 254
    .line 255
    const/4 p1, 0x5

    .line 256
    invoke-virtual {p4, p1}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 257
    .line 258
    .line 259
    goto :goto_8

    .line 260
    :cond_a
    const/4 p1, 0x6

    .line 261
    invoke-virtual {p4, p1}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 262
    .line 263
    .line 264
    :cond_b
    :goto_8
    iget-boolean p1, v3, Lcom/airbnb/epoxy/K;->l:Z

    .line 265
    .line 266
    const/4 v0, 0x2

    .line 267
    if-nez p3, :cond_d

    .line 268
    .line 269
    iget v1, v3, Lcom/airbnb/epoxy/K;->g:I

    .line 270
    .line 271
    iget v2, v3, Lcom/airbnb/epoxy/K;->h:I

    .line 272
    .line 273
    mul-int/2addr v1, v2

    .line 274
    div-int/2addr v1, v0

    .line 275
    iget v2, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 276
    .line 277
    iget v5, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 278
    .line 279
    mul-int/2addr v2, v5

    .line 280
    iget v5, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 281
    .line 282
    iget v6, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 283
    .line 284
    mul-int/2addr v5, v6

    .line 285
    iget v6, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 286
    .line 287
    if-nez v6, :cond_d

    .line 288
    .line 289
    if-lt v2, v1, :cond_c

    .line 290
    .line 291
    if-lt v5, v1, :cond_d

    .line 292
    .line 293
    goto :goto_9

    .line 294
    :cond_c
    if-ne v2, v5, :cond_d

    .line 295
    .line 296
    :goto_9
    move v1, v4

    .line 297
    goto :goto_a

    .line 298
    :cond_d
    move v1, v8

    .line 299
    :goto_a
    iput-boolean v1, v3, Lcom/airbnb/epoxy/K;->l:Z

    .line 300
    .line 301
    if-eq v1, p1, :cond_f

    .line 302
    .line 303
    if-eqz v1, :cond_e

    .line 304
    .line 305
    invoke-virtual {p4, v0}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 306
    .line 307
    .line 308
    goto :goto_b

    .line 309
    :cond_e
    const/4 p1, 0x3

    .line 310
    invoke-virtual {p4, p1}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 311
    .line 312
    .line 313
    :cond_f
    :goto_b
    iget-boolean p1, v3, Lcom/airbnb/epoxy/K;->j:Z

    .line 314
    .line 315
    if-nez p3, :cond_10

    .line 316
    .line 317
    iget p3, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 318
    .line 319
    if-nez p3, :cond_10

    .line 320
    .line 321
    iget p3, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 322
    .line 323
    iget v0, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 324
    .line 325
    if-ne p3, v0, :cond_10

    .line 326
    .line 327
    iget p3, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 328
    .line 329
    iget v0, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 330
    .line 331
    if-ne p3, v0, :cond_10

    .line 332
    .line 333
    move p3, v4

    .line 334
    goto :goto_c

    .line 335
    :cond_10
    move p3, v8

    .line 336
    :goto_c
    iput-boolean p3, v3, Lcom/airbnb/epoxy/K;->j:Z

    .line 337
    .line 338
    if-eq p3, p1, :cond_11

    .line 339
    .line 340
    if-eqz p3, :cond_11

    .line 341
    .line 342
    const/4 p1, 0x4

    .line 343
    invoke-virtual {p4, p1}, Lcom/airbnb/epoxy/J;->v(I)V

    .line 344
    .line 345
    .line 346
    :cond_11
    iget p1, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 347
    .line 348
    iget-object p3, v3, Lcom/airbnb/epoxy/K;->n:Ljava/lang/Integer;

    .line 349
    .line 350
    if-nez p3, :cond_12

    .line 351
    .line 352
    goto :goto_d

    .line 353
    :cond_12
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 354
    .line 355
    .line 356
    move-result p3

    .line 357
    if-ne p1, p3, :cond_15

    .line 358
    .line 359
    iget p1, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 360
    .line 361
    iget-object p3, v3, Lcom/airbnb/epoxy/K;->o:Ljava/lang/Integer;

    .line 362
    .line 363
    if-nez p3, :cond_13

    .line 364
    .line 365
    goto :goto_d

    .line 366
    :cond_13
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 367
    .line 368
    .line 369
    move-result p3

    .line 370
    if-ne p1, p3, :cond_15

    .line 371
    .line 372
    iget p1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 373
    .line 374
    iget-object p3, v3, Lcom/airbnb/epoxy/K;->p:Ljava/lang/Integer;

    .line 375
    .line 376
    if-nez p3, :cond_14

    .line 377
    .line 378
    goto :goto_d

    .line 379
    :cond_14
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 380
    .line 381
    .line 382
    move-result p3

    .line 383
    if-eq p1, p3, :cond_18

    .line 384
    .line 385
    :cond_15
    :goto_d
    iget-boolean p1, p0, Lcom/airbnb/epoxy/M;->j:Z

    .line 386
    .line 387
    if-eqz p1, :cond_17

    .line 388
    .line 389
    iget p1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 390
    .line 391
    const/16 p3, 0x8

    .line 392
    .line 393
    if-ne p1, p3, :cond_16

    .line 394
    .line 395
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->s()V

    .line 396
    .line 397
    .line 398
    iget-object v5, p4, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 399
    .line 400
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v10

    .line 404
    const/4 v6, 0x0

    .line 405
    move v7, v6

    .line 406
    move v9, v8

    .line 407
    invoke-virtual/range {v5 .. v10}, Lcom/airbnb/epoxy/w;->w(FFIILjava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto :goto_e

    .line 411
    :cond_16
    iget p1, v3, Lcom/airbnb/epoxy/K;->c:I

    .line 412
    .line 413
    int-to-float p1, p1

    .line 414
    const/high16 p3, 0x42c80000    # 100.0f

    .line 415
    .line 416
    div-float p1, p3, p1

    .line 417
    .line 418
    iget v8, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 419
    .line 420
    int-to-float v0, v8

    .line 421
    mul-float v6, p1, v0

    .line 422
    .line 423
    iget p1, v3, Lcom/airbnb/epoxy/K;->d:I

    .line 424
    .line 425
    int-to-float p1, p1

    .line 426
    div-float/2addr p3, p1

    .line 427
    iget v9, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 428
    .line 429
    int-to-float p1, v9

    .line 430
    mul-float v7, p3, p1

    .line 431
    .line 432
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->s()V

    .line 433
    .line 434
    .line 435
    iget-object v5, p4, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 436
    .line 437
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v10

    .line 441
    invoke-virtual/range {v5 .. v10}, Lcom/airbnb/epoxy/w;->w(FFIILjava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    :cond_17
    :goto_e
    iget p1, v3, Lcom/airbnb/epoxy/K;->e:I

    .line 445
    .line 446
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    iput-object p1, v3, Lcom/airbnb/epoxy/K;->n:Ljava/lang/Integer;

    .line 451
    .line 452
    iget p1, v3, Lcom/airbnb/epoxy/K;->f:I

    .line 453
    .line 454
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 455
    .line 456
    .line 457
    move-result-object p1

    .line 458
    iput-object p1, v3, Lcom/airbnb/epoxy/K;->o:Ljava/lang/Integer;

    .line 459
    .line 460
    iget p1, v3, Lcom/airbnb/epoxy/K;->m:I

    .line 461
    .line 462
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 463
    .line 464
    .line 465
    move-result-object p1

    .line 466
    iput-object p1, v3, Lcom/airbnb/epoxy/K;->p:Ljava/lang/Integer;

    .line 467
    .line 468
    instance-of p1, p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 469
    .line 470
    if-eqz p1, :cond_18

    .line 471
    .line 472
    iget-object p0, p0, Lcom/airbnb/epoxy/M;->h:Ljava/util/HashMap;

    .line 473
    .line 474
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object p0

    .line 478
    check-cast p0, Lcom/airbnb/epoxy/M;

    .line 479
    .line 480
    if-eqz p0, :cond_18

    .line 481
    .line 482
    invoke-virtual {p0, v4}, Lcom/airbnb/epoxy/M;->d(Z)V

    .line 483
    .line 484
    .line 485
    :cond_18
    return-void
.end method

.method public final h(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0368

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/airbnb/epoxy/M;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/airbnb/epoxy/M;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/airbnb/epoxy/M;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 18
    .line 19
    iput-object v1, v0, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/M;->h:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    return-void
.end method
