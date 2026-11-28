.class public final La8/d;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La8/d$a;,
        La8/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "La8/d$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Ljava/util/ArrayList;

.field public final e:La8/d$a;

.field public final f:Landroid/view/View;

.field public final g:Landroid/widget/PopupWindow;


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/util/ArrayList;La8/d$a;Landroid/widget/PopupWindow;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La8/d;->f:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, La8/d;->d:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, La8/d;->e:La8/d$a;

    .line 9
    .line 10
    iput-object p4, p0, La8/d;->g:Landroid/widget/PopupWindow;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, La8/d;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 2

    .line 1
    check-cast p1, La8/d$b;

    .line 2
    .line 3
    iget-object v0, p0, La8/d;->d:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, La8/a;

    .line 10
    .line 11
    iget-object v0, p1, La8/d$b;->u:Lq8/x7;

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lq8/x7;->o0(La8/a;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p1, La8/d$b;->u:Lq8/x7;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object v0, p1, Lq8/x7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setSelected(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 27
    .line 28
    new-instance v1, La8/c;

    .line 29
    .line 30
    invoke-direct {v1, p0, p2}, La8/c;-><init>(La8/d;La8/a;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget p2, Lq8/x7;->e0:I

    .line 10
    .line 11
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 12
    .line 13
    const v0, 0x7f0d03d8

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-static {p0, v0, p1, v1, p2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lq8/x7;

    .line 22
    .line 23
    new-instance p1, La8/d$b;

    .line 24
    .line 25
    iget-object p2, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 26
    .line 27
    invoke-direct {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    iput-object p0, p1, La8/d$b;->u:Lq8/x7;

    .line 31
    .line 32
    return-object p1
.end method
