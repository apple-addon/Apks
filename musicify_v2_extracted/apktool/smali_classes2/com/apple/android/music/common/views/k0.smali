.class public final Lcom/apple/android/music/common/views/k0;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# instance fields
.field public final synthetic a:LZ6/d$b;

.field public final synthetic b:Lcom/apple/android/music/common/views/l0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/l0;LZ6/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/k0;->b:Lcom/apple/android/music/common/views/l0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/k0;->a:LZ6/d$b;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/apple/android/music/common/views/k0;->a:LZ6/d$b;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/views/k0;->b:Lcom/apple/android/music/common/views/l0;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/views/l0;->a(Landroidx/recyclerview/widget/RecyclerView;LZ6/d$b;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/views/k0;->a:LZ6/d$b;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ6/d$b;->v()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/views/k0;->b:Lcom/apple/android/music/common/views/l0;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/views/l0;->a:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
