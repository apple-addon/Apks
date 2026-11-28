.class public final Lׅ/nj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/nj;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/nj;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final A(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final B(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final А(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final В(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/nj;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/nj;->A:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lׅ/j92;

    .line 9
    .line 10
    iget-object p1, v0, Lׅ/j92;->X:Landroid/view/View;

    .line 11
    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lcom/auris/utils/AUtils;->G(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :pswitch_0
    return-void

    .line 19
    :pswitch_1
    check-cast v0, Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 25
    .line 26
    invoke-static {v0}, Lׅ/i72;->А(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    :pswitch_2
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/nj;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/nj;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/dx1;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/dx1;->o:Landroid/view/ViewTreeObserver;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, v0, Lׅ/dx1;->o:Landroid/view/ViewTreeObserver;

    .line 26
    .line 27
    :cond_0
    iget-object v1, v0, Lׅ/dx1;->o:Landroid/view/ViewTreeObserver;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/dx1;->P:Lׅ/p7;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 35
    .line 36
    .line 37
    :pswitch_1
    return-void

    .line 38
    :pswitch_2
    iget-object v0, p0, Lׅ/nj;->A:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lׅ/qj;

    .line 41
    .line 42
    iget-object v1, v0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iput-object v1, v0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 57
    .line 58
    :cond_2
    iget-object v1, v0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 59
    .line 60
    iget-object v0, v0, Lׅ/qj;->P:Lׅ/p7;

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
