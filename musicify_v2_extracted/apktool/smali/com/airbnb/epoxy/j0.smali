.class public final Lcom/airbnb/epoxy/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# instance fields
.field public final a:Landroidx/recyclerview/widget/RecyclerView$t;

.field public final b:Lcom/airbnb/epoxy/a;

.field public final c:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$t;Lcom/airbnb/epoxy/a;)V
    .locals 1

    .line 1
    const-string v0, "viewPool"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "parent"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/airbnb/epoxy/j0;->a:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 15
    .line 16
    iput-object p3, p0, Lcom/airbnb/epoxy/j0;->b:Lcom/airbnb/epoxy/a;

    .line 17
    .line 18
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/airbnb/epoxy/j0;->c:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final onContextDestroyed()V
    .locals 2
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/j0;->b:Lcom/airbnb/epoxy/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/airbnb/epoxy/j0;->c:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/airbnb/epoxy/b;->a(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Lcom/airbnb/epoxy/j0;->a:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, Lcom/airbnb/epoxy/a;->a:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
