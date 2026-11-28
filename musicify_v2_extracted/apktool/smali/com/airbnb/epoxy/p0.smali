.class public final Lcom/airbnb/epoxy/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/airbnb/epoxy/w<",
        "*>;V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroid/widget/CompoundButton$OnCheckedChangeListener;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/d0<",
            "TT;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/d0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/d0<",
            "TT;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/p0;->a:Lcom/airbnb/epoxy/d0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/airbnb/epoxy/p0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lcom/airbnb/epoxy/p0;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/airbnb/epoxy/p0;->a:Lcom/airbnb/epoxy/d0;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/airbnb/epoxy/p0;->a:Lcom/airbnb/epoxy/d0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/p0;->a:Lcom/airbnb/epoxy/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/airbnb/epoxy/U;->a(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->F(Landroid/view/View;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    move-object v0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    instance-of v2, v0, Lcom/airbnb/epoxy/J;

    .line 25
    .line 26
    if-nez v2, :cond_3

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_3
    move-object v1, v0

    .line 30
    check-cast v1, Lcom/airbnb/epoxy/J;

    .line 31
    .line 32
    :goto_1
    if-nez v1, :cond_4

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_4
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    const/4 v0, -0x1

    .line 40
    if-eq v7, v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/airbnb/epoxy/J;->s()V

    .line 43
    .line 44
    .line 45
    iget-object v3, v1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-object v2, p0, Lcom/airbnb/epoxy/p0;->a:Lcom/airbnb/epoxy/d0;

    .line 52
    .line 53
    move-object v5, p1

    .line 54
    move v6, p2

    .line 55
    invoke-interface/range {v2 .. v7}, Lcom/airbnb/epoxy/d0;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/widget/CompoundButton;ZI)V

    .line 56
    .line 57
    .line 58
    :cond_5
    :goto_2
    return-void
.end method
