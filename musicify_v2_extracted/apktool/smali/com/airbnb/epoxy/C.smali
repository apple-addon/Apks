.class public abstract Lcom/airbnb/epoxy/C;
.super Lcom/airbnb/epoxy/I;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/airbnb/epoxy/w;",
        ">",
        "Lcom/airbnb/epoxy/I;",
        "Lcom/airbnb/epoxy/g;"
    }
.end annotation


# instance fields
.field public final d:Lcom/airbnb/epoxy/r;

.field public final e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field public f:Lcom/airbnb/epoxy/J;

.field public g:Lcom/airbnb/epoxy/J;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/r;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/r;",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/p$d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/C;->d:Lcom/airbnb/epoxy/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/airbnb/epoxy/C;->e:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public A()V
    .locals 0

    .line 1
    return-void
.end method

.method public B()V
    .locals 0

    .line 1
    return-void
.end method

.method public C(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    return-void
.end method

.method public D(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    return-void
.end method

.method public E(Lcom/airbnb/epoxy/w;Landroid/view/View;FLandroid/graphics/Canvas;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroid/view/View;",
            "F",
            "Landroid/graphics/Canvas;",
            ")V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public F()V
    .locals 0

    .line 1
    return-void
.end method

.method public G(Lcom/airbnb/epoxy/w;Landroid/view/View;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroid/view/View;",
            "I)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final u(Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/I;->u(Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/airbnb/epoxy/J;->s()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p2}, Lcom/airbnb/epoxy/C;->x(Lcom/airbnb/epoxy/w;Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/airbnb/epoxy/C$a;

    .line 15
    .line 16
    invoke-direct {p2, p0, p1}, Lcom/airbnb/epoxy/C$a;-><init>(Lcom/airbnb/epoxy/C;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 17
    .line 18
    .line 19
    const-wide/16 v0, 0x12c

    .line 20
    .line 21
    invoke-virtual {p1, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final w(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;FFIZ)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p7}, Lcom/airbnb/epoxy/I;->w(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;FFIZ)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p3}, Lcom/airbnb/epoxy/J;->s()V

    .line 5
    .line 6
    .line 7
    iget-object p2, p3, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 10
    .line 11
    .line 12
    move-result p6

    .line 13
    if-eqz p6, :cond_1

    .line 14
    .line 15
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 16
    .line 17
    .line 18
    move-result p6

    .line 19
    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    .line 20
    .line 21
    .line 22
    move-result p7

    .line 23
    cmpl-float p6, p6, p7

    .line 24
    .line 25
    iget-object p3, p3, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 26
    .line 27
    if-lez p6, :cond_0

    .line 28
    .line 29
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result p5

    .line 33
    int-to-float p5, p5

    .line 34
    div-float/2addr p4, p5

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result p4

    .line 40
    int-to-float p4, p4

    .line 41
    div-float p4, p5, p4

    .line 42
    .line 43
    :goto_0
    const/high16 p5, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {p5, p4}, Ljava/lang/Math;->min(FF)F

    .line 46
    .line 47
    .line 48
    move-result p4

    .line 49
    const/high16 p5, -0x40800000    # -1.0f

    .line 50
    .line 51
    invoke-static {p5, p4}, Ljava/lang/Math;->max(FF)F

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    invoke-virtual {p0, p2, p3, p4, p1}, Lcom/airbnb/epoxy/C;->E(Lcom/airbnb/epoxy/w;Landroid/view/View;FLandroid/graphics/Canvas;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string p3, "A model was selected that is not a valid target: "

    .line 64
    .line 65
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :catch_0
    return-void
.end method

.method public abstract x(Lcom/airbnb/epoxy/w;Landroid/view/View;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation
.end method

.method public abstract y(Lcom/airbnb/epoxy/w;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)Z"
        }
    .end annotation
.end method
