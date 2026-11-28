.class public final synthetic Landroidx/fragment/app/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/fragment/app/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/fragment/app/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Landroidx/fragment/app/n;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object p0, Lcom/airbnb/epoxy/EpoxyRecyclerView;->u1:Lcom/airbnb/epoxy/a;

    .line 9
    .line 10
    check-cast v0, Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 11
    .line 12
    iget-boolean p0, v0, Lcom/airbnb/epoxy/EpoxyRecyclerView;->q1:Z

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    iput-boolean p0, v0, Lcom/airbnb/epoxy/EpoxyRecyclerView;->q1:Z

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {v0, v1, v2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->G0(Landroidx/recyclerview/widget/RecyclerView$f;Z)V

    .line 28
    .line 29
    .line 30
    iput-object p0, v0, Lcom/airbnb/epoxy/EpoxyRecyclerView;->n1:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lcom/airbnb/epoxy/b;->a(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void

    .line 50
    :pswitch_0
    check-cast v0, Landroidx/fragment/app/o;

    .line 51
    .line 52
    invoke-static {v0}, Landroidx/fragment/app/o;->c1(Landroidx/fragment/app/o;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
