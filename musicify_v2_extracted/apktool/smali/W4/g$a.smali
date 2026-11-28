.class public final LW4/g$a;
.super Lx2/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:LW4/g;


# direct methods
.method public constructor <init>(LW4/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW4/g$a;->d:LW4/g;

    .line 2
    .line 3
    invoke-direct {p0}, Lx2/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;Ly2/j;)V
    .locals 1

    .line 1
    iget-object p0, p0, LW4/g$a;->d:LW4/g;

    .line 2
    .line 3
    iget-object v0, p0, LW4/g;->g:Landroidx/recyclerview/widget/D$a;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/D$a;->d(Landroid/view/View;Ly2/j;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LW4/g;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    instance-of p2, p0, Landroidx/preference/c;

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    check-cast p0, Landroidx/preference/c;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/preference/c;->y(I)Landroidx/preference/Preference;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final g(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LW4/g$a;->d:LW4/g;

    .line 2
    .line 3
    iget-object p0, p0, LW4/g;->g:Landroidx/recyclerview/widget/D$a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/D$a;->g(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
