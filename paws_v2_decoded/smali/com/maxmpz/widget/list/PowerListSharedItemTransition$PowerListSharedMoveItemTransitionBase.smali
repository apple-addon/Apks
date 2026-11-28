.class public Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;
.super Lcom/maxmpz/widget/list/PowerListSharedItemTransition;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/widget/list/PowerListSharedItemTransition;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PowerListSharedMoveItemTransitionBase"
.end annotation


# instance fields
.field public H:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final X(Lׅ/aj0;Lׅ/aj0;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(Lׅ/aj0;Lׅ/vi0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/s51;)V
    .locals 8

    .line 1
    iget-boolean p4, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveItemTransitionBase;->H:Z

    .line 2
    .line 3
    if-eqz p4, :cond_1

    .line 4
    .line 5
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    iget-boolean p4, p0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;->y:Z

    .line 10
    .line 11
    if-eqz p4, :cond_0

    .line 12
    .line 13
    neg-int p3, p3

    .line 14
    :cond_0
    move v2, p3

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p3, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    iget-object p3, p1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    neg-int p3, p3

    .line 25
    div-int/lit8 v5, p3, 0x2

    .line 26
    .line 27
    const-string p3, "null cannot be cast to non-null type com.maxmpz.widget.list.LayoutEngine"

    .line 28
    .line 29
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    move-object v0, p2

    .line 33
    check-cast v0, Lׅ/aj0;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v6, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    move v4, v2

    .line 39
    move-object v1, p1

    .line 40
    invoke-static/range {v0 .. v7}, Lׅ/pl2;->A(Lׅ/aj0;Lׅ/aj0;IIIIZZ)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
