.class public final Lc8/e$a;
.super Landroidx/recyclerview/widget/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc8/e;->e(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/RecyclerView$y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic p:Lc8/e;

.field public final synthetic q:Landroidx/recyclerview/widget/RecyclerView$n;


# direct methods
.method public constructor <init>(Lc8/e;Landroidx/recyclerview/widget/RecyclerView$n;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc8/e$a;->p:Lc8/e;

    .line 2
    .line 3
    iput-object p2, p0, Lc8/e$a;->q:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Landroidx/recyclerview/widget/t;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$z;Landroidx/recyclerview/widget/RecyclerView$y$a;)V
    .locals 3

    .line 1
    const-string v0, "targetView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lc8/e$a;->q:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 12
    .line 13
    iget-object v0, p0, Lc8/e$a;->p:Lc8/e;

    .line 14
    .line 15
    invoke-virtual {v0, p2, p1}, Lc8/e;->c(Landroidx/recyclerview/widget/RecyclerView$n;Landroid/view/View;)[I

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x0

    .line 20
    aget p2, p1, p2

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    aget p1, p1, v0

    .line 24
    .line 25
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/t;->k(I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v2, 0x3e8

    .line 34
    .line 35
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget-object p0, p0, Landroidx/recyclerview/widget/t;->i:Landroid/view/animation/DecelerateInterpolator;

    .line 44
    .line 45
    invoke-virtual {p3, p2, p1, v0, p0}, Landroidx/recyclerview/widget/RecyclerView$y$a;->b(IIILandroid/view/animation/BaseInterpolator;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final j(Landroid/util/DisplayMetrics;)F
    .locals 0

    .line 1
    const-string p0, "displayMetrics"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p0, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 7
    .line 8
    int-to-float p0, p0

    .line 9
    const/high16 p1, 0x42c80000    # 100.0f

    .line 10
    .line 11
    div-float/2addr p1, p0

    .line 12
    return p1
.end method
