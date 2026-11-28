.class public final Lׅ/a2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/a2;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/a2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/cz1;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/viewpagerindicator/TabPageIndicator;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 13
    .line 14
    iget v2, v1, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 15
    .line 16
    iget p1, p1, Lׅ/cz1;->B:I

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Landroidx/viewpager/widget/ViewPager;->a(I)V

    .line 19
    .line 20
    .line 21
    if-ne v2, p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_0
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lׅ/a31;

    .line 30
    .line 31
    iget-object v0, p1, Lׅ/lz;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {v1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-static {p1}, Lׅ/a31;->A(Lׅ/a31;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    if-ltz v2, :cond_3

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setSelection(I)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-object p1, v0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 66
    .line 67
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 68
    .line 69
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    return-void

    .line 73
    :pswitch_1
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, Lׅ/ww;

    .line 76
    .line 77
    iget-object v0, p1, Lׅ/lz;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 78
    .line 79
    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 80
    .line 81
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 82
    .line 83
    invoke-static {p1, v0}, Lׅ/ww;->A(Lׅ/ww;Landroid/widget/AutoCompleteTextView;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :pswitch_2
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Lׅ/nl;

    .line 90
    .line 91
    iget-object p1, p1, Lׅ/lz;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 92
    .line 93
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    invoke-interface {v0}, Landroid/text/Editable;->clear()V

    .line 102
    .line 103
    .line 104
    :cond_4
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 105
    .line 106
    iget-object v1, p1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 107
    .line 108
    invoke-virtual {p1, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :pswitch_3
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast p1, Lׅ/ph;

    .line 115
    .line 116
    iget-boolean v0, p1, Lׅ/ph;->р:Z

    .line 117
    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_6

    .line 125
    .line 126
    iget-boolean v0, p1, Lׅ/ph;->О:Z

    .line 127
    .line 128
    if-nez v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const v1, 0x101035b

    .line 135
    .line 136
    .line 137
    filled-new-array {v1}, [I

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    const/4 v1, 0x0

    .line 146
    const/4 v2, 0x1

    .line 147
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    iput-boolean v1, p1, Lׅ/ph;->p:Z

    .line 152
    .line 153
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 154
    .line 155
    .line 156
    iput-boolean v2, p1, Lׅ/ph;->О:Z

    .line 157
    .line 158
    :cond_5
    iget-boolean v0, p1, Lׅ/ph;->p:Z

    .line 159
    .line 160
    if-eqz v0, :cond_6

    .line 161
    .line 162
    invoke-virtual {p1}, Lׅ/ph;->cancel()V

    .line 163
    .line 164
    .line 165
    :cond_6
    return-void

    .line 166
    :pswitch_4
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast p1, Lׅ/x3;

    .line 169
    .line 170
    iget-object v0, p1, Lׅ/x3;->О:Lׅ/v3;

    .line 171
    .line 172
    const/4 v1, 0x1

    .line 173
    iget-object p1, p1, Lׅ/x3;->B:Lׅ/z3;

    .line 174
    .line 175
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :pswitch_5
    iget-object p1, p0, Lׅ/a2;->A:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast p1, Lׅ/nw1;

    .line 186
    .line 187
    invoke-virtual {p1}, Lׅ/nw1;->B()V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
