.class public final Lcom/airbnb/epoxy/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/q0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/airbnb/epoxy/w<",
        "*>;V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/e0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/e0<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field public final b:Lcom/airbnb/epoxy/f0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/f0<",
            "TT;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/e0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/e0<",
            "TT;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 2
    iput-object p1, p0, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Click listener cannot be null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(Lcom/airbnb/epoxy/f0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/f0<",
            "TT;TV;>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)LFj/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")",
            "LFj/i<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    const-string v1, "<this>"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcom/airbnb/epoxy/r0;

    .line 14
    .line 15
    invoke-direct {v1, p0, v0}, Lcom/airbnb/epoxy/r0;-><init>(Lcom/airbnb/epoxy/q0;Landroid/view/ViewGroup;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lcom/airbnb/epoxy/q0$b;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/q0$b;-><init>(Lcom/airbnb/epoxy/q0;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, LFj/f;

    .line 24
    .line 25
    sget-object v2, LFj/s;->a:LFj/s;

    .line 26
    .line 27
    invoke-direct {p0, v1, v0, v2}, LFj/f;-><init>(LFj/i;Loi/l;Loi/l;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0, p1}, LFj/t;->K(LFj/i;Ljava/lang/Object;)LFj/f;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    filled-new-array {p1}, [Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final b(Landroid/view/View;)Lcom/airbnb/epoxy/q0$a;
    .locals 7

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
    :goto_1
    move-object v0, v1

    .line 29
    goto :goto_2

    .line 30
    :cond_3
    check-cast v0, Lcom/airbnb/epoxy/J;

    .line 31
    .line 32
    :goto_2
    if-eqz v0, :cond_9

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, -0x1

    .line 39
    if-ne v2, v3, :cond_4

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_4
    invoke-virtual {v0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v4, "epoxyHolder.objectToBind()"

    .line 47
    .line 48
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    instance-of v4, v3, Lcom/airbnb/epoxy/Y;

    .line 52
    .line 53
    if-eqz v4, :cond_8

    .line 54
    .line 55
    check-cast v3, Lcom/airbnb/epoxy/Y;

    .line 56
    .line 57
    iget-object v3, v3, Lcom/airbnb/epoxy/Y;->b:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_6

    .line 68
    .line 69
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    move-object v5, v4

    .line 74
    check-cast v5, Lcom/airbnb/epoxy/J;

    .line 75
    .line 76
    iget-object v5, v5, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 77
    .line 78
    const-string v6, "it.itemView"

    .line 79
    .line 80
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v5}, Lcom/airbnb/epoxy/q0;->a(Landroid/view/View;)LFj/i;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-static {v5, p1}, LFj/t;->y(LFj/i;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_5

    .line 92
    .line 93
    move-object v1, v4

    .line 94
    :cond_6
    check-cast v1, Lcom/airbnb/epoxy/J;

    .line 95
    .line 96
    if-nez v1, :cond_7

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_7
    move-object v0, v1

    .line 100
    :cond_8
    :goto_3
    new-instance p0, Lcom/airbnb/epoxy/q0$a;

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/airbnb/epoxy/J;->s()V

    .line 103
    .line 104
    .line 105
    iget-object p1, v0, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 106
    .line 107
    const-string v1, "holderToUse.model"

    .line 108
    .line 109
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/airbnb/epoxy/J;->u()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v1, "holderToUse.objectToBind()"

    .line 117
    .line 118
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {p0, p1, v0, v2}, Lcom/airbnb/epoxy/q0$a;-><init>(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 126
    .line 127
    const-string p1, "Could not find RecyclerView holder for clicked view"

    .line 128
    .line 129
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/airbnb/epoxy/q0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    move-object v3, p1

    .line 16
    check-cast v3, Lcom/airbnb/epoxy/q0;

    .line 17
    .line 18
    iget-object v3, v3, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    .line 19
    .line 20
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_3

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    move-object v1, p1

    .line 28
    check-cast v1, Lcom/airbnb/epoxy/q0;

    .line 29
    .line 30
    iget-object v1, v1, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    :goto_0
    return v2

    .line 35
    :cond_3
    iget-object p0, p0, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    .line 36
    .line 37
    if-eqz p0, :cond_4

    .line 38
    .line 39
    check-cast p1, Lcom/airbnb/epoxy/q0;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    .line 42
    .line 43
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_4
    check-cast p1, Lcom/airbnb/epoxy/q0;

    .line 49
    .line 50
    iget-object p0, p1, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    .line 51
    .line 52
    if-nez p0, :cond_5

    .line 53
    .line 54
    return v0

    .line 55
    :cond_5
    return v2
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    .line 14
    iget-object p0, p0, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :cond_1
    add-int/2addr v1, v0

    .line 23
    return v1
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/q0;->b(Landroid/view/View;)Lcom/airbnb/epoxy/q0$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/q0;->a:Lcom/airbnb/epoxy/e0;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    iget-object v1, v0, Lcom/airbnb/epoxy/q0$a;->a:Lcom/airbnb/epoxy/w;

    .line 18
    .line 19
    const-string v2, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, v0, Lcom/airbnb/epoxy/q0$a;->c:Ljava/lang/Object;

    .line 25
    .line 26
    iget v0, v0, Lcom/airbnb/epoxy/q0$a;->b:I

    .line 27
    .line 28
    invoke-interface {p0, v1, v2, p1, v0}, Lcom/airbnb/epoxy/e0;->i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    :goto_0
    if-eqz p0, :cond_2

    .line 36
    .line 37
    :goto_1
    return-void

    .line 38
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "Original click listener is null"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method

.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/q0;->b(Landroid/view/View;)Lcom/airbnb/epoxy/q0$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/q0;->b:Lcom/airbnb/epoxy/f0;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    iget-object v1, v0, Lcom/airbnb/epoxy/q0$a;->a:Lcom/airbnb/epoxy/w;

    .line 19
    .line 20
    const-string v2, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lcom/airbnb/epoxy/q0$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    iget v0, v0, Lcom/airbnb/epoxy/q0$a;->b:I

    .line 28
    .line 29
    invoke-interface {p0, v1, v2, p1, v0}, Lcom/airbnb/epoxy/f0;->a(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "Original long click listener is null"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method
