.class public LZ6/d;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"

# interfaces
.implements LZ6/f$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ6/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "LZ6/d$b;",
        ">;",
        "LZ6/f$a;"
    }
.end annotation


# instance fields
.field public d:LZ6/f;

.field public e:Lcom/apple/android/music/common/x;

.field public f:Lf8/g;

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:I

.field public k:Lcom/apple/android/music/common/R0;

.field public l:Lq8/w0;

.field public m:LN8/d;

.field public n:Ll7/b;

.field public final o:Ljava/lang/String;

.field public final p:Landroidx/recyclerview/widget/RecyclerView$t;

.field public final q:Lcom/apple/android/music/common/views/l0;

.field public final r:LZ6/d$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Unknown!"

    .line 5
    .line 6
    iput-object v0, p0, LZ6/d;->o:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, LZ6/d$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LZ6/d$a;-><init>(LZ6/d;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LZ6/d;->r:LZ6/d$a;

    .line 14
    .line 15
    iput-object p2, p0, LZ6/d;->d:LZ6/f;

    .line 16
    .line 17
    iput-object p3, p0, LZ6/d;->e:Lcom/apple/android/music/common/x;

    .line 18
    .line 19
    new-instance p2, Lq8/W2;

    .line 20
    .line 21
    invoke-direct {p2}, Lq8/W2;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, LZ6/d;->l:Lq8/w0;

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    instance-of p2, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 29
    .line 30
    const/4 p3, 0x0

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    move-object p2, p1

    .line 34
    check-cast p2, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    instance-of v0, p2, Lcom/apple/android/music/library/fragments/LibraryDetailsFragment;

    .line 43
    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    instance-of v0, p2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 47
    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    instance-of v0, p2, Lcom/apple/android/music/library/fragments/LibraryShowsDetailBaseFragment;

    .line 51
    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    instance-of p2, p1, LN8/q;

    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    move-object p2, p1

    .line 65
    check-cast p2, LN8/q;

    .line 66
    .line 67
    invoke-interface {p2}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    :cond_2
    :goto_0
    if-eqz p3, :cond_3

    .line 72
    .line 73
    iput-object p3, p0, LZ6/d;->m:LN8/d;

    .line 74
    .line 75
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, LZ6/d;->o:Ljava/lang/String;

    .line 84
    .line 85
    new-instance p1, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 86
    .line 87
    invoke-direct {p1}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, LZ6/d;->p:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 91
    .line 92
    :cond_4
    iput-object p4, p0, LZ6/d;->q:Lcom/apple/android/music/common/views/l0;

    .line 93
    .line 94
    return-void
.end method


# virtual methods
.method public A(LZ6/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/d;->d:LZ6/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, LZ6/f;->removeObserver(LZ6/f$a;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p0}, LZ6/f;->addObserver(LZ6/f$a;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    iput-object p1, p0, LZ6/d;->d:LZ6/f;

    .line 14
    .line 15
    return-void
.end method

.method public B(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, LZ6/d;->g:Z

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    const-string v0, "BRVAdapter1"

    .line 5
    .line 6
    const-string v1, "notifyDataSetChanged:"

    .line 7
    .line 8
    invoke-static {v0, v1, p1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/d;->d:LZ6/f;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p0}, LZ6/f;->getItemCount()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final f(I)I
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/d;->d:LZ6/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, LZ6/d;->e:Lcom/apple/android/music/common/x;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/x;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public k(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/d;->m:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LZ6/d;->r:LZ6/d$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, LZ6/d;->d:LZ6/f;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, p0}, LZ6/f;->addObserver(LZ6/f$a;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public bridge synthetic l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, LZ6/d$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ6/d;->y(LZ6/d$b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    iget-object v0, p0, LZ6/d;->e:Lcom/apple/android/music/common/x;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lcom/apple/android/music/common/x;->b(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    iget-object v2, p0, LZ6/d;->l:Lq8/w0;

    .line 17
    .line 18
    invoke-static {v0, p2, p1, v1, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, LZ6/d$b;

    .line 23
    .line 24
    iget-object v0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 25
    .line 26
    invoke-direct {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    const-string v0, ""

    .line 30
    .line 31
    iput-object v0, p2, LZ6/d$b;->w:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p1, p2, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 34
    .line 35
    new-instance v0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p2, LZ6/d$b;->v:Ljava/util/ArrayList;

    .line 41
    .line 42
    iget-object v0, p0, LZ6/d;->o:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v0, p2, LZ6/d$b;->w:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p0, LZ6/d;->p:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 47
    .line 48
    iput-object v0, p2, LZ6/d$b;->x:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 49
    .line 50
    iget-object p0, p0, LZ6/d;->q:Lcom/apple/android/music/common/views/l0;

    .line 51
    .line 52
    iput-object p0, p2, LZ6/d$b;->y:Lcom/apple/android/music/common/views/l0;

    .line 53
    .line 54
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 55
    .line 56
    invoke-static {p1}, LZ6/d$b;->t(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p2, LZ6/d$b;->z:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    new-instance v0, Lcom/apple/android/music/common/views/k0;

    .line 67
    .line 68
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/k0;-><init>(Lcom/apple/android/music/common/views/l0;LZ6/d$b;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-object p2
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/d;->m:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LZ6/d;->r:LZ6/d$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, LZ6/d;->d:LZ6/f;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, p0}, LZ6/f;->removeObserver(LZ6/f$a;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    check-cast p1, LZ6/d$b;

    .line 2
    .line 3
    iget-object p0, p1, LZ6/d$b;->z:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, LZ6/d$b;->y:Lcom/apple/android/music/common/views/l0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/common/views/l0;->a(Landroidx/recyclerview/widget/RecyclerView;LZ6/d$b;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    iput-object p0, p1, LZ6/d$b;->A:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method

.method public final w(Landroid/content/Context;)Lcom/apple/android/music/common/R0;
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LZ6/d;->l:Lq8/w0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LZ6/d;->d:LZ6/f;

    .line 10
    .line 11
    invoke-interface {v0, p1, v1}, Lq8/w0;->f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/common/r;

    .line 22
    .line 23
    iget-object v1, p0, LZ6/d;->d:LZ6/f;

    .line 24
    .line 25
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 29
    .line 30
    :cond_1
    iget-object p0, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 31
    .line 32
    return-object p0
.end method

.method public final x(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 10

    .line 1
    iget-object v0, p0, LZ6/d;->m:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    if-eqz p2, :cond_4

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isImpressionEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isGroupedCollection()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, LZ6/d;->m:LN8/d;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    sget-object v6, LN8/c;->Companion:LN8/c$c;

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {v5}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    instance-of v6, p2, Lcom/apple/android/music/model/Playlist;

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    if-nez v6, :cond_2

    .line 62
    .line 63
    instance-of v6, p2, Lcom/apple/android/music/model/Album;

    .line 64
    .line 65
    if-eqz v6, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    move-object p2, v7

    .line 69
    move-object v6, p2

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :goto_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-static {p2}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    :goto_1
    iget-object p0, p0, LZ6/d;->m:LN8/d;

    .line 84
    .line 85
    new-instance v8, LN8/c;

    .line 86
    .line 87
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 88
    .line 89
    .line 90
    new-instance v9, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v2, v8, LN8/c;->a:Ljava/lang/String;

    .line 96
    .line 97
    iput v3, v8, LN8/c;->b:I

    .line 98
    .line 99
    iput-object v4, v8, LN8/c;->c:Ljava/lang/String;

    .line 100
    .line 101
    iput-object v5, v8, LN8/c;->d:Ljava/lang/String;

    .line 102
    .line 103
    iput p1, v8, LN8/c;->e:I

    .line 104
    .line 105
    iput-object v0, v8, LN8/c;->f:Ljava/util/List;

    .line 106
    .line 107
    iput-object v7, v8, LN8/c;->g:Ljava/lang/Integer;

    .line 108
    .line 109
    iput-object v7, v8, LN8/c;->i:Ljava/util/Map;

    .line 110
    .line 111
    iput-object v7, v8, LN8/c;->j:Ljava/util/Map;

    .line 112
    .line 113
    iput-object v6, v8, LN8/c;->n:Ljava/lang/String;

    .line 114
    .line 115
    iput-object p2, v8, LN8/c;->o:Ljava/lang/String;

    .line 116
    .line 117
    iput-object v1, v8, LN8/c;->k:Ljava/util/List;

    .line 118
    .line 119
    iput-object v7, v8, LN8/c;->p:Ljava/lang/String;

    .line 120
    .line 121
    iput-object v7, v8, LN8/c;->q:Ljava/lang/String;

    .line 122
    .line 123
    iput-boolean v3, v8, LN8/c;->r:Z

    .line 124
    .line 125
    iput-boolean v3, v8, LN8/c;->s:Z

    .line 126
    .line 127
    iput-object v7, v8, LN8/c;->l:LN8/c$d;

    .line 128
    .line 129
    iput-object v7, v8, LN8/c;->m:Ljava/lang/String;

    .line 130
    .line 131
    iput-object v7, v8, LN8/c;->h:Ljava/lang/String;

    .line 132
    .line 133
    iput-object v7, v8, LN8/c;->t:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p0, v8, v7}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_3
    instance-of v0, p2, Lcom/apple/android/music/model/PageModule;

    .line 140
    .line 141
    if-eqz v0, :cond_4

    .line 142
    .line 143
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 144
    .line 145
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_4

    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_4

    .line 164
    .line 165
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 170
    .line 171
    iget-object v1, p0, LZ6/d;->m:LN8/d;

    .line 172
    .line 173
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    const/4 v6, 0x0

    .line 182
    const/4 v3, 0x0

    .line 183
    move v2, p1

    .line 184
    invoke-virtual/range {v1 .. v6}, LN8/d;->g(IIILjava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_4
    :goto_3
    return-void
.end method

.method public y(LZ6/d$b;I)V
    .locals 5

    .line 1
    iget-object v0, p1, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-boolean v1, p0, LZ6/d;->h:Z

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p1, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    const/16 v3, 0xd

    .line 18
    .line 19
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-boolean v1, p0, LZ6/d;->g:Z

    .line 23
    .line 24
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/16 v3, 0xdb

    .line 29
    .line 30
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 34
    .line 35
    const/16 v3, 0xfe

    .line 36
    .line 37
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, LZ6/d;->i:Z

    .line 41
    .line 42
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/16 v3, 0xef

    .line 47
    .line 48
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    iget v1, p0, LZ6/d;->j:I

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/16 v3, 0xaf

    .line 58
    .line 59
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, LZ6/d;->l:Lq8/w0;

    .line 63
    .line 64
    iget-object v3, p0, LZ6/d;->d:LZ6/f;

    .line 65
    .line 66
    invoke-interface {v1, v3}, Lq8/w0;->n(LZ6/f;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    iget-object v1, p0, LZ6/d;->d:LZ6/f;

    .line 73
    .line 74
    invoke-interface {v1, p2}, LZ6/f;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_0

    .line 87
    .line 88
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 93
    .line 94
    invoke-virtual {p0, p2, v4}, LZ6/d;->x(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    invoke-virtual {p0, v0}, LZ6/d;->w(Landroid/content/Context;)Lcom/apple/android/music/common/R0;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    iget-object v0, p0, LZ6/d;->l:Lq8/w0;

    .line 103
    .line 104
    iget-object p0, p0, LZ6/d;->f:Lf8/g;

    .line 105
    .line 106
    const/16 v3, 0x55

    .line 107
    .line 108
    invoke-virtual {v2, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    const/16 v3, 0x5f

    .line 112
    .line 113
    invoke-virtual {v2, v3, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    const/16 v3, 0x150

    .line 125
    .line 126
    invoke-virtual {v2, v3, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    const/16 p2, 0x2d

    .line 130
    .line 131
    invoke-virtual {v2, p2, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    const/4 p2, 0x0

    .line 135
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    const/16 v0, 0x126

    .line 140
    .line 141
    invoke-virtual {v2, v0, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    const/16 p2, 0x1a4

    .line 145
    .line 146
    invoke-virtual {v2, p2, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v1}, LZ6/d$b;->w(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_1
    iget-object v1, p0, LZ6/d;->d:LZ6/f;

    .line 157
    .line 158
    invoke-interface {v1, p2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    instance-of v3, v1, Lcom/apple/android/music/model/Playlist;

    .line 163
    .line 164
    if-eqz v3, :cond_2

    .line 165
    .line 166
    move-object v3, v1

    .line 167
    check-cast v3, Lcom/apple/android/music/model/Playlist;

    .line 168
    .line 169
    invoke-virtual {v3}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    const/16 v4, 0xd2

    .line 178
    .line 179
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_2
    iget-object v3, p0, LZ6/d;->n:Ll7/b;

    .line 183
    .line 184
    if-eqz v3, :cond_4

    .line 185
    .line 186
    if-eqz v1, :cond_4

    .line 187
    .line 188
    iget-boolean v4, p0, LZ6/d;->g:Z

    .line 189
    .line 190
    if-nez v4, :cond_3

    .line 191
    .line 192
    iget-boolean v4, p0, LZ6/d;->h:Z

    .line 193
    .line 194
    if-eqz v4, :cond_4

    .line 195
    .line 196
    :cond_3
    invoke-interface {v3, p2}, Ll7/b;->d(I)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    const/16 v4, 0xce

    .line 205
    .line 206
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    iget-object v3, p0, LZ6/d;->n:Ll7/b;

    .line 210
    .line 211
    invoke-interface {v3, p2}, Ll7/b;->m(I)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    const/16 v4, 0xe9

    .line 220
    .line 221
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    :cond_4
    if-eqz v1, :cond_5

    .line 225
    .line 226
    invoke-virtual {p0, v0}, LZ6/d;->w(Landroid/content/Context;)Lcom/apple/android/music/common/R0;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v2, p0, LZ6/d;->l:Lq8/w0;

    .line 231
    .line 232
    iget-object v3, p0, LZ6/d;->f:Lf8/g;

    .line 233
    .line 234
    invoke-virtual {p1, v1, v0, v2, v3}, LZ6/d$b;->s(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/R0;Lq8/w0;Lf8/g;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, p2, v1}, LZ6/d;->x(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 238
    .line 239
    .line 240
    :cond_5
    if-eqz v1, :cond_6

    .line 241
    .line 242
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 243
    .line 244
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    instance-of p2, p2, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;

    .line 249
    .line 250
    if-eqz p2, :cond_6

    .line 251
    .line 252
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    check-cast p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;

    .line 257
    .line 258
    instance-of p2, v1, Lcom/apple/android/music/model/ConnectPost;

    .line 259
    .line 260
    if-nez p2, :cond_6

    .line 261
    .line 262
    const/4 p2, 0x1

    .line 263
    iput-boolean p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;->f:Z

    .line 264
    .line 265
    :cond_6
    invoke-virtual {p1, v1}, LZ6/d$b;->w(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    return-void
.end method

.method public final z(Lcom/apple/android/music/common/R0;)V
    .locals 1

    .line 1
    iput-object p1, p0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    instance-of v0, p1, Ll7/b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Ll7/b;

    .line 8
    .line 9
    iput-object p1, p0, LZ6/d;->n:Ll7/b;

    .line 10
    .line 11
    :cond_0
    return-void
.end method
