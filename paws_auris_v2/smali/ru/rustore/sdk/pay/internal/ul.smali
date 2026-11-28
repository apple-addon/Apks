.class public final Lru/rustore/sdk/pay/internal/ul;
.super Landroidx/fragment/app/B;
.source "_"


# instance fields
.field public final a:Lkotlin/Lazy;

.field public b:Lru/rustore/sdk/reactive/core/Disposable;

.field public c:Landroid/widget/LinearLayout;

.field public d:Lcom/google/android/material/textfield/TextInputLayout;

.field public e:Lcom/google/android/material/textfield/TextInputEditText;

.field public f:Landroid/widget/Button;

.field public g:Lru/rustore/sdk/pay/internal/o6;

.field public h:Landroid/view/View;

.field public i:Landroid/widget/LinearLayout;

.field public j:Landroid/widget/LinearLayout;

.field public k:Landroid/widget/Button;

.field public l:Landroid/widget/Button;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget v0, Lru/rustore/sdk/pay/R$layout;->sdk_pay_receipt_sending_fragment:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroidx/fragment/app/B;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lru/rustore/sdk/pay/internal/ul$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/ul$d;-><init>(Lru/rustore/sdk/pay/internal/ul;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lru/rustore/sdk/pay/internal/ul$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lru/rustore/sdk/pay/internal/ul$b;-><init>(Lru/rustore/sdk/pay/internal/ul;)V

    .line 14
    .line 15
    .line 16
    const-class v2, Lru/rustore/sdk/pay/internal/dm;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lru/rustore/sdk/pay/internal/ul$c;

    .line 23
    .line 24
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/ul$c;-><init>(Lru/rustore/sdk/pay/internal/ul$b;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3, v0}, Lׅ/vp0;->О(Landroidx/fragment/app/B;Lkotlin/jvm/internal/ClassReference;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lׅ/mm;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 32
    .line 33
    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/ul;)V
    .locals 4

    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v0

    .line 45
    const-string v1, "input_method"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 46
    instance-of v1, v0, Landroid/view/inputmethod/InputMethodManager;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 47
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v2

    :cond_1
    invoke-virtual {v0, v2, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 48
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    const/16 v2, 0x8

    if-nez v0, :cond_3

    goto :goto_1

    .line 49
    :cond_3
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 50
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->f:Landroid/widget/Button;

    if-nez v0, :cond_4

    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 52
    :goto_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->i:Landroid/widget/LinearLayout;

    if-nez v0, :cond_5

    goto :goto_3

    .line 53
    :cond_5
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 54
    :goto_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->j:Landroid/widget/LinearLayout;

    if-nez v0, :cond_6

    goto :goto_4

    .line 55
    :cond_6
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 56
    :goto_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->c:Landroid/widget/LinearLayout;

    if-nez v0, :cond_7

    goto :goto_5

    .line 57
    :cond_7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    :goto_5
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->h:Landroid/view/View;

    if-nez p0, :cond_8

    return-void

    .line 59
    :cond_8
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/ul;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 2
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/dm;

    .line 3
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lׅ/a7;->getText()Landroid/text/Editable;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-virtual {p1, p0}, Lru/rustore/sdk/pay/internal/dm;->a(Ljava/lang/String;)V

    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/ul;Lru/rustore/sdk/pay/internal/am$a;)V
    .locals 3

    .line 7
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v0, :cond_1

    .line 8
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/am$a;->a:Lru/rustore/sdk/pay/model/AppUserEmail;

    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/AppUserEmail;->getValue()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    :cond_1
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/am$a;->b:Lru/rustore/sdk/pay/internal/vt;

    const/4 v0, 0x0

    if-eqz p1, :cond_9

    .line 11
    sget-object v1, Lru/rustore/sdk/pay/internal/vt$a;->a:Lru/rustore/sdk/pay/internal/vt$a;

    .line 12
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 13
    sget p1, Lru/rustore/sdk/pay/R$string;->sdk_pay_empty_field_text:I

    goto :goto_1

    .line 14
    :cond_2
    sget-object v1, Lru/rustore/sdk/pay/internal/vt$b;->a:Lru/rustore/sdk/pay/internal/vt$b;

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    .line 16
    sget p1, Lru/rustore/sdk/pay/R$string;->sdk_pay_wrong_email_text:I

    .line 17
    :goto_1
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p0, p1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/google/android/material/textfield/TextInputLayout;->О(Ljava/lang/CharSequence;)V

    .line 18
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object p1

    .line 19
    sget v1, Lru/rustore/sdk/pay/R$attr;->sdk_pay_stroke_negative:I

    .line 20
    sget v2, Lru/rustore/sdk/pay/R$color;->sdk_pay_stroke_negative_light:I

    .line 21
    invoke-static {p1, v1, v2}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    move-result p1

    .line 22
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 23
    iget v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    if-eq v2, p1, :cond_5

    .line 24
    iput p1, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 25
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 26
    :cond_5
    :goto_3
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Lׅ/a7;->getText()Landroid/text/Editable;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    goto :goto_4

    :cond_6
    const/4 p1, 0x0

    .line 27
    :goto_4
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v1, :cond_7

    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 28
    :cond_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    goto :goto_5

    .line 29
    :cond_8
    new-instance p0, Lׅ/zm;

    .line 30
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 31
    throw p0

    .line 32
    :cond_9
    :goto_5
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->h:Landroid/view/View;

    const/16 v1, 0x8

    if-nez p1, :cond_a

    goto :goto_6

    .line 33
    :cond_a
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    :goto_6
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->i:Landroid/widget/LinearLayout;

    if-nez p1, :cond_b

    goto :goto_7

    .line 35
    :cond_b
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    :goto_7
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->j:Landroid/widget/LinearLayout;

    if-nez p1, :cond_c

    goto :goto_8

    .line 37
    :cond_c
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 38
    :goto_8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->c:Landroid/widget/LinearLayout;

    if-nez p1, :cond_d

    goto :goto_9

    .line 39
    :cond_d
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 40
    :goto_9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    if-nez p1, :cond_e

    goto :goto_a

    .line 41
    :cond_e
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    :goto_a
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->f:Landroid/widget/Button;

    if-nez p0, :cond_f

    return-void

    .line 43
    :cond_f
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public static final a(Lru/rustore/sdk/pay/internal/ul;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x4

    if-eq p2, p1, :cond_1

    const/4 p1, 0x6

    if-eq p2, p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    .line 4
    :cond_1
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 5
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/pay/internal/dm;

    .line 6
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Lׅ/a7;->getText()Landroid/text/Editable;

    move-result-object p0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_2
    const/4 p0, 0x0

    :goto_1
    invoke-virtual {p1, p0}, Lru/rustore/sdk/pay/internal/dm;->a(Ljava/lang/String;)V

    const/4 p0, 0x1

    return p0
.end method

.method public static final b(Lru/rustore/sdk/pay/internal/ul;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/dm;

    .line 8
    .line 9
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 10
    .line 11
    iget-object p1, p1, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->А:Ljava/lang/Object;

    .line 12
    .line 13
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/am$b;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Lru/rustore/sdk/pay/internal/am$b;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v1

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dm;->f:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 25
    .line 26
    new-instance v0, Lru/rustore/sdk/pay/internal/am$a;

    .line 27
    .line 28
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/am$b;->a:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 29
    .line 30
    invoke-direct {v0, p1, v1}, Lru/rustore/sdk/pay/internal/am$a;-><init>(Lru/rustore/sdk/pay/model/AppUserEmail;Lru/rustore/sdk/pay/internal/vt;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public static final c(Lru/rustore/sdk/pay/internal/ul;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/dm;

    .line 8
    .line 9
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/dm;->d:Lru/rustore/sdk/pay/internal/zl;

    .line 10
    .line 11
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/zl;->a:Lru/rustore/sdk/pay/internal/an;

    .line 12
    .line 13
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/qh;->dismissAllowingStateLoss()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 60
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->f:Landroid/widget/Button;

    if-eqz v0, :cond_0

    new-instance v1, Lׅ/hc2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lׅ/hc2;-><init>(Lru/rustore/sdk/pay/internal/ul;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ul;->g:Lru/rustore/sdk/pay/internal/o6;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 62
    :cond_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v0, :cond_2

    new-instance v1, Lׅ/ic2;

    invoke-direct {v1, p0}, Lׅ/ic2;-><init>(Lru/rustore/sdk/pay/internal/ul;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 63
    :cond_2
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->k:Landroid/widget/Button;

    if-eqz v0, :cond_3

    new-instance v1, Lׅ/hc2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lׅ/hc2;-><init>(Lru/rustore/sdk/pay/internal/ul;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    :cond_3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->l:Landroid/widget/Button;

    if-eqz v0, :cond_4

    new-instance v1, Lׅ/hc2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lׅ/hc2;-><init>(Lru/rustore/sdk/pay/internal/ul;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_4
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ul;->g:Lru/rustore/sdk/pay/internal/o6;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_email_input_content:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Landroid/widget/LinearLayout;

    .line 13
    .line 14
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->c:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_email_field:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/google/android/material/textfield/TextInputLayout;

    .line 23
    .line 24
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    .line 25
    .line 26
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_email_input:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lcom/google/android/material/textfield/TextInputEditText;

    .line 33
    .line 34
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->e:Lcom/google/android/material/textfield/TextInputEditText;

    .line 35
    .line 36
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_send_receipt_button:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroid/widget/Button;

    .line 43
    .line 44
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->f:Landroid/widget/Button;

    .line 45
    .line 46
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_receipt_sending_progress_indicator:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->h:Landroid/view/View;

    .line 53
    .line 54
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_error_message_content:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Landroid/widget/LinearLayout;

    .line 61
    .line 62
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->i:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_error_buttons_content:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Landroid/widget/LinearLayout;

    .line 71
    .line 72
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->j:Landroid/widget/LinearLayout;

    .line 73
    .line 74
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_retry_button:I

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    check-cast p2, Landroid/widget/Button;

    .line 81
    .line 82
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->k:Landroid/widget/Button;

    .line 83
    .line 84
    sget p2, Lru/rustore/sdk/pay/R$id;->sdk_pay_cancel_button:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroid/widget/Button;

    .line 91
    .line 92
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->l:Landroid/widget/Button;

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    sget p2, Lru/rustore/sdk/pay/R$attr;->sdk_pay_stroke_accent:I

    .line 99
    .line 100
    sget v0, Lru/rustore/sdk/pay/R$color;->sdk_pay_stroke_accent_light:I

    .line 101
    .line 102
    invoke-static {p1, p2, v0}, Lru/rustore/sdk/pay/internal/k4;->a(Landroid/content/Context;II)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    new-instance p2, Lru/rustore/sdk/pay/internal/o6;

    .line 107
    .line 108
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul;->d:Lcom/google/android/material/textfield/TextInputLayout;

    .line 109
    .line 110
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1, p1}, Landroid/content/Context;->getColor(I)I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    invoke-direct {p2, v0, p1}, Lru/rustore/sdk/pay/internal/o6;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 119
    .line 120
    .line 121
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ul;->g:Lru/rustore/sdk/pay/internal/o6;

    .line 122
    .line 123
    invoke-virtual {p0}, Lru/rustore/sdk/pay/internal/ul;->a()V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->a:Lkotlin/Lazy;

    .line 127
    .line 128
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Lru/rustore/sdk/pay/internal/dm;

    .line 133
    .line 134
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dm;->g:Lru/rustore/sdk/reactive/subject/Subject;

    .line 135
    .line 136
    const/4 p2, 0x0

    .line 137
    const/4 v0, 0x1

    .line 138
    invoke-static {p1, p2, v0, p2}, Lru/rustore/sdk/reactive/subject/Subject$DefaultImpls;->observe$default(Lru/rustore/sdk/reactive/subject/Subject;Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;ILjava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    new-instance v4, Lru/rustore/sdk/pay/internal/ul$a;

    .line 143
    .line 144
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/internal/ul$a;-><init>(Lru/rustore/sdk/pay/internal/ul;)V

    .line 145
    .line 146
    .line 147
    const/4 v5, 0x3

    .line 148
    const/4 v6, 0x0

    .line 149
    const/4 v2, 0x0

    .line 150
    const/4 v3, 0x0

    .line 151
    invoke-static/range {v1 .. v6}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/observable/Observable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ul;->b:Lru/rustore/sdk/reactive/core/Disposable;

    .line 156
    .line 157
    return-void
.end method
