.class public final Lׅ/j6;
.super Lׅ/my1;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/j6;->A:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/j6;->X:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final y()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/j6;->A:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/j6;->X:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lׅ/g7;

    .line 10
    .line 11
    iget-object v0, v1, Lׅ/g7;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/u6;

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 16
    .line 17
    const/16 v3, 0x8

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Lׅ/b2;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, Lׅ/u6;->p:Landroid/widget/PopupWindow;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v1, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    instance-of v1, v1, Landroid/view/View;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    iget-object v1, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/view/View;

    .line 47
    .line 48
    sget-object v3, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 49
    .line 50
    invoke-static {v1}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    iget-object v1, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 56
    .line 57
    .line 58
    iput-object v2, v1, Lׅ/b2;->p:Landroid/view/View;

    .line 59
    .line 60
    iput-object v2, v1, Lׅ/b2;->A:Lׅ/f2;

    .line 61
    .line 62
    iget-object v1, v1, Lׅ/b2;->р:Landroid/view/View;

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    iget-object v1, v0, Lׅ/u6;->O:Lׅ/e82;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Lׅ/e82;->А(Lׅ/my1;)V

    .line 72
    .line 73
    .line 74
    iput-object v2, v0, Lׅ/u6;->O:Lׅ/e82;

    .line 75
    .line 76
    iget-object v0, v0, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 77
    .line 78
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 79
    .line 80
    invoke-static {v0}, Lׅ/y62;->А(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_0
    check-cast v1, Lׅ/h6;

    .line 85
    .line 86
    iget-object v0, v1, Lׅ/h6;->A:Lׅ/u6;

    .line 87
    .line 88
    iget-object v1, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 89
    .line 90
    const/high16 v3, 0x3f800000    # 1.0f

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Landroid/view/View;->setAlpha(F)V

    .line 93
    .line 94
    .line 95
    iget-object v1, v0, Lׅ/u6;->O:Lׅ/e82;

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Lׅ/e82;->А(Lׅ/my1;)V

    .line 98
    .line 99
    .line 100
    iput-object v2, v0, Lׅ/u6;->O:Lׅ/e82;

    .line 101
    .line 102
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public у()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/j6;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Lׅ/j6;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/h6;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/h6;->A:Lׅ/u6;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/u6;->р:Lׅ/b2;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Lׅ/b2;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
