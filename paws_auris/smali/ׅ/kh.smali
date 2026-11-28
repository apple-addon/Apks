.class public final Lׅ/kh;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/kh;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/kh;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/kh;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/kh;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/zm;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {v0, p1}, Lׅ/zm;->y(F)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Ljava/lang/Float;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/high16 v0, 0x437f0000    # 255.0f

    .line 37
    .line 38
    mul-float p1, p1, v0

    .line 39
    .line 40
    float-to-int p1, p1

    .line 41
    iget-object v0, p0, Lׅ/kh;->B:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lׅ/v40;

    .line 44
    .line 45
    iget-object v1, v0, Lׅ/v40;->А:Landroid/graphics/drawable/StateListDrawable;

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 48
    .line 49
    .line 50
    iget-object v1, v0, Lׅ/v40;->A:Landroid/graphics/drawable/Drawable;

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, v0, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/lang/Float;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iget-object v0, p0, Lׅ/kh;->B:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Lׅ/jy;

    .line 74
    .line 75
    iget-object v0, v0, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :pswitch_2
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Ljava/lang/Float;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iget-object v0, p0, Lׅ/kh;->B:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 94
    .line 95
    iget-object v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->y:Lׅ/nq0;

    .line 96
    .line 97
    if-eqz v0, :cond_0

    .line 98
    .line 99
    iget-object v1, v0, Lׅ/nq0;->B:Lׅ/mq0;

    .line 100
    .line 101
    iget v2, v1, Lׅ/mq0;->y:F

    .line 102
    .line 103
    cmpl-float v2, v2, p1

    .line 104
    .line 105
    if-eqz v2, :cond_0

    .line 106
    .line 107
    iput p1, v1, Lׅ/mq0;->y:F

    .line 108
    .line 109
    const/4 p1, 0x1

    .line 110
    iput-boolean p1, v0, Lׅ/nq0;->y:Z

    .line 111
    .line 112
    invoke-virtual {v0}, Lׅ/nq0;->invalidateSelf()V

    .line 113
    .line 114
    .line 115
    :cond_0
    return-void

    .line 116
    nop

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
