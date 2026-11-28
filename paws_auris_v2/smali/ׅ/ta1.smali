.class public abstract Lׅ/ta1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Z

.field public А:Lׅ/sa1;

.field public final В:Lׅ/ua1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/ua1;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/database/Observable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lׅ/ta1;->B:Z

    .line 13
    .line 14
    sget-object v0, Lׅ/sa1;->B:Lׅ/sa1;

    .line 15
    .line 16
    iput-object v0, p0, Lׅ/ta1;->А:Lׅ/sa1;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final bindViewHolder(Lׅ/gb1;I)V
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/gb1;->р:Lׅ/ta1;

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
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iput p2, p1, Lׅ/gb1;->B:I

    .line 12
    .line 13
    iget v2, p1, Lׅ/gb1;->x:I

    .line 14
    .line 15
    and-int/lit16 v2, v2, -0x208

    .line 16
    .line 17
    or-int/2addr v2, v1

    .line 18
    iput v2, p1, Lׅ/gb1;->x:I

    .line 19
    .line 20
    sget v2, Lׅ/d22;->В:I

    .line 21
    .line 22
    const-string v2, "RV OnBindView"

    .line 23
    .line 24
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iput-object p0, p1, Lׅ/gb1;->р:Lׅ/ta1;

    .line 28
    .line 29
    invoke-virtual {p1}, Lׅ/gb1;->B()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Lׅ/ta1;->onBindViewHolder(Lׅ/gb1;I)V

    .line 33
    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    iget-object p2, p1, Lׅ/gb1;->y:Ljava/util/ArrayList;

    .line 38
    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget p2, p1, Lׅ/gb1;->x:I

    .line 45
    .line 46
    and-int/lit16 p2, p2, -0x401

    .line 47
    .line 48
    iput p2, p1, Lׅ/gb1;->x:I

    .line 49
    .line 50
    iget-object p1, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    instance-of p2, p1, Lׅ/ab1;

    .line 57
    .line 58
    if-eqz p2, :cond_3

    .line 59
    .line 60
    check-cast p1, Lׅ/ab1;

    .line 61
    .line 62
    iput-boolean v1, p1, Lׅ/ab1;->А:Z

    .line 63
    .line 64
    :cond_3
    sget p1, Lׅ/d22;->В:I

    .line 65
    .line 66
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method public final createViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "RV CreateView"

    .line 2
    .line 3
    sget v1, Lׅ/d22;->В:I

    .line 4
    .line 5
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lׅ/ta1;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p1, Lׅ/gb1;->itemView:Landroid/view/View;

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
    iput p2, p1, Lׅ/gb1;->A:I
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
    sget p2, Lׅ/d22;->В:I

    .line 37
    .line 38
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public final findRelativeAdapterPositionIn(Lׅ/ta1;Lׅ/gb1;I)I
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

.method public final getItemId(I)J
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

.method public final getStateRestorationPolicy()Lׅ/sa1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->А:Lׅ/sa1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hasObservers()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ua1;->В()Z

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
    iget-boolean v0, p0, Lׅ/ta1;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public final notifyDataSetChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ua1;->B()V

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
    iget-object v2, p0, Lׅ/ta1;->В:Lׅ/ua1;

    invoke-virtual {v2, p1, v0, v1}, Lׅ/ua1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemChanged(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1, p2}, Lׅ/ua1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemInserted(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/ua1;->х(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final notifyItemMoved(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/ua1;->А(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRangeChanged(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p1, p2, v1}, Lׅ/ua1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemRangeChanged(IILjava/lang/Object;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    invoke-virtual {v0, p1, p2, p3}, Lׅ/ua1;->A(IILjava/lang/Object;)V

    return-void
.end method

.method public final notifyItemRangeInserted(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/ua1;->х(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRangeRemoved(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/ua1;->Х(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyItemRemoved(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/ua1;->Х(II)V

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

.method public abstract onBindViewHolder(Lׅ/gb1;I)V
.end method

.method public final onBindViewHolder(Lׅ/gb1;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/ta1;->onBindViewHolder(Lׅ/gb1;I)V

    return-void
.end method

.method public abstract onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;
.end method

.method public final onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onFailedToRecycleView(Lׅ/gb1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final onViewAttachedToWindow(Lׅ/gb1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewDetachedFromWindow(Lׅ/gb1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onViewRecycled(Lׅ/gb1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final registerAdapterDataObserver(Lׅ/va1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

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
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ua1;->В()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-boolean p1, p0, Lׅ/ta1;->B:Z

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

.method public final setStateRestorationPolicy(Lׅ/sa1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ta1;->А:Lׅ/sa1;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/ua1;->X()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final unregisterAdapterDataObserver(Lׅ/va1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ta1;->В:Lׅ/ua1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/database/Observable;->unregisterObserver(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
