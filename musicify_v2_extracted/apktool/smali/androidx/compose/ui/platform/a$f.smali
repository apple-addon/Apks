.class public final synthetic Landroidx/compose/ui/platform/a$f;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/a;-><init>(Landroid/content/Context;Lei/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/q<",
        "LR0/m;",
        "LU0/f;",
        "Loi/l<",
        "-",
        "LX0/e;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LR0/m;

    .line 2
    .line 3
    check-cast p2, LU0/f;

    .line 4
    .line 5
    iget-wide v0, p2, LU0/f;->a:J

    .line 6
    .line 7
    check-cast p3, Loi/l;

    .line 8
    .line 9
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Landroidx/compose/ui/platform/a;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget p2, p2, Landroid/content/res/Configuration;->fontScale:F

    .line 32
    .line 33
    new-instance v3, LO1/d;

    .line 34
    .line 35
    invoke-direct {v3, v2, p2}, LO1/d;-><init>(FF)V

    .line 36
    .line 37
    .line 38
    new-instance p2, LR0/c;

    .line 39
    .line 40
    invoke-direct {p2, v3, v0, v1, p3}, LR0/c;-><init>(LO1/d;JLoi/l;)V

    .line 41
    .line 42
    .line 43
    sget-object p3, Lp1/z;->a:Lp1/z;

    .line 44
    .line 45
    invoke-virtual {p3, p0, p1, p2}, Lp1/z;->a(Landroid/view/View;LR0/m;LR0/c;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method
