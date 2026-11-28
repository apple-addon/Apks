.class public abstract Lׅ/jm0;
.super Lcom/auris/widget/base/EditText;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lׅ/yb;


# instance fields
.field public C:Lcom/auris/widget/MsgBus;

.field public O:Lcom/auris/widget/StateBus;

.field public a:Lׅ/ac;

.field public c:Z

.field public o:Z

.field public p:Lcom/auris/widget/StateBus;

.field public О:Lcom/auris/widget/MsgBus;

.field public С:Z

.field public о:Ljava/lang/String;

.field public final р:I

.field public с:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auris/widget/base/EditText;->В(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 9
    .line 10
    iput-object v1, p0, Lׅ/jm0;->p:Lcom/auris/widget/StateBus;

    .line 11
    .line 12
    sget-object v2, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 13
    .line 14
    iput-object v2, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 15
    .line 16
    iput-object v1, p0, Lׅ/jm0;->O:Lcom/auris/widget/StateBus;

    .line 17
    .line 18
    iput-object v2, p0, Lׅ/jm0;->C:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    sget-object v1, Lׅ/wa1;->S:[I

    .line 21
    .line 22
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const p2, 0x7f0d0208

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0, p2}, Lׅ/e0;->у(Landroid/content/res/TypedArray;II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    iput p2, p0, Lׅ/jm0;->р:I

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, p0, Lׅ/jm0;->o:Z

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/jm0;->p:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d0169

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, ""

    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lׅ/jm0;->о:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iput-object v0, p0, Lׅ/jm0;->о:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    iput-boolean v1, p0, Lׅ/jm0;->o:Z

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextKeepState(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    iput-boolean v2, p0, Lׅ/jm0;->o:Z

    .line 32
    .line 33
    iget-boolean v2, p0, Lׅ/jm0;->c:Z

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/widget/EditText;->selectAll()V

    .line 38
    .line 39
    .line 40
    iput-boolean v1, p0, Lׅ/jm0;->c:Z

    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0, v0}, Landroid/widget/EditText;->setSelection(II)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public final B()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->hasWindowFocus()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/widget/EditText;->selectAll()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lׅ/jm0;->c:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lׅ/jm0;->С:Z

    .line 18
    .line 19
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "input_method"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 30
    .line 31
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 35
    .line 36
    invoke-virtual {v0, p0, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    :catchall_0
    return-void

    .line 40
    :cond_0
    iput-boolean v1, p0, Lׅ/jm0;->С:Z

    .line 41
    .line 42
    return-void
.end method

.method public final synthetic T(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic g0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/widget/EditText;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lׅ/jx1;->В(Landroid/content/Context;)Lׅ/ix1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, p0, Lׅ/jm0;->р:I

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    const-class v2, Lׅ/b2;

    .line 17
    .line 18
    invoke-static {p0, v2}, Lcom/auris/utils/AUtils;->p(Landroid/view/View;Ljava/lang/Class;)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lׅ/b2;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    check-cast v2, Lcom/auris/widget/player/EqPresetPopupListLayout;

    .line 27
    .line 28
    iget-object v1, v2, Lׅ/be;->i0:Lׅ/ae;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, -0x1

    .line 38
    :cond_1
    :goto_0
    invoke-interface {v0}, Lׅ/ix1;->A()Lׅ/ix1;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2, v1}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p0, Lׅ/jm0;->p:Lcom/auris/widget/StateBus;

    .line 47
    .line 48
    invoke-interface {v1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 53
    .line 54
    invoke-interface {v0}, Lׅ/ix1;->A()Lׅ/ix1;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x7f0d015d

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, v1}, Lׅ/ix1;->B(I)Lcom/auris/widget/StateBus;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lׅ/jm0;->O:Lcom/auris/widget/StateBus;

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lׅ/jm0;->C:Lcom/auris/widget/MsgBus;

    .line 72
    .line 73
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d050b

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const p1, 0x7f0d0520

    .line 7
    .line 8
    .line 9
    if-eq p2, p1, :cond_1

    .line 10
    .line 11
    const p1, 0x7f0d0174

    .line 12
    .line 13
    .line 14
    if-eq p2, p1, :cond_1

    .line 15
    .line 16
    const p1, 0x7f0d0160

    .line 17
    .line 18
    .line 19
    if-ne p2, p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p1, 0x7f0d0161

    .line 23
    .line 24
    .line 25
    if-ne p2, p1, :cond_2

    .line 26
    .line 27
    iget-boolean p1, p0, Lׅ/jm0;->с:Z

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    if-ne p3, p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/jm0;->А()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lׅ/jm0;->с:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/jm0;->A()V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/jm0;->А()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lׅ/jm0;->с:Z

    .line 11
    .line 12
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/jm0;->C:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/jm0;->C:Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 24
    .line 25
    iput-object v0, p0, Lׅ/jm0;->O:Lcom/auris/widget/StateBus;

    .line 26
    .line 27
    iput-object v0, p0, Lׅ/jm0;->p:Lcom/auris/widget/StateBus;

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    iput-object v0, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 38
    .line 39
    invoke-super {p0}, Landroid/widget/EditText;->onDetachedFromWindow()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/widget/EditText;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    sget-boolean p1, Lׅ/ac;->Р:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lׅ/uh;->k(Landroid/content/Context;)Lׅ/ac;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    iget-object p1, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    iput-object p1, p0, Lׅ/jm0;->a:Lׅ/ac;

    .line 37
    .line 38
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 6

    .line 1
    iget-boolean p2, p0, Lׅ/jm0;->o:Z

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lׅ/jm0;->c:Z

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    iget-object p1, p0, Lׅ/jm0;->о:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    iput-object v5, p0, Lׅ/jm0;->о:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const v2, 0x7f0d0174

    .line 28
    .line 29
    .line 30
    move-object v1, p0

    .line 31
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/EditText;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lׅ/jm0;->С:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lׅ/u70;

    .line 9
    .line 10
    const/4 v0, 0x7

    .line 11
    invoke-direct {p1, v0, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final performLongClick()Z
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/EditText;->performLongClick()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v0

    :catchall_0
    move-exception v0

    .line 2
    const-string v1, "ListSearchEditTextBase"

    const-string v2, ""

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v0, 0x0

    return v0
.end method

.method public final performLongClick(FF)Z
    .locals 1

    .line 3
    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/widget/EditText;->performLongClick(FF)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p1

    :catchall_0
    move-exception p1

    .line 4
    const-string p2, "ListSearchEditTextBase"

    const-string v0, ""

    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p1, 0x0

    return p1
.end method

.method public final r0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final А()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/jm0;->С:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lׅ/jm0;->c:Z

    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "input_method"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    :catchall_0
    return-void
.end method
