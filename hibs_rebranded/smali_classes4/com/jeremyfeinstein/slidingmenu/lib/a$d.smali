.class public Lcom/jeremyfeinstein/slidingmenu/lib/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/jeremyfeinstein/slidingmenu/lib/a;->e(IIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/animation/Interpolator;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lcom/jeremyfeinstein/slidingmenu/lib/a;


# direct methods
.method public constructor <init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Landroid/view/animation/Interpolator;IIII)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->f:Lcom/jeremyfeinstein/slidingmenu/lib/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->a:Landroid/view/animation/Interpolator;

    .line 4
    .line 5
    iput p3, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->b:I

    .line 6
    .line 7
    iput p4, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->c:I

    .line 8
    .line 9
    iput p5, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->d:I

    .line 10
    .line 11
    iput p6, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->e:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Canvas;F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->f:Lcom/jeremyfeinstein/slidingmenu/lib/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a(Lcom/jeremyfeinstein/slidingmenu/lib/a;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;->a(Landroid/graphics/Canvas;F)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->a:Landroid/view/animation/Interpolator;

    .line 11
    .line 12
    invoke-interface {v0, p2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->b:I

    .line 17
    .line 18
    iget v1, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->c:I

    .line 19
    .line 20
    sub-int/2addr v0, v1

    .line 21
    int-to-float v0, v0

    .line 22
    mul-float v0, v0, p2

    .line 23
    .line 24
    int-to-float p2, v1

    .line 25
    add-float/2addr v0, p2

    .line 26
    iget p2, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->d:I

    .line 27
    .line 28
    int-to-float p2, p2

    .line 29
    iget v1, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;->e:I

    .line 30
    .line 31
    int-to-float v1, v1

    .line 32
    invoke-virtual {p1, v0, p2, v1}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
