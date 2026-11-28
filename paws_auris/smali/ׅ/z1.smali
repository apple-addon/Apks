.class public final Lׅ/z1;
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
    iput p1, p0, Lׅ/z1;->B:I

    iput-object p2, p0, Lׅ/z1;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/a22;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, Lׅ/z1;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 3
    iget-object p1, p1, Lׅ/a22;->В:Lcom/google/android/material/appbar/MaterialToolbar;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/z1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/a22;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lcom/google/android/material/appbar/MaterialToolbar;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/google/android/material/appbar/MaterialToolbar;->v:Lׅ/y12;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p1, Lׅ/y12;->A:Lׅ/tt0;

    .line 25
    .line 26
    :goto_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lׅ/tt0;->collapseActionView()Z

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    :pswitch_1
    check-cast p1, Lׅ/cz1;

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lcom/viewpagerindicator/TabPageIndicator;

    .line 37
    .line 38
    iget-object v1, v0, Lcom/viewpagerindicator/TabPageIndicator;->y:Landroidx/viewpager/widget/ViewPager;

    .line 39
    .line 40
    iget v2, v1, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 41
    .line 42
    iget p1, p1, Lׅ/cz1;->B:I

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 45
    .line 46
    .line 47
    if-ne v2, p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void

    .line 53
    :pswitch_2
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lׅ/c41;

    .line 56
    .line 57
    iget-object v0, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 58
    .line 59
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 60
    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-virtual {v1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-static {p1}, Lׅ/c41;->A(Lׅ/c41;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    if-ltz v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setSelection(I)V

    .line 89
    .line 90
    .line 91
    :cond_5
    iget-object p1, v0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 92
    .line 93
    iget-object v1, v0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 94
    .line 95
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 96
    .line 97
    .line 98
    :goto_2
    return-void

    .line 99
    :pswitch_3
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p1, Lcom/google/android/material/datepicker/H;

    .line 102
    .line 103
    iget v0, p1, Lcom/google/android/material/datepicker/H;->B1:I

    .line 104
    .line 105
    const/4 v1, 0x1

    .line 106
    const/4 v2, 0x2

    .line 107
    if-ne v0, v2, :cond_6

    .line 108
    .line 109
    invoke-virtual {p1, v1}, Lcom/google/android/material/datepicker/H;->Р(I)V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_6
    if-ne v0, v1, :cond_7

    .line 114
    .line 115
    invoke-virtual {p1, v2}, Lcom/google/android/material/datepicker/H;->Р(I)V

    .line 116
    .line 117
    .line 118
    :cond_7
    :goto_3
    return-void

    .line 119
    :pswitch_4
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p1, Lׅ/jy;

    .line 122
    .line 123
    iget-object v0, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 124
    .line 125
    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 126
    .line 127
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 128
    .line 129
    invoke-static {p1, v0}, Lׅ/jy;->A(Lׅ/jy;Landroid/widget/AutoCompleteTextView;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_5
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast p1, Lׅ/cm;

    .line 136
    .line 137
    iget-object p1, p1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 138
    .line 139
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-interface {v0}, Landroid/text/Editable;->clear()V

    .line 148
    .line 149
    .line 150
    :cond_8
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 151
    .line 152
    iget-object v1, p1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 153
    .line 154
    invoke-virtual {p1, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :pswitch_6
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast p1, Lׅ/qh;

    .line 161
    .line 162
    iget-boolean v0, p1, Lׅ/qh;->р:Z

    .line 163
    .line 164
    if-eqz v0, :cond_a

    .line 165
    .line 166
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_a

    .line 171
    .line 172
    iget-boolean v0, p1, Lׅ/qh;->О:Z

    .line 173
    .line 174
    if-nez v0, :cond_9

    .line 175
    .line 176
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const v1, 0x101035b

    .line 181
    .line 182
    .line 183
    filled-new-array {v1}, [I

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const/4 v1, 0x0

    .line 192
    const/4 v2, 0x1

    .line 193
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    iput-boolean v1, p1, Lׅ/qh;->p:Z

    .line 198
    .line 199
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 200
    .line 201
    .line 202
    iput-boolean v2, p1, Lׅ/qh;->О:Z

    .line 203
    .line 204
    :cond_9
    iget-boolean v0, p1, Lׅ/qh;->p:Z

    .line 205
    .line 206
    if-eqz v0, :cond_a

    .line 207
    .line 208
    invoke-virtual {p1}, Lׅ/qh;->cancel()V

    .line 209
    .line 210
    .line 211
    :cond_a
    return-void

    .line 212
    :pswitch_7
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p1, Lׅ/z3;

    .line 215
    .line 216
    iget-object v0, p1, Lׅ/z3;->О:Lׅ/x3;

    .line 217
    .line 218
    const/4 v1, 0x1

    .line 219
    iget-object p1, p1, Lׅ/z3;->B:Lׅ/b4;

    .line 220
    .line 221
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :pswitch_8
    iget-object p1, p0, Lׅ/z1;->A:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast p1, Lׅ/lu;

    .line 232
    .line 233
    invoke-virtual {p1}, Lׅ/lu;->X()V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
