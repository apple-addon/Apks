.class public Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;
.super Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;
.source "_"

# interfaces
.implements Lׅ/tk;
.implements Lׅ/b4;


# instance fields
.field public u:Landroid/view/View;

.field public v:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 5
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final H(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Q0(ZZ)Z
    .locals 2

    .line 1
    const v0, 0x7f0d01f0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 15
    .line 16
    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->jumpDrawablesToCurrentState()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return v1
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    const v0, 0x7f0d01f0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->isChecked()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final onFinishInflate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d026b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->u:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0d059a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->v:Landroid/view/View;

    .line 21
    .line 22
    return-void
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public q0(ILjava/lang/CharSequence;Lׅ/d31;ZZ)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->v:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->u:Landroid/view/View;

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p2}, Lׅ/t02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    iget v0, p3, Lׅ/d31;->В:I

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_4

    .line 27
    :cond_0
    if-eqz p4, :cond_4

    .line 28
    .line 29
    if-eqz p3, :cond_1

    .line 30
    .line 31
    iget-object p4, p3, Lׅ/d31;->B:Ljava/lang/CharSequence;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p4, 0x0

    .line 35
    :goto_0
    if-eqz p4, :cond_2

    .line 36
    .line 37
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    if-nez p4, :cond_3

    .line 42
    .line 43
    :cond_2
    if-eqz p3, :cond_3

    .line 44
    .line 45
    iget p4, p3, Lׅ/d31;->А:I

    .line 46
    .line 47
    if-nez p4, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 p4, 0x0

    .line 51
    goto :goto_2

    .line 52
    :cond_4
    :goto_1
    const/16 p4, 0x8

    .line 53
    .line 54
    :goto_2
    invoke-virtual {p1, p4}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    if-eqz p3, :cond_5

    .line 58
    .line 59
    iget-object p4, p3, Lׅ/d31;->B:Ljava/lang/CharSequence;

    .line 60
    .line 61
    if-nez p4, :cond_6

    .line 62
    .line 63
    :cond_5
    const-string p4, ""

    .line 64
    .line 65
    :cond_6
    invoke-static {p1, p4}, Lׅ/t02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    if-eqz p3, :cond_7

    .line 69
    .line 70
    iget p3, p3, Lׅ/d31;->А:I

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_7
    const/4 p3, 0x0

    .line 74
    :goto_3
    instance-of p4, p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 75
    .line 76
    if-eqz p4, :cond_8

    .line 77
    .line 78
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 79
    .line 80
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    instance-of p4, p1, Landroid/widget/TextView;

    .line 85
    .line 86
    if-eqz p4, :cond_9

    .line 87
    .line 88
    check-cast p1, Landroid/widget/TextView;

    .line 89
    .line 90
    invoke-virtual {p1, p3, p2, p2, p2}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(IIII)V

    .line 91
    .line 92
    .line 93
    :goto_4
    invoke-virtual {p0, p5, p2}, Lcom/maxmpz/widget/app/AlertDialogCheckableLayout;->Q0(ZZ)Z

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_9
    new-instance p2, Ljava/lang/AssertionError;

    .line 98
    .line 99
    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    throw p2
.end method
