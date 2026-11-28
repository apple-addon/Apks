.class public abstract Lcom/airbnb/epoxy/f;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/airbnb/epoxy/J;",
        ">;"
    }
.end annotation


# instance fields
.field public d:I

.field public final e:Lcom/airbnb/epoxy/o0;

.field public final f:Lcom/airbnb/epoxy/h;

.field public g:Lcom/airbnb/epoxy/m0;

.field public final h:Lcom/airbnb/epoxy/f$a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 6
    .line 7
    new-instance v1, Lcom/airbnb/epoxy/o0;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/airbnb/epoxy/f;->e:Lcom/airbnb/epoxy/o0;

    .line 13
    .line 14
    new-instance v1, Lcom/airbnb/epoxy/h;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/airbnb/epoxy/h;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 20
    .line 21
    new-instance v1, Lcom/airbnb/epoxy/m0;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/airbnb/epoxy/m0;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 27
    .line 28
    new-instance v1, Lcom/airbnb/epoxy/f$a;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/airbnb/epoxy/f$a;-><init>(Lcom/airbnb/epoxy/f;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/airbnb/epoxy/f;->h:Lcom/airbnb/epoxy/f$a;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->u(Z)V

    .line 36
    .line 37
    .line 38
    iput-boolean v0, v1, Landroidx/recyclerview/widget/GridLayoutManager$c;->c:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final A(Lcom/airbnb/epoxy/J;ILjava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/f;->y(I)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, p0, Lcom/airbnb/epoxy/s;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/f;->e(I)J

    .line 11
    .line 12
    .line 13
    move-result-wide v3

    .line 14
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    :cond_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-eqz v6, :cond_3

    .line 30
    .line 31
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    check-cast v6, Lcom/airbnb/epoxy/n;

    .line 36
    .line 37
    iget-object v7, v6, Lcom/airbnb/epoxy/n;->a:Lcom/airbnb/epoxy/w;

    .line 38
    .line 39
    if-eqz v7, :cond_2

    .line 40
    .line 41
    iget-wide v8, v7, Lcom/airbnb/epoxy/w;->a:J

    .line 42
    .line 43
    cmp-long v6, v8, v3

    .line 44
    .line 45
    if-nez v6, :cond_1

    .line 46
    .line 47
    move-object v2, v7

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object v6, v6, Lcom/airbnb/epoxy/n;->b:LF/u;

    .line 50
    .line 51
    invoke-virtual {v6, v3, v4}, LF/u;->b(J)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Lcom/airbnb/epoxy/w;

    .line 56
    .line 57
    if-eqz v6, :cond_1

    .line 58
    .line 59
    move-object v2, v6

    .line 60
    :cond_3
    :goto_0
    invoke-virtual {p1, v0, v2, p3, p2}, Lcom/airbnb/epoxy/J;->t(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Ljava/util/List;I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_8

    .line 68
    .line 69
    iget-object p3, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 70
    .line 71
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 75
    .line 76
    .line 77
    iget-object v3, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 78
    .line 79
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->y()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    iget-wide v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 87
    .line 88
    invoke-virtual {p3, v3, v4}, LF/u;->b(J)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    check-cast p3, Lcom/airbnb/epoxy/m0$b;

    .line 93
    .line 94
    const v3, 0x7f0a0b58

    .line 95
    .line 96
    .line 97
    const/4 v4, -0x1

    .line 98
    iget-object v5, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 99
    .line 100
    if-eqz p3, :cond_6

    .line 101
    .line 102
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-ne v7, v4, :cond_5

    .line 111
    .line 112
    invoke-virtual {v5, v3}, Landroid/view/View;->setId(I)V

    .line 113
    .line 114
    .line 115
    :cond_5
    invoke-virtual {v5, p3}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v6}, Landroid/view/View;->setId(I)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    iget-object p3, p1, Lcom/airbnb/epoxy/J;->x:Lcom/airbnb/epoxy/m0$b;

    .line 123
    .line 124
    if-eqz p3, :cond_8

    .line 125
    .line 126
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-ne v7, v4, :cond_7

    .line 135
    .line 136
    invoke-virtual {v5, v3}, Landroid/view/View;->setId(I)V

    .line 137
    .line 138
    .line 139
    :cond_7
    invoke-virtual {v5, p3}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5, v6}, Landroid/view/View;->setId(I)V

    .line 143
    .line 144
    .line 145
    :cond_8
    :goto_1
    iget-object p3, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 146
    .line 147
    iget-object p3, p3, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 148
    .line 149
    iget-wide v3, p1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 150
    .line 151
    invoke-virtual {p3, v3, v4, p1}, LF/u;->i(JLjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    if-eqz v1, :cond_9

    .line 155
    .line 156
    check-cast p0, Lcom/airbnb/epoxy/s;

    .line 157
    .line 158
    iget-object p0, p0, Lcom/airbnb/epoxy/s;->k:Lcom/airbnb/epoxy/r;

    .line 159
    .line 160
    invoke-virtual {p0, p1, v0, p2, v2}, Lcom/airbnb/epoxy/r;->onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V

    .line 161
    .line 162
    .line 163
    :cond_9
    return-void
.end method

.method public B(Ljava/lang/RuntimeException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public C(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public D(Lcom/airbnb/epoxy/J;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->u(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public E(Lcom/airbnb/epoxy/J;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->v(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public F(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public G(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public d()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->x()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final e(I)J
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->x()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 10
    .line 11
    iget-wide p0, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 12
    .line 13
    return-wide p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/f;->y(I)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->e:Lcom/airbnb/epoxy/o0;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/airbnb/epoxy/o0;->a:Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/airbnb/epoxy/f;->A(Lcom/airbnb/epoxy/J;ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final bridge synthetic m(Landroidx/recyclerview/widget/RecyclerView$D;ILjava/util/List;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/epoxy/f;->A(Lcom/airbnb/epoxy/J;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->e:Lcom/airbnb/epoxy/o0;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/airbnb/epoxy/o0;->a:Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {v1}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ne v1, p2, :cond_0

    .line 12
    .line 13
    iget-object p0, v0, Lcom/airbnb/epoxy/o0;->a:Lcom/airbnb/epoxy/w;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v1, "Last model did not match expected view type"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/f;->B(Ljava/lang/RuntimeException;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->x()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/airbnb/epoxy/w;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/airbnb/epoxy/o0;->a(Lcom/airbnb/epoxy/w;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-ne v1, p2, :cond_1

    .line 51
    .line 52
    move-object p0, v0

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance p0, Lcom/airbnb/epoxy/Q;

    .line 55
    .line 56
    invoke-direct {p0}, Lcom/airbnb/epoxy/w;-><init>()V

    .line 57
    .line 58
    .line 59
    iget v0, p0, Lcom/airbnb/epoxy/w;->b:I

    .line 60
    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    const v0, 0x7f0d07a3

    .line 64
    .line 65
    .line 66
    :cond_3
    if-ne p2, v0, :cond_4

    .line 67
    .line 68
    :goto_0
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->k(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    new-instance v0, Lcom/airbnb/epoxy/J;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->y()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-direct {v0, p1, p2, p0}, Lcom/airbnb/epoxy/J;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Z)V

    .line 79
    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string p1, "Could not find model for view type: "

    .line 85
    .line 86
    invoke-static {p2, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p0
.end method

.method public o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->e:Lcom/airbnb/epoxy/o0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/o0;->a:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    return-void
.end method

.method public final p(Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->s(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public bridge synthetic q(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/f;->D(Lcom/airbnb/epoxy/J;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic r(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/f;->E(Lcom/airbnb/epoxy/J;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->g:Lcom/airbnb/epoxy/m0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/m0;->m(Lcom/airbnb/epoxy/J;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 11
    .line 12
    iget-wide v1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, LF/u;->j(J)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->A(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    iput-object v1, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 36
    .line 37
    invoke-virtual {p0, p1, v0}, Lcom/airbnb/epoxy/f;->C(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public w()Lcom/airbnb/epoxy/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract x()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation
.end method

.method public y(I)Lcom/airbnb/epoxy/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->x()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 10
    .line 11
    return-object p0
.end method

.method public z(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
