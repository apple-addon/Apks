.class public final Li7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li7/k$a;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public b:Li7/k$a;

.field public c:I

.field public d:I

.field public e:Z


# direct methods
.method public static a(Landroid/view/View;)Li7/k$a;
    .locals 2

    .line 1
    const v0, 0x7f0a0b5b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    instance-of v0, p0, Li7/k;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p0, Li7/k;

    .line 14
    .line 15
    iget-object v0, p0, Li7/k;->b:Li7/k$a;

    .line 16
    .line 17
    iput-object v1, p0, Li7/k;->b:Li7/k$a;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    return-object v1
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Li7/k;->c:I

    .line 3
    .line 4
    iput v0, p0, Li7/k;->d:I

    .line 5
    .line 6
    iget-object v0, p0, Li7/k;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-boolean v1, p0, Li7/k;->e:Z

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Li7/k;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Li7/k;->onPreDraw()Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onPreDraw()Z
    .locals 7

    .line 1
    iget-object v0, p0, Li7/k;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/View;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-lez v2, :cond_7

    .line 35
    .line 36
    if-gtz v3, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object v4, p0, Li7/k;->b:Li7/k$a;

    .line 40
    .line 41
    if-nez v4, :cond_3

    .line 42
    .line 43
    invoke-static {v0}, Li7/k;->a(Landroid/view/View;)Li7/k$a;

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    iget v0, p0, Li7/k;->d:I

    .line 48
    .line 49
    if-ne v0, v3, :cond_4

    .line 50
    .line 51
    iget v5, p0, Li7/k;->c:I

    .line 52
    .line 53
    if-eq v5, v2, :cond_7

    .line 54
    .line 55
    :cond_4
    iget v5, p0, Li7/k;->c:I

    .line 56
    .line 57
    check-cast v4, Li7/e$b;

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const/4 v6, -0x1

    .line 63
    if-eq v5, v6, :cond_5

    .line 64
    .line 65
    if-ne v0, v6, :cond_6

    .line 66
    .line 67
    :cond_5
    const/4 v0, 0x0

    .line 68
    iput-boolean v0, v4, Li7/e$b;->a:Z

    .line 69
    .line 70
    iget-object v0, v4, Li7/e$b;->b:Lbd/h;

    .line 71
    .line 72
    invoke-interface {v0, v2, v3}, Lbd/h;->c(II)V

    .line 73
    .line 74
    .line 75
    :cond_6
    iput v3, p0, Li7/k;->d:I

    .line 76
    .line 77
    iput v2, p0, Li7/k;->c:I

    .line 78
    .line 79
    :cond_7
    :goto_0
    return v1
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Li7/k;->e:Z

    .line 10
    .line 11
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Li7/k;->e:Z

    .line 10
    .line 11
    return-void
.end method
