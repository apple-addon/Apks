.class public final Lcom/airbnb/epoxy/M$a;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/M;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/M;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/M$a;->a:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static g(Landroidx/recyclerview/widget/RecyclerView;)Z
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    instance-of p0, p0, Lcom/airbnb/epoxy/f;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/M$a;->a:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/airbnb/epoxy/M$a;->g(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->b:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 24
    .line 25
    return-void
.end method

.method public final d(II)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/M$a;->a:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/airbnb/epoxy/M$a;->g(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/airbnb/epoxy/K;

    .line 29
    .line 30
    iget v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 31
    .line 32
    if-lt v2, p1, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    iput-boolean v3, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 36
    .line 37
    add-int/2addr v2, p2

    .line 38
    iput v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    :goto_1
    return-void
.end method

.method public final e(II)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/M$a;->a:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/airbnb/epoxy/M$a;->g(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/airbnb/epoxy/M$a;->g(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_5

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/airbnb/epoxy/K;

    .line 38
    .line 39
    iget v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    if-ne v2, p1, :cond_3

    .line 43
    .line 44
    sub-int v4, p2, p1

    .line 45
    .line 46
    add-int/2addr v4, v2

    .line 47
    iput v4, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 48
    .line 49
    iput-boolean v3, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-ge p1, p2, :cond_4

    .line 53
    .line 54
    add-int/lit8 v4, p1, 0x1

    .line 55
    .line 56
    if-gt v4, v2, :cond_2

    .line 57
    .line 58
    if-gt v2, p2, :cond_2

    .line 59
    .line 60
    add-int/lit8 v2, v2, -0x1

    .line 61
    .line 62
    iput v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 63
    .line 64
    iput-boolean v3, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    if-le p1, p2, :cond_2

    .line 68
    .line 69
    if-gt p2, v2, :cond_2

    .line 70
    .line 71
    if-ge v2, p1, :cond_2

    .line 72
    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    iput v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 76
    .line 77
    iput-boolean v3, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    :goto_1
    return-void
.end method

.method public final f(II)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/M$a;->a:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/airbnb/epoxy/M$a;->g(Landroidx/recyclerview/widget/RecyclerView;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/M;->c:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/airbnb/epoxy/K;

    .line 29
    .line 30
    iget v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 31
    .line 32
    if-lt v2, p1, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    iput-boolean v3, p0, Lcom/airbnb/epoxy/M;->i:Z

    .line 36
    .line 37
    neg-int v3, p2

    .line 38
    add-int/2addr v2, v3

    .line 39
    iput v2, v1, Lcom/airbnb/epoxy/K;->b:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method
