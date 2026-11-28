.class public abstract LZ6/a;
.super LT4/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ6/a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LT4/Y<",
        "TT;",
        "LZ6/a$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Landroid/view/LayoutInflater;

.field public f:Lcom/apple/android/music/common/x;

.field public g:Lcom/apple/android/music/common/R0;

.field public h:Lq8/w0;

.field public i:I

.field public final j:LN8/d;

.field public k:Ljava/lang/String;

.field public l:Ll7/b;

.field public final m:Ljava/lang/String;

.field public final n:LZ6/a$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/x;Landroidx/recyclerview/widget/m$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/common/x;",
            "Landroidx/recyclerview/widget/m$e<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3}, LT4/Y;-><init>(Landroidx/recyclerview/widget/m$e;)V

    .line 2
    .line 3
    .line 4
    const-string p3, "Unknown!"

    .line 5
    .line 6
    iput-object p3, p0, LZ6/a;->m:Ljava/lang/String;

    .line 7
    .line 8
    new-instance p3, LZ6/a$a;

    .line 9
    .line 10
    invoke-direct {p3, p0}, LZ6/a$a;-><init>(LZ6/a;)V

    .line 11
    .line 12
    .line 13
    iput-object p3, p0, LZ6/a;->n:LZ6/a$a;

    .line 14
    .line 15
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    iput-object p3, p0, LZ6/a;->e:Landroid/view/LayoutInflater;

    .line 20
    .line 21
    iput-object p2, p0, LZ6/a;->f:Lcom/apple/android/music/common/x;

    .line 22
    .line 23
    new-instance p2, Lq8/W2;

    .line 24
    .line 25
    invoke-direct {p2}, Lq8/W2;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, LZ6/a;->h:Lq8/w0;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    instance-of p2, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 33
    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    move-object p2, p1

    .line 37
    check-cast p2, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    invoke-virtual {p2}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, LZ6/a;->j:LN8/d;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    instance-of p2, p1, LN8/q;

    .line 53
    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    move-object p2, p1

    .line 57
    check-cast p2, LN8/q;

    .line 58
    .line 59
    invoke-interface {p2}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iput-object p2, p0, LZ6/a;->j:LN8/d;

    .line 64
    .line 65
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LZ6/a;->m:Ljava/lang/String;

    .line 74
    .line 75
    new-instance p0, Landroidx/recyclerview/widget/RecyclerView$t;

    .line 76
    .line 77
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void
.end method


# virtual methods
.method public final k(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/a;->j:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LZ6/a;->n:LZ6/a$a;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    iget-object v0, p0, LZ6/a;->f:Lcom/apple/android/music/common/x;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lcom/apple/android/music/common/x;->b(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget-object v0, p0, LZ6/a;->h:Lq8/w0;

    .line 8
    .line 9
    iget-object v1, p0, LZ6/a;->e:Landroid/view/LayoutInflater;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v1, p2, p1, v2, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance p2, LZ6/a$b;

    .line 17
    .line 18
    iget-object v0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 19
    .line 20
    invoke-direct {p2, v0}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const-string v0, ""

    .line 24
    .line 25
    iput-object v0, p2, LZ6/a$b;->w:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p1, p2, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 28
    .line 29
    new-instance p1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p2, LZ6/a$b;->v:Ljava/util/ArrayList;

    .line 35
    .line 36
    iget-object p0, p0, LZ6/a;->m:Ljava/lang/String;

    .line 37
    .line 38
    iput-object p0, p2, LZ6/a$b;->w:Ljava/lang/String;

    .line 39
    .line 40
    return-object p2
.end method

.method public final o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/a;->j:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LZ6/a;->n:LZ6/a$a;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final x(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 13

    .line 1
    iget-object v0, p0, LZ6/a;->j:LN8/d;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isImpressionEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    instance-of v0, p2, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    move-object v0, p2

    .line 18
    check-cast v0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/InappPayload;->incrementViewCount()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isGroupedCollection()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v6, p0, LZ6/a;->k:Ljava/lang/String;

    .line 34
    .line 35
    iget v3, p0, LZ6/a;->i:I

    .line 36
    .line 37
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    iget-object v1, p0, LZ6/a;->j:LN8/d;

    .line 42
    .line 43
    move v2, p1

    .line 44
    invoke-virtual/range {v1 .. v6}, LN8/d;->g(IIILjava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    move v2, p1

    .line 49
    instance-of p1, p2, Lcom/apple/android/music/model/PageModule;

    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    iget-object v12, p0, LZ6/a;->k:Ljava/lang/String;

    .line 86
    .line 87
    iget v9, p0, LZ6/a;->i:I

    .line 88
    .line 89
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    iget-object v7, p0, LZ6/a;->j:LN8/d;

    .line 94
    .line 95
    move v8, v2

    .line 96
    invoke-virtual/range {v7 .. v12}, LN8/d;->g(IIILjava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    return-void
.end method
