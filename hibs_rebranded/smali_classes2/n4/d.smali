.class public abstract Ln4/d;
.super Ln4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ln4/b;",
        ">",
        "Ln4/b<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ln4/b;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Li4/h;->d()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public abstract B(Landroidx/databinding/ViewDataBinding;)V
.end method

.method public w(Li4/a;)V
    .locals 0

    .line 1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1}, Landroidx/databinding/m;->h(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ln4/d;->B(Landroidx/databinding/ViewDataBinding;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
