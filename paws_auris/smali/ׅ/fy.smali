.class public final Lׅ/fy;
.super Lׅ/gf;
.source "_"


# instance fields
.field public final synthetic Х:Lׅ/jy;


# direct methods
.method public constructor <init>(Lׅ/jy;Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/fy;->Х:Lׅ/jy;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/gf;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;Lׅ/n1;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/gf;->A(Landroid/view/View;Lׅ/n1;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/fy;->Х:Lׅ/jy;

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 9
    .line 10
    invoke-static {p1}, Lׅ/jy;->Х(Landroid/widget/EditText;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const-string p1, "android.widget.Spinner"

    .line 17
    .line 18
    iget-object v0, p2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p2}, Lׅ/n1;->X()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {p2, p1}, Lׅ/n1;->у(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/i1;->х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/fy;->Х:Lׅ/jy;

    .line 5
    .line 6
    iget-object v0, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 9
    .line 10
    instance-of v2, v1, Landroid/widget/AutoCompleteTextView;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    check-cast v1, Landroid/widget/AutoCompleteTextView;

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne p2, v2, :cond_0

    .line 22
    .line 23
    iget-object p2, p1, Lׅ/jy;->Р:Landroid/view/accessibility/AccessibilityManager;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    iget-object p2, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 32
    .line 33
    invoke-static {p2}, Lׅ/jy;->Х(Landroid/widget/EditText;)Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-nez p2, :cond_0

    .line 38
    .line 39
    invoke-static {p1, v1}, Lׅ/jy;->A(Lׅ/jy;Landroid/widget/AutoCompleteTextView;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 44
    .line 45
    const-string p2, "EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used."

    .line 46
    .line 47
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method
