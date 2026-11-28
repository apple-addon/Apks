.class public abstract Lׅ/ec1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Z

.field public А:Lׅ/dc1;

.field public final В:Lׅ/fc1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/fc1;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/database/Observable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lׅ/ec1;->B:Z

    .line 13
    .line 14
    sget-object v0, Lׅ/dc1;->B:Lׅ/dc1;

    .line 15
    .line 16
    iput-object v0, p0, Lׅ/ec1;->А:Lׅ/dc1;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final bindViewHolder(Lׅ/sc1;I)V
    .locals 4

    .line 1
    iget-object v0, p1, Lׅ/sc1;->p:Lׅ/ec1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iput p2, p1, Lׅ/sc1;->B:I

    .line 12
    .line 13
    iget-boolean v2, p0, Lׅ/ec1;->B:Z

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p2}, Lׅ/ec1;->getItemId(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    iput-wide v2, p1, Lׅ/sc1;->A:J

    .line 22
    .line 23
    :cond_1
    iget v2, p1, Lׅ/sc1;->y:I

    .line 24
    .line 25
    and-int/lit16 v2, v2, -0x208

    .line 26
    .line 27
    or-int/2addr v2, v1

    .line 28
    iput v2, p1, Lׅ/sc1;->y:I

    .line 29
    .line 30
    sget v2, Lׅ/q22;->В:I

    .line 31
    .line 32
    const-string v2, "RV OnBindView"

    .line 33
    .line 34
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iput-object p0, p1, Lׅ/sc1;->p:Lׅ/ec1;

    .line 38
    .line 39
    invoke-virtual {p1}, Lׅ/sc1;->B()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1, p2}, Lׅ/ec1;->onBindViewHolder(Lׅ/sc1;I)V

    .line 43
    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    iget-object p2, p1, Lׅ/sc1;->у:Ljava/util/ArrayList;

    .line 48
    .line 49
    if-eqz p2, :cond_3

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget p2, p1, Lׅ/sc1;->y:I

    .line 55
    .line 56
    and-int/lit16 p2, p2, -0x401

    .line 57
    .line 58
    iput p2, p1, Lׅ/sc1;->y:I

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    instance-of p2, p1, Lׅ/lc1;

    .line 67
    .line 68
    if-eqz p2, :cond_4

    .line 69
    .line 70
    check-cast p1, Lׅ/lc1;

    .line 71
    .line 72
    iput-boolean v1, p1, Lׅ/lc1;->А:Z

    .line 73
    .line 74
    :cond_4
    sget p1, Lׅ/q22;->В:I

    .line 75
    .line 76
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 77
    .line 78
    .line 79
    :cond_5
    return-void
.end method

.method public final createViewHolder(Landroid/view/ViewGroup;I)Lׅ/sc1;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "RV CreateView"

    .line 2
    .line 3
    sget v1, Lׅ/q22;->В:I

    .line 4
    .line 5
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lׅ/ec1;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/sc1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iput p2, p1, Lׅ/sc1;->х:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p2, "ViewHolder views must not be attached when created. Ensure that you are not passing \'true\' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    sget p2, Lׅ/q22;->В:I

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public final findRelativeAdapterPositionIn(Lׅ/ec1;Lׅ/sc1;I)I
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    return p3

    .line 4
    :cond_0
    const/4 p1, -0x1

    .line 5
    return p1
.end method

.method public abstract getItemCount()I
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemViewType(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getStateRestorationPolicy()Lׅ/dc1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->А:Lׅ/dc1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hasObservers()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/fc1;->В()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final hasStableIds()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ec1;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public final notifyDataSetChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/fc1;->B()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemChanged(I)V
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    iget-object v2, p0, Lׅ/ec1;->В:Lׅ/fc1;

    invoke-virtual {v2, p1, v0, v1}, Lׅ/fc1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemChanged(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2}, Lׅ/fc1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemInserted(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/fc1;->х(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final notifyItemMoved(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/fc1;->А(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRangeChanged(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, p2, v1}, Lׅ/fc1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemRangeChanged(IILjava/lang/Object;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    invoke-virtual {v0, p1, p2, p3}, Lׅ/fc1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemRangeInserted(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/fc1;->х(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRangeRemoved(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/fc1;->Х(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRemoved(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/fc1;->Х(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onBindViewHolder(Lׅ/sc1;I)V
.end method

.method public final onBindViewHolder(Lׅ/sc1;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/ec1;->onBindViewHolder(Lׅ/sc1;I)V

    return-void
.end method

.method public abstract onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/sc1;
.end method

.method public final onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onFailedToRecycleView(Lׅ/sc1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final onViewAttachedToWindow(Lׅ/sc1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Lׅ/sc1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewRecycled(Lׅ/sc1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final registerAdapterDataObserver(Lׅ/gc1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/Observable;->registerObserver(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setHasStableIds(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/fc1;->В()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-boolean p1, p0, Lׅ/ec1;->B:Z

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "Cannot change whether this adapter has stable IDs while the adapter has registered observers."

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public final setStateRestorationPolicy(Lׅ/dc1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ec1;->А:Lׅ/dc1;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/fc1;->X()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final unregisterAdapterDataObserver(Lׅ/gc1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ec1;->В:Lׅ/fc1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/Observable;->unregisterObserver(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
