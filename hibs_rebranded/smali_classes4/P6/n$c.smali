.class public LP6/n$c;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/n$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LP6/n$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LP6/n;


# direct methods
.method public constructor <init>(LP6/n;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/n$c;->c:LP6/n;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LP6/n$c;->a:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic c(LP6/n$c;LP6/n$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/n$c;->d(LP6/n$d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic d(LP6/n$d;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, LP6/n$c;->c:LP6/n;

    .line 2
    .line 3
    invoke-static {p2}, LP6/n;->g(LP6/n;)LP6/n$e;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, LP6/n$c;->c:LP6/n;

    .line 10
    .line 11
    invoke-static {p2}, LP6/n;->g(LP6/n;)LP6/n$e;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, LP6/n$e;->a(LP6/n$d;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, LP6/n$c;->c:LP6/n;

    .line 19
    .line 20
    invoke-virtual {p1}, LP6/n;->i()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public e(Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "LP6/n$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/n$c;->b:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, LP6/n$c;->b:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$E;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LP6/n$c$a;

    .line 3
    .line 4
    iget-object v1, p0, LP6/n$c;->b:Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-virtual {v1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, LP6/n$d;

    .line 11
    .line 12
    iget-object v1, v0, LP6/n$c$a;->b:Landroid/widget/CheckBox;

    .line 13
    .line 14
    iget-boolean v2, p2, LP6/n$d;->c:Z

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, LP6/n$c$a;->b:Landroid/widget/CheckBox;

    .line 20
    .line 21
    iget-boolean v2, p2, LP6/n$d;->c:Z

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x4

    .line 28
    :goto_0
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, LP6/n$c$a;->a:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 32
    .line 33
    iget-object v1, p2, LP6/n$d;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 39
    .line 40
    new-instance v0, LP6/o;

    .line 41
    .line 42
    invoke-direct {v0, p0, p2}, LP6/o;-><init>(LP6/n$c;LP6/n$d;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object p1, p0, LP6/n$c;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01b0

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p2, LP6/n$c$a;

    .line 16
    .line 17
    invoke-direct {p2, p0, p1}, LP6/n$c$a;-><init>(LP6/n$c;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method
