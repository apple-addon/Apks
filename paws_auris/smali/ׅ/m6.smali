.class public final Lׅ/m6;
.super Lׅ/k02;
.source "_"


# instance fields
.field public final synthetic B:I

.field public final synthetic А:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/m6;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/m6;->А:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final x()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/m6;->B:I

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/m6;->А:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lׅ/i7;

    .line 12
    .line 13
    iget-object v0, v2, Lׅ/i7;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/x6;

    .line 16
    .line 17
    iget-object v1, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 18
    .line 19
    const/16 v2, 0x8

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lׅ/a2;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, Lׅ/x6;->О:Landroid/widget/PopupWindow;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v1, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    instance-of v1, v1, Landroid/view/View;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v1, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/view/View;

    .line 49
    .line 50
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 51
    .line 52
    invoke-static {v1}, Lׅ/i72;->А(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    iget-object v1, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 58
    .line 59
    .line 60
    iput-object v3, v1, Lׅ/a2;->О:Landroid/view/View;

    .line 61
    .line 62
    iput-object v3, v1, Lׅ/a2;->A:Lׅ/i2;

    .line 63
    .line 64
    iput-object v3, v1, Lׅ/a2;->x:Lׅ/f2;

    .line 65
    .line 66
    iget-object v1, v1, Lׅ/a2;->p:Landroid/view/View;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object v1, v0, Lׅ/x6;->о:Lׅ/o82;

    .line 74
    .line 75
    invoke-virtual {v1, v3}, Lׅ/o82;->А(Lׅ/k02;)V

    .line 76
    .line 77
    .line 78
    iput-object v3, v0, Lׅ/x6;->о:Lׅ/o82;

    .line 79
    .line 80
    iget-object v0, v0, Lׅ/x6;->С:Landroid/view/ViewGroup;

    .line 81
    .line 82
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 83
    .line 84
    invoke-static {v0}, Lׅ/i72;->А(Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_0
    check-cast v2, Lׅ/x6;

    .line 89
    .line 90
    iget-object v0, v2, Lׅ/x6;->p:Lׅ/a2;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 93
    .line 94
    .line 95
    iget-object v0, v2, Lׅ/x6;->о:Lׅ/o82;

    .line 96
    .line 97
    invoke-virtual {v0, v3}, Lׅ/o82;->А(Lׅ/k02;)V

    .line 98
    .line 99
    .line 100
    iput-object v3, v2, Lׅ/x6;->о:Lׅ/o82;

    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_1
    check-cast v2, Lׅ/k6;

    .line 104
    .line 105
    iget-object v0, v2, Lׅ/k6;->A:Lׅ/x6;

    .line 106
    .line 107
    iget-object v2, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 108
    .line 109
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 110
    .line 111
    .line 112
    iget-object v1, v0, Lׅ/x6;->о:Lׅ/o82;

    .line 113
    .line 114
    invoke-virtual {v1, v3}, Lׅ/o82;->А(Lׅ/k02;)V

    .line 115
    .line 116
    .line 117
    iput-object v3, v0, Lׅ/x6;->о:Lׅ/o82;

    .line 118
    .line 119
    return-void

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public y()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/m6;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/m6;->А:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    check-cast v2, Lׅ/x6;

    .line 11
    .line 12
    iget-object v0, v2, Lׅ/x6;->p:Lׅ/a2;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lׅ/a2;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v2, Lׅ/x6;->p:Lׅ/a2;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v0, v0, Landroid/view/View;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, v2, Lׅ/x6;->p:Lׅ/a2;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/view/View;

    .line 34
    .line 35
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 36
    .line 37
    invoke-static {v0}, Lׅ/i72;->А(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void

    .line 41
    :pswitch_1
    check-cast v2, Lׅ/k6;

    .line 42
    .line 43
    iget-object v0, v2, Lׅ/k6;->A:Lׅ/x6;

    .line 44
    .line 45
    iget-object v0, v0, Lׅ/x6;->p:Lׅ/a2;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lׅ/a2;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
