.class public Lcom/auraudio/music/ui/widgets/AdavabcedItem3;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/kyleduo/switchbutton/SwitchButton;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/FrameLayout;

.field public e:Landroid/widget/FrameLayout;

.field public f:Landroid/view/View;

.field public g:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 23
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    .line 24
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Recycle"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c(Landroid/content/Context;)V

    .line 5
    sget-object v0, Lcom/auraudio/music/R$styleable;->UserInfo:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x6

    .line 6
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    invoke-virtual {p2}, Landroid/widget/TextView;->setSingleLine()V

    .line 9
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 10
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    const v1, 0x7f0603e2

    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    :cond_0
    const/4 p2, 0x3

    const/4 v0, 0x1

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    const/4 v1, 0x2

    .line 12
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    const/4 v1, 0x4

    const/4 v2, 0x5

    const/4 v3, 0x0

    if-eqz p2, :cond_2

    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    invoke-virtual {p2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 14
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    check-cast p2, Landroid/widget/RelativeLayout$LayoutParams;

    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {p2, v2}, Landroid/widget/RelativeLayout$LayoutParams;->removeRule(I)V

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    :cond_1
    const v0, 0x7f0a01c2

    .line 17
    invoke-virtual {p2, v2, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    invoke-virtual {v0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_0

    .line 19
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    :goto_0
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    .line 22
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e:Landroid/widget/FrameLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic a(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->f(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c(Landroid/content/Context;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f0d0078

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v1, p0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0a0739

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->f:Landroid/view/View;

    .line 23
    .line 24
    const v1, 0x7f0a0060

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/TextView;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    .line 34
    .line 35
    const v1, 0x7f0a005f

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/widget/ImageView;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->g:Landroid/widget/ImageView;

    .line 45
    .line 46
    const v1, 0x7f0a005e

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 54
    .line 55
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 56
    .line 57
    const v1, 0x7f0a00f2

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroid/widget/FrameLayout;

    .line 65
    .line 66
    iput-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    .line 67
    .line 68
    const v1, 0x7f0a08a9

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/FrameLayout;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e:Landroid/widget/FrameLayout;

    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 84
    .line 85
    const v3, 0x7f0804dc

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 96
    .line 97
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 101
    .line 102
    const v1, 0x7f130118

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 113
    .line 114
    new-instance v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3$a;

    .line 115
    .line 116
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3$a;-><init>(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public e(Landroid/content/Context;II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->g:Landroid/widget/ImageView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->g:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->g:Landroid/widget/ImageView;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3$b;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1, p3}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3$b;-><init>(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final f(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const p1, 0x7f0d00ca

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, LP6/A;->o(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v1, 0x7f0a092c

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance p2, LP6/a;

    .line 55
    .line 56
    invoke-direct {p2, v0}, LP6/a;-><init>(LP6/A;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LP6/A;->show()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBottomLineShowLong(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout$LayoutParams;->removeRule(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const p1, 0x7f0a01c2

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(II)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->d:Landroid/widget/FrameLayout;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public setEnabled(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/RelativeLayout;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    .line 16
    .line 17
    const v1, 0x7f0603e2

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 24
    .line 25
    const/high16 v0, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    .line 36
    .line 37
    const v1, 0x7f0603e3

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 44
    .line 45
    const v0, 0x3ecccccd    # 0.4f

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method public setText(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setToggleVisible(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->b:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/16 p1, 0x8

    .line 8
    .line 9
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setTopLineShow(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
