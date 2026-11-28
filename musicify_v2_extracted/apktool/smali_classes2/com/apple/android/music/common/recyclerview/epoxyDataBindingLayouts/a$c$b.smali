.class public final Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/recyclerview/widget/RecyclerView$f;

.field public final synthetic b:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

.field public final synthetic c:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic d:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->b:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onDestroy(Landroidx/lifecycle/C;)V
    .locals 2

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->b:Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    const v0, 0x7f0a0a96

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    instance-of p1, p0, Lc8/i;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    check-cast p0, Lc8/i;

    .line 36
    .line 37
    invoke-interface {p0, v1}, Lc8/i;->setAdapterChangedListener(Lc8/d;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
