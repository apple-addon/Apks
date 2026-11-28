.class public final Lׅ/eq;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/eq;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/eq;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 7

    .line 1
    iget v0, p0, Lׅ/eq;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/eq;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/view/View;->isShown()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_4

    .line 20
    :cond_0
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->р()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Н()Lcom/auris/widget/base/FastLayout;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v1, :cond_6

    .line 29
    .line 30
    iget v4, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 31
    .line 32
    const/high16 v5, -0x80000000

    .line 33
    .line 34
    if-ne v4, v5, :cond_1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget v4, v1, Lcom/auris/widget/base/FastLayout;->A:I

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-gt v4, v5, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->P()V

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    sub-int/2addr v4, v6

    .line 54
    sub-int/2addr v4, v5

    .line 55
    iget v5, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 56
    .line 57
    sub-int/2addr v4, v5

    .line 58
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Н()Lcom/auris/widget/base/FastLayout;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    instance-of v5, v0, Lׅ/p71;

    .line 67
    .line 68
    if-eqz v5, :cond_4

    .line 69
    .line 70
    check-cast v0, Lׅ/p71;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    const-class v5, Lcom/auris/widget/base/ScrollingBehavior;

    .line 74
    .line 75
    const v6, 0x7f0d03b6

    .line 76
    .line 77
    .line 78
    invoke-static {v5, v0, v6}, Lׅ/qq0;->С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/auris/widget/base/ScrollingBehavior;

    .line 83
    .line 84
    :goto_0
    if-eqz v0, :cond_5

    .line 85
    .line 86
    neg-int v1, v4

    .line 87
    int-to-float v1, v1

    .line 88
    const/4 v4, 0x0

    .line 89
    invoke-interface {v0, v4, v1, v3}, Lׅ/p71;->В(FFZ)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_5
    invoke-virtual {v1, v3, v4}, Landroid/view/View;->scrollBy(II)V

    .line 94
    .line 95
    .line 96
    :goto_1
    const/4 v3, 0x1

    .line 97
    goto :goto_3

    .line 98
    :cond_6
    :goto_2
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->P()V

    .line 99
    .line 100
    .line 101
    :goto_3
    xor-int/2addr v2, v3

    .line 102
    :goto_4
    return v2

    .line 103
    :pswitch_0
    iget-object v0, p0, Lׅ/eq;->A:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-virtual {v0, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->P(I)V

    .line 109
    .line 110
    .line 111
    const/4 v0, 0x1

    .line 112
    return v0

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
