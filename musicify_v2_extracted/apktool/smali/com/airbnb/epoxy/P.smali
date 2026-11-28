.class public final Lcom/airbnb/epoxy/P;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/airbnb/epoxy/J;",
        ">;"
    }
.end annotation


# instance fields
.field public d:Lcom/airbnb/epoxy/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation
.end field

.field public e:Landroid/view/ViewGroup;


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    new-instance p2, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/airbnb/epoxy/P;->e:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/airbnb/epoxy/P;->d:Lcom/airbnb/epoxy/w;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lcom/airbnb/epoxy/w;->k(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lcom/airbnb/epoxy/P;->d:Lcom/airbnb/epoxy/w;

    .line 15
    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->y()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-direct {p2, v0, p1, p0}, Lcom/airbnb/epoxy/J;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Z)V

    .line 24
    .line 25
    .line 26
    return-object p2
.end method
