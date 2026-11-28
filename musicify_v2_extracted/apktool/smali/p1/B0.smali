.class public final Lp1/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/GestureDetector$OnGestureListener;


# instance fields
.field public final synthetic a:Lp1/C0;


# direct methods
.method public constructor <init>(Lp1/C0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/B0;->a:Lp1/C0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDown(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 3

    .line 1
    iget-object p0, p0, Lp1/B0;->a:Lp1/C0;

    .line 2
    .line 3
    iget-boolean p1, p0, Lp1/C0;->c:Z

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget p1, p0, Lp1/C0;->b:I

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object p0, p0, Lp1/C0;->a:Landroidx/compose/ui/platform/a$i;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne p1, p2, :cond_2

    .line 17
    .line 18
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 23
    .line 24
    .line 25
    move-result p4

    .line 26
    cmpl-float p1, p1, p4

    .line 27
    .line 28
    if-lez p1, :cond_4

    .line 29
    .line 30
    cmpl-float p1, p3, v1

    .line 31
    .line 32
    if-lez p1, :cond_1

    .line 33
    .line 34
    move v2, p2

    .line 35
    :cond_1
    iget-object p0, p0, Landroidx/compose/ui/platform/a$i;->a:Landroidx/compose/ui/platform/a;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p0, v2, v0}, LT0/r;->c(IZ)Z

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return p2

    .line 47
    :cond_2
    if-ne p1, v2, :cond_4

    .line 48
    .line 49
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    cmpl-float p1, p1, p3

    .line 58
    .line 59
    if-lez p1, :cond_4

    .line 60
    .line 61
    cmpl-float p1, p4, v1

    .line 62
    .line 63
    if-lez p1, :cond_3

    .line 64
    .line 65
    move v2, p2

    .line 66
    :cond_3
    iget-object p0, p0, Landroidx/compose/ui/platform/a$i;->a:Landroidx/compose/ui/platform/a;

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-interface {p0, v2, v0}, LT0/r;->c(IZ)Z

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    :cond_4
    :goto_0
    return p2
.end method

.method public final onLongPress(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onShowPress(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
