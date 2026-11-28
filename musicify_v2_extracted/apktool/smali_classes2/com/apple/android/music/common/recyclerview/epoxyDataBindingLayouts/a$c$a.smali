.class public final Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc8/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LSa/q;

.field public final synthetic b:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic c:Landroidx/lifecycle/C;


# direct methods
.method public constructor <init>(LSa/q;Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->a:LSa/q;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->c:Landroidx/lifecycle/C;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->a:LSa/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LSa/q;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    const v1, 0x7f0a0a96

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v2, v1}, Lkotlin/jvm/internal/J;->e(ILjava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    check-cast v1, Loi/a;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v3

    .line 27
    :goto_0
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_1
    new-instance v1, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$a;->c:Landroidx/lifecycle/C;

    .line 38
    .line 39
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v4, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;

    .line 44
    .line 45
    invoke-direct {v4, v0, v1, p0, v3}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$d;Landroidx/lifecycle/C;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x3

    .line 49
    invoke-static {v2, v3, v3, v4, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    return-void
.end method
