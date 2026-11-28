.class public final LR1/l$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/l;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LT0/h;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LR1/l;


# direct methods
.method public constructor <init>(LR1/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/l$a;->a:LR1/l;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LT0/h;

    .line 2
    .line 3
    iget-object p0, p0, LR1/l$a;->a:LR1/l;

    .line 4
    .line 5
    invoke-static {p0}, LR1/j;->a(LO0/i$c;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Lo1/q0;->getFocusOwner()LT0/r;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {p0}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p1}, LT0/h;->b()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-static {v2}, LT0/k;->c(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x2

    .line 42
    new-array v4, v3, [I

    .line 43
    .line 44
    invoke-virtual {p0, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 45
    .line 46
    .line 47
    new-array p0, v3, [I

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v1}, LT0/r;->q()LU0/d;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-nez v1, :cond_0

    .line 57
    .line 58
    const/4 p0, 0x0

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    new-instance v3, Landroid/graphics/Rect;

    .line 61
    .line 62
    iget v5, v1, LU0/d;->a:F

    .line 63
    .line 64
    float-to-int v5, v5

    .line 65
    const/4 v6, 0x0

    .line 66
    aget v7, v4, v6

    .line 67
    .line 68
    add-int/2addr v5, v7

    .line 69
    aget v6, p0, v6

    .line 70
    .line 71
    sub-int/2addr v5, v6

    .line 72
    iget v8, v1, LU0/d;->b:F

    .line 73
    .line 74
    float-to-int v8, v8

    .line 75
    const/4 v9, 0x1

    .line 76
    aget v4, v4, v9

    .line 77
    .line 78
    add-int/2addr v8, v4

    .line 79
    aget p0, p0, v9

    .line 80
    .line 81
    sub-int/2addr v8, p0

    .line 82
    iget v9, v1, LU0/d;->c:F

    .line 83
    .line 84
    float-to-int v9, v9

    .line 85
    add-int/2addr v9, v7

    .line 86
    sub-int/2addr v9, v6

    .line 87
    iget v1, v1, LU0/d;->d:F

    .line 88
    .line 89
    float-to-int v1, v1

    .line 90
    add-int/2addr v1, v4

    .line 91
    sub-int/2addr v1, p0

    .line 92
    invoke-direct {v3, v5, v8, v9, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 93
    .line 94
    .line 95
    move-object p0, v3

    .line 96
    :goto_0
    invoke-static {v0, v2, p0}, LT0/k;->b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_1

    .line 101
    .line 102
    invoke-interface {p1}, LT0/h;->a()V

    .line 103
    .line 104
    .line 105
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method
