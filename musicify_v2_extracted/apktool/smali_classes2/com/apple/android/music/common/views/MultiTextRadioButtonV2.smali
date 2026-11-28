.class public final Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;
.super Landroid/widget/RelativeLayout;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u000e\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;",
        "Landroid/widget/RelativeLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "b",
        "",
        "setChecked",
        "(Z)V",
        "Landroid/view/View$OnClickListener;",
        "l",
        "setOnClickListener",
        "(Landroid/view/View$OnClickListener;)V",
        "enabled",
        "setEnabled",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic x:I


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Landroid/widget/RadioButton;

.field public final g:Landroid/view/View;

.field public h:Z

.field public final j:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k:Lcom/apple/android/music/common/views/CustomTextView;

.field public l:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-direct {p0, p1, v0, v2, v1}, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    const/4 v1, 0x0

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x1

    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->l:Z

    if-eqz p2, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/P0;->m:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const-string v0, "obtainStyledAttributes(...)"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    const/4 v1, 0x0

    .line 6
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->b:I

    .line 7
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->c:I

    const/4 v0, 0x3

    const v2, 0x7f06010f

    .line 8
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->d:I

    const/4 v0, 0x4

    .line 9
    invoke-virtual {p2, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->e:I

    .line 10
    invoke-virtual {p2, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->a:Z

    .line 11
    :cond_0
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    const p2, 0x7f0d049c

    invoke-virtual {p1, p2, p0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->g:Landroid/view/View;

    const/4 p2, 0x0

    if-eqz p1, :cond_1

    const p3, 0x7f0a0ad7

    .line 12
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_1
    move-object p1, p2

    :goto_0
    const-string p3, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"

    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    iput-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->g:Landroid/view/View;

    if-eqz p1, :cond_2

    const v0, 0x7f0a0a60

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    goto :goto_1

    :cond_2
    move-object p1, p2

    :goto_1
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    iput-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->g:Landroid/view/View;

    if-eqz p1, :cond_3

    const p2, 0x7f0a0921

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    :cond_3
    const-string p1, "null cannot be cast to non-null type android.widget.RadioButton"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Landroid/widget/RadioButton;

    iput-object p2, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->f:Landroid/widget/RadioButton;

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {p2, p1}, Landroid/view/View;->setId(I)V

    .line 16
    iget p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->b:I

    if-eqz p1, :cond_4

    .line 17
    iget-object p2, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    .line 18
    :cond_4
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->h:Z

    iget p2, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->d:I

    if-eqz p1, :cond_6

    .line 19
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    iget v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->e:I

    if-eqz v0, :cond_5

    move p2, v0

    .line 20
    :cond_5
    invoke-virtual {p3, p2}, Landroid/content/Context;->getColor(I)I

    move-result p2

    .line 21
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_2

    .line 22
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    .line 23
    invoke-virtual {p3, p2}, Landroid/content/Context;->getColor(I)I

    move-result p2

    .line 24
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 25
    :goto_2
    iget p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->c:I

    if-eqz p1, :cond_7

    .line 26
    iget-object p2, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->j:Lcom/apple/android/music/common/views/CustomTextView;

    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(I)V

    goto :goto_3

    .line 27
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->j:Lcom/apple/android/music/common/views/CustomTextView;

    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->f:Landroid/widget/RadioButton;

    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    iget-boolean p0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->a:Z

    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 p3, 0x0

    .line 29
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public final isEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setChecked(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->f:Landroid/widget/RadioButton;

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->h:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    instance-of p1, p1, Landroid/widget/RadioGroup;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "null cannot be cast to non-null type android.widget.RadioGroup"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast p1, Landroid/widget/RadioGroup;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1, v0}, Landroid/widget/RadioGroup;->check(I)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->h:Z

    .line 43
    .line 44
    iget v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->d:I

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget p0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->e:I

    .line 58
    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    move v0, p0

    .line 62
    :cond_2
    invoke-virtual {v1, v0}, Landroid/content/Context;->getColor(I)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public setEnabled(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->l:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->f:Landroid/widget/RadioButton;

    .line 4
    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/h0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, Lcom/apple/android/music/common/views/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->f:Landroid/widget/RadioButton;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
