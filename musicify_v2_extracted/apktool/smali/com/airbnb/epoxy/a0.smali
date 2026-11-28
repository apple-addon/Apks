.class public final Lcom/airbnb/epoxy/a0;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public a:Z


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-boolean p0, p0, Lcom/airbnb/epoxy/a0;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "You cannot notify item changes directly. Call `requestModelBuild` instead."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final b(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/a0;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c(IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/a0;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/a0;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/a0;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/a0;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
