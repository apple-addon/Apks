.class public final LJa/a;
.super LZ6/d;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public s:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public t:Lq8/W2;


# virtual methods
.method public final bridge synthetic l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, LZ6/d$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LJa/a;->y(LZ6/d$b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(LZ6/d$b;I)V
    .locals 3

    .line 1
    iget-object v0, p1, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-boolean v1, p0, LZ6/d;->g:Z

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0xdb

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LZ6/d;->d:LZ6/f;

    .line 15
    .line 16
    invoke-interface {v0, p2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p1, LZ6/d$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-boolean v2, p0, LZ6/d;->g:Z

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, LJa/a;->s:Ljava/util/HashSet;

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {v2, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    const/16 v2, 0xe9

    .line 39
    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {v1, v2, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {v1, v2, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 54
    .line 55
    iget-object p2, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p0, p2}, LZ6/d;->w(Landroid/content/Context;)Lcom/apple/android/music/common/R0;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iget-object p0, p0, LJa/a;->t:Lq8/W2;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {p1, v0, p2, p0, v1}, LZ6/d$b;->s(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/R0;Lq8/w0;Lf8/g;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method
