.class public Li4/a;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# instance fields
.field public a:Li4/h;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Li4/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public d()Li4/h;
    .locals 1

    .line 1
    iget-object v0, p0, Li4/a;->a:Li4/h;

    .line 2
    .line 3
    return-object v0
.end method
