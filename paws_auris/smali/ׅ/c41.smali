.class public final Lׅ/c41;
.super Lׅ/x00;
.source "_"


# instance fields
.field public final X:Lׅ/zl;

.field public final Х:Lׅ/yl;

.field public final х:Lׅ/ey;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/x00;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/ey;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-direct {p1, p0, p2}, Lׅ/ey;-><init>(Lׅ/x00;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/c41;->х:Lׅ/ey;

    .line 11
    .line 12
    new-instance p1, Lׅ/yl;

    .line 13
    .line 14
    const/4 p2, 0x2

    .line 15
    invoke-direct {p1, p0, p2}, Lׅ/yl;-><init>(Lׅ/x00;I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/c41;->Х:Lׅ/yl;

    .line 19
    .line 20
    new-instance p1, Lׅ/zl;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, Lׅ/zl;-><init>(Lׅ/x00;I)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lׅ/c41;->X:Lׅ/zl;

    .line 26
    .line 27
    return-void
.end method

.method public static A(Lׅ/c41;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of p0, p0, Landroid/text/method/PasswordTransformationMethod;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method


# virtual methods
.method public final В()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/x00;->A:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0202df

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v1, p0, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->Р(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v2, 0x7f08045a

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->H(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lׅ/z1;

    .line 28
    .line 29
    const/4 v2, 0x6

    .line 30
    invoke-direct {v0, v2, p0}, Lׅ/z1;-><init>(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v2}, Lcom/google/android/material/textfield/TextInputLayout;->С(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    .line 42
    .line 43
    iget-object v2, p0, Lׅ/c41;->Х:Lׅ/yl;

    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2, v1}, Lׅ/yl;->В(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lׅ/c41;->X:Lׅ/zl;

    .line 56
    .line 57
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    const/16 v2, 0x10

    .line 71
    .line 72
    if-eq v1, v2, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/16 v2, 0x80

    .line 79
    .line 80
    if-eq v1, v2, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const/16 v2, 0x90

    .line 87
    .line 88
    if-eq v1, v2, :cond_2

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/widget/TextView;->getInputType()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const/16 v2, 0xe0

    .line 95
    .line 96
    if-ne v1, v2, :cond_3

    .line 97
    .line 98
    :cond_2
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 103
    .line 104
    .line 105
    :cond_3
    return-void
.end method
