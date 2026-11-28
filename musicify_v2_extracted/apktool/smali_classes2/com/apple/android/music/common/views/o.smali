.class public final Lcom/apple/android/music/common/views/o;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/RecyclerView$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/RecyclerView$f<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/common/views/c;

.field public final synthetic c:LNj/l;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/common/views/c;JLNj/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/o;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/o;->b:Lcom/apple/android/music/common/views/c;

    .line 4
    .line 5
    iput-object p5, p0, Lcom/apple/android/music/common/views/o;->c:LNj/l;

    .line 6
    .line 7
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/o;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/views/o;->g(II)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/o;->g(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/o;->g(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g(II)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/views/o;->b:Lcom/apple/android/music/common/views/c;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/common/views/c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-ltz p1, :cond_0

    .line 22
    .line 23
    iget-object p2, p0, Lcom/apple/android/music/common/views/o;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 24
    .line 25
    invoke-virtual {p2, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/common/views/o;->c:LNj/l;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method
