.class public final Lrf/r$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lrf/r;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lrf/r;


# direct methods
.method public constructor <init>(Lrf/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lrf/r$a;->a:Lrf/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 4

    .line 1
    iget-object p0, p0, Lrf/r$a;->a:Lrf/r;

    .line 2
    .line 3
    iget-object p1, p0, Lrf/r;->b:Landroid/graphics/Rect;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lrf/r;->b:Landroid/graphics/Rect;

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lrf/r;->b:Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2}, Lx2/V;->d()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {p2}, Lx2/V;->a()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lrf/r;->e(Lx2/V;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p2, Lx2/V;->a:Lx2/V$k;

    .line 39
    .line 40
    invoke-virtual {p1}, Lx2/V$k;->l()Ln2/b;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    sget-object v0, Ln2/b;->e:Ln2/b;

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Ln2/b;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_2

    .line 51
    .line 52
    iget-object p2, p0, Lrf/r;->a:Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    if-nez p2, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/4 p2, 0x0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    :goto_0
    const/4 p2, 0x1

    .line 60
    :goto_1
    invoke-virtual {p0, p2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 61
    .line 62
    .line 63
    sget-object p2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lx2/V$k;->c()Lx2/V;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method
