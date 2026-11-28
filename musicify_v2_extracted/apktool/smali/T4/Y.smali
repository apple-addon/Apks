.class public abstract LT4/Y;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "VH:",
        "Landroidx/recyclerview/widget/RecyclerView$D;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "TVH;>;"
    }
.end annotation


# instance fields
.field public final d:Landroidx/paging/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/m$e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/m$e<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "diffCallback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LT4/Y$a;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LT4/Y$a;-><init>(LT4/Y;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Landroidx/paging/a;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1}, Landroidx/paging/a;-><init>(LT4/Y;Landroidx/recyclerview/widget/m$e;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LT4/Y;->d:Landroidx/paging/a;

    .line 20
    .line 21
    new-instance p0, Landroidx/paging/a$a;

    .line 22
    .line 23
    invoke-direct {p0, v0}, Landroidx/paging/a$a;-><init>(LT4/Y$a;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v1, Landroidx/paging/a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LT4/Y;->d:Landroidx/paging/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/paging/V;->getSize()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final w(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LT4/Y;->d:Landroidx/paging/a;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/a;->e:Landroidx/paging/T;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/paging/a;->d:Landroidx/paging/T;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, v0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/paging/V;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/paging/T;->s(I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroidx/paging/V;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 29
    .line 30
    const-string p1, "Item count is zero, getItem() call is invalid"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method
