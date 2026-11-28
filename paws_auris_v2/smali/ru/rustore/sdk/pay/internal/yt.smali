.class public final Lru/rustore/sdk/pay/internal/yt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final a(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullText"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "linkText"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onClick"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 66
    invoke-static {p1, p2, v0, v1}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    move-result p1

    if-gez p1, :cond_0

    return-void

    .line 67
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    add-int/2addr p2, p1

    .line 68
    new-instance v0, Lru/rustore/sdk/pay/internal/xt;

    invoke-direct {v0, p4, p3}, Lru/rustore/sdk/pay/internal/xt;-><init>(Lkotlin/jvm/functions/Function0;I)V

    const/16 p3, 0x21

    .line 69
    invoke-virtual {p0, v0, p1, p2, p3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    return-void
.end method

.method public static final a(Landroid/view/View;Ljava/lang/String;)V
    .locals 10

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorMessage"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lׅ/vv1;->О:[I

    const/4 v0, 0x0

    move-object v1, p0

    move-object v2, v0

    .line 2
    :cond_0
    instance-of v3, v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz v3, :cond_1

    .line 3
    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_1

    .line 4
    :cond_1
    instance-of v3, v1, Landroid/widget/FrameLayout;

    if-eqz v3, :cond_3

    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    move-result v2

    const v3, 0x1020002

    if-ne v2, v3, :cond_2

    .line 6
    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_1

    .line 7
    :cond_2
    move-object v2, v1

    check-cast v2, Landroid/view/ViewGroup;

    .line 8
    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    .line 9
    instance-of v3, v1, Landroid/view/View;

    if-eqz v3, :cond_4

    check-cast v1, Landroid/view/View;

    goto :goto_0

    :cond_4
    move-object v1, v0

    :goto_0
    if-nez v1, :cond_0

    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_c

    .line 10
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 11
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v3

    .line 12
    sget-object v4, Lׅ/vv1;->О:[I

    invoke-virtual {v2, v4}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, -0x1

    .line 13
    invoke-virtual {v4, v5, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v7

    const/4 v8, 0x1

    .line 14
    invoke-virtual {v4, v8, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    .line 15
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    if-eq v7, v6, :cond_5

    if-eq v9, v6, :cond_5

    const v4, 0x7f040104

    goto :goto_2

    :cond_5
    const v4, 0x7f04005b

    .line 16
    :goto_2
    invoke-virtual {v3, v4, v1, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 17
    new-instance v4, Lׅ/vv1;

    invoke-direct {v4, v2, v1, v3, v3}, Lׅ/vv1;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/google/android/material/snackbar/SnackbarContentLayout;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V

    .line 18
    iget-object v1, v4, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 19
    iget-object v1, v1, Lcom/google/android/material/snackbar/SnackbarContentLayout;->B:Landroid/widget/TextView;

    .line 20
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    iget-object p1, v4, Lׅ/nf;->х:Lׅ/lf;

    if-eqz p1, :cond_6

    .line 22
    invoke-virtual {p1}, Lׅ/lf;->В()V

    .line 23
    :cond_6
    new-instance p1, Lׅ/lf;

    invoke-direct {p1, v4, p0}, Lׅ/lf;-><init>(Lׅ/vv1;Landroid/view/View;)V

    .line 24
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 27
    :cond_7
    invoke-virtual {p0, p1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 28
    iput-object p1, v4, Lׅ/nf;->х:Lׅ/lf;

    .line 29
    iget-object p1, v4, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    sget v2, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_bg_snack_bar:I

    .line 31
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    .line 32
    invoke-virtual {p1, v1}, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    iget-object p1, v4, Lׅ/nf;->А:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    const v1, 0x7f0d07b4

    .line 34
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 35
    sget v1, Lru/rustore/sdk/pay/R$drawable;->sdk_pay_ic_snackbar_error:I

    invoke-virtual {p1, v1, v5, v5, v5}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(IIII)V

    .line 36
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v1, Lru/rustore/sdk/pay/R$dimen;->sdk_pay_spacer_xs:I

    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 38
    invoke-static {}, Lׅ/p01;->Р()Lׅ/p01;

    move-result-object p0

    invoke-virtual {v4}, Lׅ/vv1;->X()I

    move-result p1

    iget-object v1, v4, Lׅ/nf;->H:Lׅ/jf;

    .line 39
    iget-object v2, p0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 40
    monitor-enter v2

    .line 41
    :try_start_0
    invoke-virtual {p0, v1}, Lׅ/p01;->р(Lׅ/jf;)Z

    move-result v3

    if-eqz v3, :cond_8

    .line 42
    iget-object v0, p0, Lׅ/p01;->x:Ljava/lang/Object;

    check-cast v0, Lׅ/xv1;

    iput p1, v0, Lׅ/xv1;->B:I

    .line 43
    iget-object p1, p0, Lׅ/p01;->X:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 44
    iget-object p1, p0, Lׅ/p01;->x:Ljava/lang/Object;

    check-cast p1, Lׅ/xv1;

    invoke-virtual {p0, p1}, Lׅ/p01;->c(Lׅ/xv1;)V

    .line 45
    monitor-exit v2

    return-void

    :catchall_0
    move-exception p0

    goto :goto_4

    .line 46
    :cond_8
    iget-object v3, p0, Lׅ/p01;->y:Ljava/lang/Object;

    check-cast v3, Lׅ/xv1;

    if-eqz v3, :cond_9

    .line 47
    iget-object v3, v3, Lׅ/xv1;->В:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_9

    const/4 v5, 0x1

    :cond_9
    if-eqz v5, :cond_a

    .line 48
    iget-object v1, p0, Lׅ/p01;->y:Ljava/lang/Object;

    check-cast v1, Lׅ/xv1;

    iput p1, v1, Lׅ/xv1;->B:I

    goto :goto_3

    .line 49
    :cond_a
    new-instance v3, Lׅ/xv1;

    invoke-direct {v3, p1, v1}, Lׅ/xv1;-><init>(ILׅ/jf;)V

    iput-object v3, p0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 50
    :goto_3
    iget-object p1, p0, Lׅ/p01;->x:Ljava/lang/Object;

    check-cast p1, Lׅ/xv1;

    if-eqz p1, :cond_b

    const/4 v1, 0x4

    .line 51
    invoke-virtual {p0, p1, v1}, Lׅ/p01;->х(Lׅ/xv1;I)Z

    move-result p1

    if-eqz p1, :cond_b

    .line 52
    monitor-exit v2

    return-void

    .line 53
    :cond_b
    iput-object v0, p0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 54
    invoke-virtual {p0}, Lׅ/p01;->a()V

    .line 55
    monitor-exit v2

    return-void

    :goto_4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    .line 56
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "No suitable parent found from the given view. Please provide a valid view."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final a(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullText"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "linkText"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onClick"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    new-instance v0, Landroid/text/SpannableString;

    invoke-direct {v0, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 59
    sget v2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_text_accent:I

    .line 60
    sget v3, Lru/rustore/sdk/pay/R$color;->sdk_pay_text_accent_light:I

    .line 61
    invoke-static {v1, v2, v3}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result v2

    .line 62
    invoke-static {v1, v2}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v1

    .line 63
    invoke-static {v0, p1, p2, v1, p3}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V

    .line 64
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    return-void
.end method
