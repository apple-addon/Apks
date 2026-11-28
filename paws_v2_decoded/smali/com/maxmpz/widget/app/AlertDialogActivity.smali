.class public Lcom/maxmpz/widget/app/AlertDialogActivity;
.super Lcom/maxmpz/widget/app/BasePowerWidgetActivity;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lׅ/pt;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements Lׅ/ug0;


# static fields
.field public static volatile e:Ljava/lang/ref/WeakReference;


# instance fields
.field public C:Lcom/maxmpz/widget/MsgBus;

.field public O:Landroid/content/Intent;

.field public a:Z

.field public b:Lׅ/d4;

.field public c:I

.field public final d:Lׅ/Н;

.field public o:I

.field public О:Lcom/maxmpz/widget/base/FastLayout;

.field public С:I

.field public о:Z

.field public с:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    iput v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->c:I

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->с:I

    .line 13
    .line 14
    new-instance v0, Lׅ/Н;

    .line 15
    .line 16
    const/4 v1, 0x6

    .line 17
    invoke-direct {v0, v1, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->d:Lׅ/Н;

    .line 21
    .line 22
    return-void
.end method

.method public static getLastStarted()Lcom/maxmpz/widget/app/AlertDialogActivity;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->e:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method


# virtual methods
.method public final B(Lׅ/v02;Landroid/content/res/Resources$Theme;)V
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lׅ/sv1;

    .line 3
    .line 4
    iget-object v1, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 5
    .line 6
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 18
    .line 19
    const-string v1, "EXTRA_HAS_WEAK_MAP_VIEW"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x5

    .line 26
    const/4 v2, 0x4

    .line 27
    const/4 v3, 0x6

    .line 28
    const/4 v4, 0x3

    .line 29
    const/4 v5, 0x7

    .line 30
    const/16 v6, 0x8

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const-string v8, "EXTRA_TITLE"

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 38
    .line 39
    const-string v9, "EXTRA_VIEW"

    .line 40
    .line 41
    invoke-virtual {v0, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 48
    .line 49
    const-string v9, "EXTRA_CUSTOM_NO_PADDING"

    .line 50
    .line 51
    invoke-virtual {v0, v9, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 58
    .line 59
    invoke-virtual {v0, v8}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-nez v0, :cond_1

    .line 64
    .line 65
    const/16 v0, 0x8

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v0, 0x7

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 71
    .line 72
    const-string v9, "EXTRA_ITEMS"

    .line 73
    .line 74
    invoke-virtual {v0, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    const/4 v0, 0x3

    .line 81
    goto :goto_0

    .line 82
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 83
    .line 84
    invoke-virtual {v0, v8}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 91
    .line 92
    const-string v9, "EXTRA_POSITIVE_BUTTON"

    .line 93
    .line 94
    invoke-virtual {v0, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_4

    .line 99
    .line 100
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 101
    .line 102
    const-string v10, "EXTRA_NEGATIVE_BUTTON"

    .line 103
    .line 104
    invoke-virtual {v0, v10}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_4

    .line 109
    .line 110
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 111
    .line 112
    invoke-virtual {v0, v9}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_4

    .line 117
    .line 118
    const/4 v0, 0x1

    .line 119
    goto :goto_0

    .line 120
    :cond_4
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 121
    .line 122
    const-string v9, "EXTRA_PREFER_VERTICAL_BUTTONS"

    .line 123
    .line 124
    invoke-virtual {v0, v9, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_6

    .line 129
    .line 130
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 131
    .line 132
    invoke-virtual {v0, v8}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-nez v0, :cond_5

    .line 137
    .line 138
    const/4 v0, 0x6

    .line 139
    goto :goto_0

    .line 140
    :cond_5
    const/4 v0, 0x4

    .line 141
    goto :goto_0

    .line 142
    :cond_6
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 143
    .line 144
    invoke-virtual {v0, v8}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-nez v0, :cond_7

    .line 149
    .line 150
    const/4 v0, 0x5

    .line 151
    goto :goto_0

    .line 152
    :cond_7
    const/4 v0, 0x2

    .line 153
    :goto_0
    iput v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 154
    .line 155
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 156
    .line 157
    const-string v7, "EXTRA_PREFER_GRAVITY"

    .line 158
    .line 159
    const/16 v8, 0x50

    .line 160
    .line 161
    invoke-virtual {v0, v7, v8}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    and-int/lit8 v0, v0, 0x70

    .line 166
    .line 167
    const/16 v7, 0x10

    .line 168
    .line 169
    if-eq v0, v7, :cond_8

    .line 170
    .line 171
    const/4 v0, 0x0

    .line 172
    goto :goto_1

    .line 173
    :cond_8
    const-string v0, "_centered"

    .line 174
    .line 175
    :goto_1
    iget v7, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 176
    .line 177
    const-string v8, "_list"

    .line 178
    .line 179
    const-string v9, ""

    .line 180
    .line 181
    if-ne v7, v4, :cond_a

    .line 182
    .line 183
    if-eqz v0, :cond_9

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_9
    move-object v0, v9

    .line 187
    :goto_2
    invoke-virtual {v8, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    goto :goto_7

    .line 192
    :cond_a
    if-ne v7, v2, :cond_c

    .line 193
    .line 194
    if-eqz v0, :cond_b

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_b
    move-object v0, v9

    .line 198
    :goto_3
    const-string v1, "_vertical_buttons"

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    goto :goto_7

    .line 205
    :cond_c
    if-ne v7, v1, :cond_e

    .line 206
    .line 207
    if-eqz v0, :cond_d

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_d
    move-object v0, v9

    .line 211
    :goto_4
    const-string v1, "_no_title"

    .line 212
    .line 213
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    goto :goto_7

    .line 218
    :cond_e
    if-ne v7, v3, :cond_f

    .line 219
    .line 220
    const-string v0, "_no_title_vertical_buttons"

    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_f
    if-ne v7, v5, :cond_11

    .line 224
    .line 225
    if-eqz v0, :cond_10

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_10
    move-object v0, v9

    .line 229
    :goto_5
    invoke-virtual {v8, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    goto :goto_7

    .line 234
    :cond_11
    if-ne v7, v6, :cond_13

    .line 235
    .line 236
    if-eqz v0, :cond_12

    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_12
    move-object v0, v9

    .line 240
    :goto_6
    const-string v1, "_list_no_title"

    .line 241
    .line 242
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    :cond_13
    :goto_7
    invoke-virtual {p0, p1, v0, p2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->В(Lׅ/v02;Ljava/lang/String;Landroid/content/res/Resources$Theme;)V

    .line 247
    .line 248
    .line 249
    return-void
.end method

.method public final synthetic O(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic O0(Lׅ/s51;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final X(ILׅ/xf0;Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroid/text/Spanned;

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    move-object p3, p2

    .line 28
    :cond_0
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    instance-of p2, p3, Landroid/text/Spanned;

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public canCollapseDialog(Z)Z
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v2

    .line 24
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public collapseDialog()V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic f(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 7
    .line 8
    new-instance v5, Lcom/maxmpz/widget/app/ActivityResult;

    .line 9
    .line 10
    invoke-direct {v5, p0, p1, p2, p3}, Lcom/maxmpz/widget/app/ActivityResult;-><init>(Landroid/app/Activity;IILandroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    const v2, 0x7f0d0181

    .line 14
    .line 15
    .line 16
    const/16 v3, 0xb

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    const v2, 0x7f0d0181

    .line 10
    .line 11
    .line 12
    const/16 v3, 0xf

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onBackButtonIntercepted()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 9

    .line 1
    const p1, 0x7f0d0180

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 7
    .line 8
    if-ne p4, p1, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0d0236

    .line 11
    .line 12
    .line 13
    const p2, 0x7f0d049b

    .line 14
    .line 15
    .line 16
    const-string p4, ""

    .line 17
    .line 18
    const v0, 0x7f0d0234

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x1

    .line 24
    packed-switch p3, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    :cond_0
    :pswitch_0
    move-object p2, p0

    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :pswitch_1
    instance-of p1, p5, Ljava/lang/CharSequence;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    check-cast p5, Ljava/lang/CharSequence;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroid/widget/TextView;

    .line 41
    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/widget/TextView;

    .line 53
    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_2
    instance-of p1, p5, Ljava/lang/Boolean;

    .line 61
    .line 62
    if-eqz p1, :cond_0

    .line 63
    .line 64
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p5, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_3
    instance-of p1, p5, Ljava/lang/Boolean;

    .line 79
    .line 80
    if-eqz p1, :cond_0

    .line 81
    .line 82
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p5, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_4
    instance-of p1, p5, Ljava/lang/Integer;

    .line 97
    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 105
    .line 106
    check-cast p5, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_5
    instance-of p1, p5, Ljava/lang/Boolean;

    .line 117
    .line 118
    if-eqz p1, :cond_0

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p5, Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    const-string p3, "EXTRA_DISMISS_ON_POSITIVE"

    .line 131
    .line 132
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_6
    instance-of p3, p5, Lׅ/q81;

    .line 137
    .line 138
    if-eqz p3, :cond_0

    .line 139
    .line 140
    check-cast p5, Lׅ/q81;

    .line 141
    .line 142
    iget-object p3, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 143
    .line 144
    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    .line 145
    .line 146
    .line 147
    move-result p3

    .line 148
    if-eqz p3, :cond_4

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Landroid/widget/TextView;

    .line 155
    .line 156
    if-eqz p1, :cond_2

    .line 157
    .line 158
    iget-object p3, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 159
    .line 160
    invoke-virtual {p3}, Landroid/view/View;->getPaddingLeft()I

    .line 161
    .line 162
    .line 163
    move-result p3

    .line 164
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 165
    .line 166
    .line 167
    move-result p4

    .line 168
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    iget-object v2, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 175
    .line 176
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    invoke-virtual {p1, p3, p4, v0, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 181
    .line 182
    .line 183
    :cond_2
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Landroid/widget/TextView;

    .line 188
    .line 189
    if-eqz p1, :cond_3

    .line 190
    .line 191
    iget-object p2, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 192
    .line 193
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    .line 194
    .line 195
    .line 196
    move-result p2

    .line 197
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    iget-object p4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 202
    .line 203
    invoke-virtual {p4}, Landroid/view/View;->getPaddingRight()I

    .line 204
    .line 205
    .line 206
    move-result p4

    .line 207
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-virtual {p1, p2, p3, p4, v0}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 214
    .line 215
    .line 216
    :cond_3
    iget-object p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 217
    .line 218
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 219
    .line 220
    .line 221
    move-result p2

    .line 222
    invoke-virtual {p1, v1, p2, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 223
    .line 224
    .line 225
    :cond_4
    iget v3, p5, Lׅ/q81;->Х:I

    .line 226
    .line 227
    iget-object v4, p5, Lׅ/q81;->В:[Ljava/lang/CharSequence;

    .line 228
    .line 229
    iget-object v5, p5, Lׅ/q81;->B:[Ljava/lang/CharSequence;

    .line 230
    .line 231
    iget-object v6, p5, Lׅ/q81;->А:[I

    .line 232
    .line 233
    iget-object v7, p5, Lׅ/q81;->х:[I

    .line 234
    .line 235
    iget-object v8, p5, Lׅ/q81;->A:[Z

    .line 236
    .line 237
    move-object v2, p0

    .line 238
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/widget/app/AlertDialogActivity;->x(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I[Z)V

    .line 239
    .line 240
    .line 241
    move-object p2, v2

    .line 242
    return-void

    .line 243
    :pswitch_7
    move-object p2, p0

    .line 244
    instance-of p3, p5, Ljava/lang/CharSequence;

    .line 245
    .line 246
    if-eqz p3, :cond_5

    .line 247
    .line 248
    check-cast p5, Ljava/lang/CharSequence;

    .line 249
    .line 250
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Landroid/widget/TextView;

    .line 255
    .line 256
    if-eqz p1, :cond_f

    .line 257
    .line 258
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_5
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    check-cast p1, Landroid/widget/TextView;

    .line 267
    .line 268
    if-eqz p1, :cond_f

    .line 269
    .line 270
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 271
    .line 272
    .line 273
    return-void

    .line 274
    :pswitch_8
    move-object p2, p0

    .line 275
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 276
    .line 277
    if-ne p5, p1, :cond_6

    .line 278
    .line 279
    const/4 v1, 0x1

    .line 280
    :cond_6
    iput-boolean v1, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 281
    .line 282
    return-void

    .line 283
    :pswitch_9
    move-object p2, p0

    .line 284
    instance-of p1, p5, Lׅ/p81;

    .line 285
    .line 286
    if-eqz p1, :cond_f

    .line 287
    .line 288
    check-cast p5, Lׅ/p81;

    .line 289
    .line 290
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    iget p3, p5, Lׅ/p81;->В:I

    .line 295
    .line 296
    iget p4, p5, Lׅ/p81;->B:I

    .line 297
    .line 298
    invoke-virtual {p0, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p4

    .line 302
    invoke-virtual {p1, p3, p4, p0}, Lcom/maxmpz/widget/base/DialogBehavior;->О(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :pswitch_a
    move-object p2, p0

    .line 307
    const p1, 0x7f0d0232

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 315
    .line 316
    if-ne p5, p3, :cond_7

    .line 317
    .line 318
    const/4 v1, 0x1

    .line 319
    :cond_7
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 320
    .line 321
    .line 322
    return-void

    .line 323
    :pswitch_b
    move-object p2, p0

    .line 324
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 325
    .line 326
    const/16 p3, 0x17

    .line 327
    .line 328
    if-lt p1, p3, :cond_f

    .line 329
    .line 330
    check-cast p5, [Ljava/lang/String;

    .line 331
    .line 332
    const/16 p1, 0x3e8

    .line 333
    .line 334
    invoke-virtual {p0, p5, p1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 335
    .line 336
    .line 337
    return-void

    .line 338
    :pswitch_c
    move-object p2, p0

    .line 339
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 344
    .line 345
    if-ne p5, p3, :cond_8

    .line 346
    .line 347
    const/4 v1, 0x1

    .line 348
    :cond_8
    invoke-virtual {p1, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 349
    .line 350
    .line 351
    return-void

    .line 352
    :pswitch_d
    move-object p2, p0

    .line 353
    instance-of p1, p5, Ljava/lang/CharSequence;

    .line 354
    .line 355
    if-eqz p1, :cond_9

    .line 356
    .line 357
    iput-boolean v2, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 358
    .line 359
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    move-object v3, p5

    .line 364
    check-cast v3, Ljava/lang/CharSequence;

    .line 365
    .line 366
    const/4 v2, 0x0

    .line 367
    const/16 v6, 0x3e8

    .line 368
    .line 369
    const/4 v5, 0x1

    .line 370
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 371
    .line 372
    .line 373
    return-void

    .line 374
    :cond_9
    instance-of p1, p5, Lׅ/n81;

    .line 375
    .line 376
    if-eqz p1, :cond_f

    .line 377
    .line 378
    check-cast p5, Lׅ/n81;

    .line 379
    .line 380
    iput-boolean v2, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 381
    .line 382
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    iget v4, p5, Lׅ/n81;->В:I

    .line 387
    .line 388
    iget-object v5, p5, Lׅ/n81;->B:Ljava/lang/CharSequence;

    .line 389
    .line 390
    iget-object v6, p5, Lׅ/n81;->А:Ljava/lang/CharSequence;

    .line 391
    .line 392
    const/4 v7, 0x1

    .line 393
    iget v8, p5, Lׅ/n81;->A:I

    .line 394
    .line 395
    invoke-virtual/range {v3 .. v8}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 396
    .line 397
    .line 398
    return-void

    .line 399
    :pswitch_e
    move-object p2, p0

    .line 400
    iput-boolean v2, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 401
    .line 402
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    instance-of p3, p5, Ljava/lang/CharSequence;

    .line 407
    .line 408
    if-eqz p3, :cond_a

    .line 409
    .line 410
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object p4

    .line 414
    :cond_a
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :pswitch_f
    move-object p2, p0

    .line 419
    iput-boolean v1, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 420
    .line 421
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    instance-of p3, p5, Ljava/lang/CharSequence;

    .line 426
    .line 427
    if-eqz p3, :cond_b

    .line 428
    .line 429
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p4

    .line 433
    :cond_b
    invoke-virtual {p1, p4}, Lcom/maxmpz/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    return-void

    .line 437
    :pswitch_10
    move-object p2, p0

    .line 438
    instance-of p1, p5, Ljava/lang/CharSequence;

    .line 439
    .line 440
    if-eqz p1, :cond_c

    .line 441
    .line 442
    check-cast p5, Ljava/lang/CharSequence;

    .line 443
    .line 444
    invoke-virtual {p0, p5}, Lcom/maxmpz/widget/app/AlertDialogActivity;->setTitle(Ljava/lang/CharSequence;)V

    .line 445
    .line 446
    .line 447
    return-void

    .line 448
    :cond_c
    invoke-virtual {p0, v4}, Lcom/maxmpz/widget/app/AlertDialogActivity;->setTitle(Ljava/lang/CharSequence;)V

    .line 449
    .line 450
    .line 451
    return-void

    .line 452
    :pswitch_11
    move-object p2, p0

    .line 453
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 454
    .line 455
    .line 456
    return-void

    .line 457
    :pswitch_12
    move-object p2, p0

    .line 458
    iput p3, p2, Lcom/maxmpz/widget/app/AlertDialogActivity;->c:I

    .line 459
    .line 460
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 461
    .line 462
    .line 463
    move-result-object p1

    .line 464
    if-eqz p5, :cond_e

    .line 465
    .line 466
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 467
    .line 468
    if-ne p5, p3, :cond_d

    .line 469
    .line 470
    goto :goto_0

    .line 471
    :cond_d
    const/4 v2, 0x0

    .line 472
    :cond_e
    :goto_0
    invoke-virtual {p1, v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 473
    .line 474
    .line 475
    :cond_f
    :goto_1
    return-void

    .line 476
    nop

    .line 477
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_0
        :pswitch_b
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    :goto_0
    move-object v5, p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :goto_1
    const v2, 0x7f0d0181

    .line 15
    .line 16
    .line 17
    const/16 v3, 0x9

    .line 18
    .line 19
    move-object v1, p0

    .line 20
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v2, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const v2, 0x7f0d0181

    .line 18
    .line 19
    .line 20
    const/4 v3, -0x1

    .line 21
    move-object v1, p0

    .line 22
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "EXTRA_DISMISS_ON_POSITIVE"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_9

    .line 36
    .line 37
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v6, v7}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    const v2, 0x7f0d0233

    .line 46
    .line 47
    .line 48
    if-ne v0, v2, :cond_1

    .line 49
    .line 50
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 51
    .line 52
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const v2, 0x7f0d0181

    .line 56
    .line 57
    .line 58
    const/4 v3, -0x2

    .line 59
    move-object v1, p0

    .line 60
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v2, "EXTRA_DISMISS_ON_NEGATIVE"

    .line 68
    .line 69
    invoke-virtual {v0, v2, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_9

    .line 74
    .line 75
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0, v6, v7}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_1
    const v2, 0x7f0d0232

    .line 84
    .line 85
    .line 86
    if-ne v0, v2, :cond_7

    .line 87
    .line 88
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->a:Z

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    iget v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->с:I

    .line 93
    .line 94
    const/4 v2, 0x2

    .line 95
    if-eq v0, v2, :cond_2

    .line 96
    .line 97
    goto/16 :goto_2

    .line 98
    .line 99
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 100
    .line 101
    if-eqz v0, :cond_9

    .line 102
    .line 103
    iget-object v2, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 104
    .line 105
    iget-object v3, v0, Lׅ/d4;->s:[Z

    .line 106
    .line 107
    if-eqz v3, :cond_9

    .line 108
    .line 109
    invoke-virtual {v2}, Lׅ/ej0;->X()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-lez v3, :cond_9

    .line 114
    .line 115
    iget-object v0, v0, Lׅ/d4;->s:[Z

    .line 116
    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    array-length v3, v0

    .line 120
    const/4 v4, 0x0

    .line 121
    :goto_0
    if-ge v4, v3, :cond_4

    .line 122
    .line 123
    aget-boolean v5, v0, v4

    .line 124
    .line 125
    if-nez v5, :cond_3

    .line 126
    .line 127
    const/4 v3, 0x1

    .line 128
    goto :goto_1

    .line 129
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    const/4 v3, 0x0

    .line 133
    :goto_1
    array-length v4, v0

    .line 134
    invoke-static {v0, v6, v4, v3}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0, v3, v7}, Lׅ/s21;->Q(Lׅ/aj0;ZZ)V

    .line 142
    .line 143
    .line 144
    move v6, v3

    .line 145
    :cond_5
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 146
    .line 147
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 148
    .line 149
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    const v2, 0x7f0d0181

    .line 154
    .line 155
    .line 156
    const/16 v3, 0xe

    .line 157
    .line 158
    move-object v1, p0

    .line 159
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_6
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 164
    .line 165
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    const v2, 0x7f0d0181

    .line 169
    .line 170
    .line 171
    const/4 v3, -0x3

    .line 172
    move-object v1, p0

    .line 173
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const-string v2, "EXTRA_DISMISS_ON_NEUTRAL"

    .line 181
    .line 182
    invoke-virtual {v0, v2, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_9

    .line 187
    .line 188
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0, v6, v7}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :cond_7
    const v2, 0x7f0d03eb

    .line 197
    .line 198
    .line 199
    if-ne v0, v2, :cond_8

    .line 200
    .line 201
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 202
    .line 203
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    const v2, 0x7f0d0181

    .line 207
    .line 208
    .line 209
    const/4 v3, -0x4

    .line 210
    move-object v1, p0

    .line 211
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0, v6, v7}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_8
    const v2, 0x7f0d0490

    .line 223
    .line 224
    .line 225
    if-ne v0, v2, :cond_9

    .line 226
    .line 227
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 228
    .line 229
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 230
    .line 231
    const/4 v5, 0x0

    .line 232
    const v2, 0x7f0d0181

    .line 233
    .line 234
    .line 235
    const/4 v3, -0x5

    .line 236
    move-object v1, p0

    .line 237
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_9
    :goto_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 8
    .line 9
    const-string v2, "EXTRA_SERIAL"

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iput v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 17
    .line 18
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 19
    .line 20
    const-string v2, "EXTRA_ANIM"

    .line 21
    .line 22
    const/4 v8, 0x1

    .line 23
    invoke-virtual {v1, v2, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    if-nez v9, :cond_0

    .line 28
    .line 29
    const/high16 v1, 0x10a0000

    .line 30
    .line 31
    const v2, 0x10a0001

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onCreate(Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f04001e

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->х(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    goto/16 :goto_a

    .line 50
    .line 51
    :cond_1
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 52
    .line 53
    const-string v2, "EXTRA_CANCELABLE"

    .line 54
    .line 55
    invoke-virtual {v1, v2, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iput-boolean v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 60
    .line 61
    const v1, 0x7f0d0237

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 69
    .line 70
    iput-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 71
    .line 72
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 73
    .line 74
    const-string v2, "EXTRA_BG"

    .line 75
    .line 76
    invoke-virtual {v1, v2, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-nez v1, :cond_2

    .line 81
    .line 82
    const v1, 0x7f0d03d1

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    invoke-virtual {v1, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 92
    .line 93
    .line 94
    :cond_2
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 95
    .line 96
    const-string v2, "EXTRA_TITLE"

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    if-eqz v12, :cond_3

    .line 103
    .line 104
    invoke-virtual {v0, v12}, Lcom/maxmpz/widget/app/AlertDialogActivity;->setTitle(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 108
    .line 109
    const-string v2, "EXTRA_VIEW"

    .line 110
    .line 111
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 116
    .line 117
    const-string v3, "EXTRA_HAS_WEAK_MAP_VIEW"

    .line 118
    .line 119
    invoke-virtual {v2, v3, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/4 v11, 0x5

    .line 124
    const/4 v13, 0x6

    .line 125
    const/4 v14, 0x4

    .line 126
    const/4 v15, 0x2

    .line 127
    const/4 v4, 0x3

    .line 128
    if-nez v1, :cond_4

    .line 129
    .line 130
    if-eqz v2, :cond_5

    .line 131
    .line 132
    :cond_4
    const/4 v2, 0x5

    .line 133
    const/4 v3, 0x3

    .line 134
    const/4 v4, 0x0

    .line 135
    const/4 v5, 0x6

    .line 136
    const/4 v6, 0x4

    .line 137
    const/4 v10, 0x2

    .line 138
    goto/16 :goto_7

    .line 139
    .line 140
    :cond_5
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 141
    .line 142
    const-string v2, "EXTRA_MESSAGE"

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getCharSequenceExtra(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 149
    .line 150
    const-string v5, "EXTRA_MESSAGE_HINT"

    .line 151
    .line 152
    invoke-virtual {v2, v5}, Landroid/content/Intent;->getCharSequenceExtra(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    const-string v6, "EXTRA_ICON"

    .line 161
    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-nez v5, :cond_10

    .line 169
    .line 170
    :cond_6
    iget v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 171
    .line 172
    if-ne v5, v4, :cond_7

    .line 173
    .line 174
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    const v10, 0x7f04004b

    .line 179
    .line 180
    .line 181
    iget-object v3, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 182
    .line 183
    invoke-virtual {v5, v10, v3, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_7
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    const v5, 0x7f04002d

    .line 192
    .line 193
    .line 194
    iget-object v10, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 195
    .line 196
    invoke-virtual {v3, v5, v10, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    :goto_0
    iget v3, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 200
    .line 201
    if-eq v3, v15, :cond_9

    .line 202
    .line 203
    if-eq v3, v14, :cond_9

    .line 204
    .line 205
    if-eq v3, v13, :cond_9

    .line 206
    .line 207
    if-eq v3, v11, :cond_9

    .line 208
    .line 209
    if-ne v3, v4, :cond_8

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_8
    if-ne v3, v8, :cond_a

    .line 213
    .line 214
    const v2, 0x7f0d05e7

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_9
    :goto_1
    const v3, 0x7f0d0236

    .line 219
    .line 220
    .line 221
    sget-object v5, Lcom/maxmpz/widget/app/PseudoAlertDialog;->K:Lׅ/xf0;

    .line 222
    .line 223
    invoke-virtual {v0, v3, v5, v1}, Lcom/maxmpz/widget/app/AlertDialogActivity;->X(ILׅ/xf0;Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    const v3, 0x7f0d049b

    .line 227
    .line 228
    .line 229
    sget-object v5, Lcom/maxmpz/widget/app/PseudoAlertDialog;->H:Lׅ/xf0;

    .line 230
    .line 231
    invoke-virtual {v0, v3, v5, v2}, Lcom/maxmpz/widget/app/AlertDialogActivity;->X(ILׅ/xf0;Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    :cond_a
    const v2, 0x7f0d01e1

    .line 235
    .line 236
    .line 237
    :goto_2
    iget-object v3, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 238
    .line 239
    invoke-virtual {v3, v6, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 244
    .line 245
    const-string v10, "EXTRA_HAS_WEAK_MAP_ICON"

    .line 246
    .line 247
    invoke-virtual {v5, v10, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-nez v3, :cond_b

    .line 252
    .line 253
    if-eqz v5, :cond_10

    .line 254
    .line 255
    :cond_b
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    if-eqz v3, :cond_d

    .line 260
    .line 261
    instance-of v5, v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 262
    .line 263
    if-eqz v5, :cond_c

    .line 264
    .line 265
    move-object v5, v2

    .line 266
    check-cast v5, Lcom/maxmpz/widget/base/FastTextView;

    .line 267
    .line 268
    invoke-virtual {v5, v3}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 269
    .line 270
    .line 271
    goto :goto_3

    .line 272
    :cond_c
    instance-of v5, v2, Landroid/widget/ImageView;

    .line 273
    .line 274
    if-eqz v5, :cond_f

    .line 275
    .line 276
    move-object v5, v2

    .line 277
    check-cast v5, Landroid/widget/ImageView;

    .line 278
    .line 279
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_d
    sget-object v3, Lcom/maxmpz/widget/app/PseudoAlertDialog;->x:Lׅ/xf0;

    .line 284
    .line 285
    iget v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 286
    .line 287
    invoke-virtual {v3, v5}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 292
    .line 293
    if-eqz v3, :cond_10

    .line 294
    .line 295
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    check-cast v3, Landroid/graphics/drawable/Drawable;

    .line 300
    .line 301
    if-eqz v3, :cond_10

    .line 302
    .line 303
    instance-of v5, v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 304
    .line 305
    if-eqz v5, :cond_e

    .line 306
    .line 307
    move-object v5, v2

    .line 308
    check-cast v5, Lcom/maxmpz/widget/base/FastTextView;

    .line 309
    .line 310
    invoke-virtual {v5, v3, v7}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 311
    .line 312
    .line 313
    goto :goto_3

    .line 314
    :cond_e
    instance-of v5, v2, Landroid/widget/ImageView;

    .line 315
    .line 316
    if-eqz v5, :cond_f

    .line 317
    .line 318
    move-object v5, v2

    .line 319
    check-cast v5, Landroid/widget/ImageView;

    .line 320
    .line 321
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 322
    .line 323
    .line 324
    :cond_f
    :goto_3
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 325
    .line 326
    .line 327
    :cond_10
    iget v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 328
    .line 329
    if-ne v2, v4, :cond_13

    .line 330
    .line 331
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 332
    .line 333
    const-string v2, "EXTRA_CHOICE_MODE"

    .line 334
    .line 335
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    iput v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->с:I

    .line 340
    .line 341
    const-string v2, "EXTRA_HINT_ITEMS"

    .line 342
    .line 343
    const-string v3, "EXTRA_ITEMS"

    .line 344
    .line 345
    const-string v5, "EXTRA_LIST_HEIGHT"

    .line 346
    .line 347
    if-ne v1, v8, :cond_12

    .line 348
    .line 349
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 350
    .line 351
    const/4 v6, -0x1

    .line 352
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    const v5, 0x7f040041

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0, v5, v1}, Lcom/maxmpz/widget/app/AlertDialogActivity;->Х(II)Lׅ/d4;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 364
    .line 365
    const-string v10, "EXTRA_CHECKED_ITEM"

    .line 366
    .line 367
    invoke-virtual {v5, v10, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    iget-object v6, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 372
    .line 373
    invoke-virtual {v6, v3}, Landroid/content/Intent;->getCharSequenceArrayExtra(Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    iget-object v6, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 378
    .line 379
    invoke-virtual {v6, v2}, Landroid/content/Intent;->getCharSequenceArrayExtra(Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    const/4 v10, 0x0

    .line 384
    invoke-virtual {v1, v3, v2, v10, v10}, Lׅ/d4;->k0([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I)V

    .line 385
    .line 386
    .line 387
    iput-object v10, v1, Lׅ/d4;->s:[Z

    .line 388
    .line 389
    iput v5, v1, Lׅ/d4;->t:I

    .line 390
    .line 391
    new-instance v2, Lׅ/a4;

    .line 392
    .line 393
    invoke-direct {v2, v1, v5}, Lׅ/a4;-><init>(Lׅ/d4;I)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 397
    .line 398
    .line 399
    :cond_11
    const/4 v12, 0x3

    .line 400
    goto :goto_4

    .line 401
    :cond_12
    const/4 v10, 0x0

    .line 402
    if-ne v1, v15, :cond_11

    .line 403
    .line 404
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 405
    .line 406
    const/4 v6, -0x1

    .line 407
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 412
    .line 413
    invoke-virtual {v5, v3}, Landroid/content/Intent;->getCharSequenceArrayExtra(Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 418
    .line 419
    invoke-virtual {v5, v2}, Landroid/content/Intent;->getCharSequenceArrayExtra(Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 424
    .line 425
    const-string v6, "EXTRA_HINT_ICONS"

    .line 426
    .line 427
    invoke-virtual {v5, v6}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    iget-object v6, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 432
    .line 433
    const-string v12, "EXTRA_CHECKED_ITEMS"

    .line 434
    .line 435
    invoke-virtual {v6, v12}, Landroid/content/Intent;->getBooleanArrayExtra(Ljava/lang/String;)[Z

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    iget-object v12, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 440
    .line 441
    const-string v4, "EXTRA_ITEM_IDS"

    .line 442
    .line 443
    invoke-virtual {v12, v4}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    if-eqz v3, :cond_11

    .line 448
    .line 449
    move-object v12, v3

    .line 450
    move-object v3, v2

    .line 451
    move-object v2, v12

    .line 452
    move-object v12, v5

    .line 453
    move-object v5, v4

    .line 454
    move-object v4, v12

    .line 455
    const/4 v12, 0x3

    .line 456
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/widget/app/AlertDialogActivity;->x(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I[Z)V

    .line 457
    .line 458
    .line 459
    :goto_4
    move-object v4, v10

    .line 460
    const/4 v2, 0x5

    .line 461
    const/4 v3, 0x3

    .line 462
    :goto_5
    const/4 v5, 0x6

    .line 463
    const/4 v6, 0x4

    .line 464
    :goto_6
    const/4 v10, 0x2

    .line 465
    goto/16 :goto_8

    .line 466
    .line 467
    :cond_13
    const/4 v3, 0x3

    .line 468
    const/4 v10, 0x0

    .line 469
    if-ne v2, v8, :cond_14

    .line 470
    .line 471
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 472
    .line 473
    invoke-virtual {v2, v6, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    move-object v4, v10

    .line 478
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 479
    .line 480
    .line 481
    move-result-object v10

    .line 482
    const/4 v5, 0x4

    .line 483
    const/4 v14, 0x0

    .line 484
    const/4 v6, 0x2

    .line 485
    const/16 v15, 0x3e8

    .line 486
    .line 487
    move-object v13, v1

    .line 488
    move v11, v2

    .line 489
    const/4 v1, 0x2

    .line 490
    const/4 v2, 0x5

    .line 491
    const/4 v5, 0x6

    .line 492
    const/4 v6, 0x4

    .line 493
    invoke-virtual/range {v10 .. v15}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 494
    .line 495
    .line 496
    goto :goto_6

    .line 497
    :cond_14
    move-object v4, v10

    .line 498
    const/4 v2, 0x5

    .line 499
    goto :goto_5

    .line 500
    :goto_7
    if-eqz v1, :cond_15

    .line 501
    .line 502
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 503
    .line 504
    .line 505
    move-result-object v11

    .line 506
    iget-object v12, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 507
    .line 508
    invoke-virtual {v11, v1, v12, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 509
    .line 510
    .line 511
    sget-object v1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    .line 512
    .line 513
    iget v11, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 514
    .line 515
    new-instance v12, Ljava/lang/ref/WeakReference;

    .line 516
    .line 517
    iget-object v13, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 518
    .line 519
    invoke-direct {v12, v13}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v1, v11, v12}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    goto :goto_8

    .line 526
    :cond_15
    sget-object v1, Lcom/maxmpz/widget/app/PseudoAlertDialog;->y:Lׅ/xf0;

    .line 527
    .line 528
    iget v11, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 529
    .line 530
    invoke-virtual {v1, v11}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 535
    .line 536
    if-eqz v1, :cond_18

    .line 537
    .line 538
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    check-cast v1, Landroid/view/View;

    .line 543
    .line 544
    if-eqz v1, :cond_18

    .line 545
    .line 546
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 547
    .line 548
    .line 549
    move-result-object v11

    .line 550
    instance-of v12, v11, Landroid/view/ViewGroup;

    .line 551
    .line 552
    if-eqz v12, :cond_16

    .line 553
    .line 554
    check-cast v11, Landroid/view/ViewGroup;

    .line 555
    .line 556
    invoke-virtual {v11, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 557
    .line 558
    .line 559
    :cond_16
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 560
    .line 561
    .line 562
    move-result-object v11

    .line 563
    instance-of v11, v11, Lׅ/f30;

    .line 564
    .line 565
    if-eqz v11, :cond_17

    .line 566
    .line 567
    iget-object v11, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 568
    .line 569
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 570
    .line 571
    .line 572
    move-result-object v12

    .line 573
    invoke-virtual {v11, v1, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 574
    .line 575
    .line 576
    goto :goto_8

    .line 577
    :cond_17
    new-instance v11, Lׅ/f30;

    .line 578
    .line 579
    const/4 v12, -0x1

    .line 580
    invoke-direct {v11, v12, v12}, Lׅ/f30;-><init>(II)V

    .line 581
    .line 582
    .line 583
    iget v12, v11, Lׅ/f30;->C:I

    .line 584
    .line 585
    const/high16 v13, 0x6000000

    .line 586
    .line 587
    or-int/2addr v12, v13

    .line 588
    iput v12, v11, Lׅ/f30;->C:I

    .line 589
    .line 590
    iget-object v12, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 591
    .line 592
    invoke-virtual {v12, v1, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 593
    .line 594
    .line 595
    :cond_18
    :goto_8
    iget v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 596
    .line 597
    if-eq v1, v6, :cond_1a

    .line 598
    .line 599
    if-ne v1, v5, :cond_19

    .line 600
    .line 601
    goto :goto_9

    .line 602
    :cond_19
    if-eq v1, v10, :cond_1a

    .line 603
    .line 604
    if-eq v1, v3, :cond_1a

    .line 605
    .line 606
    if-eq v1, v2, :cond_1a

    .line 607
    .line 608
    const/4 v2, 0x7

    .line 609
    if-eq v1, v2, :cond_1a

    .line 610
    .line 611
    const/16 v2, 0x8

    .line 612
    .line 613
    if-ne v1, v2, :cond_1c

    .line 614
    .line 615
    :cond_1a
    :goto_9
    const v1, 0x7f0d0153

    .line 616
    .line 617
    .line 618
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 619
    .line 620
    .line 621
    move-result-object v1

    .line 622
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 623
    .line 624
    const-string v2, "EXTRA_POSITIVE_BUTTON"

    .line 625
    .line 626
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 627
    .line 628
    invoke-virtual {v5, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    const v5, 0x7f0d0234

    .line 633
    .line 634
    .line 635
    const v6, 0x7f0d0020

    .line 636
    .line 637
    .line 638
    invoke-virtual {v0, v1, v5, v6, v2}, Lcom/maxmpz/widget/app/AlertDialogActivity;->y(Lcom/maxmpz/widget/base/FastLayout;IILjava/lang/String;)Z

    .line 639
    .line 640
    .line 641
    const-string v2, "EXTRA_NEGATIVE_BUTTON"

    .line 642
    .line 643
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 644
    .line 645
    invoke-virtual {v5, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 646
    .line 647
    .line 648
    move-result-object v2

    .line 649
    const v5, 0x7f0d0233

    .line 650
    .line 651
    .line 652
    const v6, 0x7f0d0563

    .line 653
    .line 654
    .line 655
    invoke-virtual {v0, v1, v5, v6, v2}, Lcom/maxmpz/widget/app/AlertDialogActivity;->y(Lcom/maxmpz/widget/base/FastLayout;IILjava/lang/String;)Z

    .line 656
    .line 657
    .line 658
    const-string v2, "EXTRA_NEUTRAL_BUTTON"

    .line 659
    .line 660
    iget-object v5, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 661
    .line 662
    invoke-virtual {v5, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v2

    .line 666
    const v5, 0x7f0d0232

    .line 667
    .line 668
    .line 669
    const v6, 0x7f0d0562

    .line 670
    .line 671
    .line 672
    invoke-virtual {v0, v1, v5, v6, v2}, Lcom/maxmpz/widget/app/AlertDialogActivity;->y(Lcom/maxmpz/widget/base/FastLayout;IILjava/lang/String;)Z

    .line 673
    .line 674
    .line 675
    move-result v2

    .line 676
    if-nez v2, :cond_1b

    .line 677
    .line 678
    iget v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->o:I

    .line 679
    .line 680
    if-ne v2, v3, :cond_1b

    .line 681
    .line 682
    iget v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->с:I

    .line 683
    .line 684
    if-ne v2, v10, :cond_1b

    .line 685
    .line 686
    const v2, 0x7f080940

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    invoke-virtual {v0, v1, v5, v6, v2}, Lcom/maxmpz/widget/app/AlertDialogActivity;->y(Lcom/maxmpz/widget/base/FastLayout;IILjava/lang/String;)Z

    .line 694
    .line 695
    .line 696
    iput-boolean v8, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->a:Z

    .line 697
    .line 698
    :cond_1b
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    invoke-virtual {v1, v9}, Lcom/maxmpz/widget/base/DialogBehavior;->о(Z)V

    .line 703
    .line 704
    .line 705
    :cond_1c
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 706
    .line 707
    const-string v2, "EXTRA_CHECKBOX"

    .line 708
    .line 709
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getCharSequenceExtra(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 714
    .line 715
    .line 716
    move-result v2

    .line 717
    if-eqz v2, :cond_1d

    .line 718
    .line 719
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 720
    .line 721
    const-string v3, "EXTRA_CHECKBOX_HINT"

    .line 722
    .line 723
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getCharSequenceExtra(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 724
    .line 725
    .line 726
    move-result-object v2

    .line 727
    new-instance v3, Landroid/widget/CheckBox;

    .line 728
    .line 729
    const v5, 0x7f0e03eb

    .line 730
    .line 731
    .line 732
    invoke-direct {v3, v0, v4, v7, v5}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 733
    .line 734
    .line 735
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v3, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 739
    .line 740
    .line 741
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 742
    .line 743
    new-instance v6, Lׅ/f30;

    .line 744
    .line 745
    invoke-direct {v6, v0, v4, v7, v5}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v1, v3, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 749
    .line 750
    .line 751
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 752
    .line 753
    .line 754
    move-result v1

    .line 755
    if-nez v1, :cond_1d

    .line 756
    .line 757
    new-instance v1, Landroid/widget/TextView;

    .line 758
    .line 759
    const v3, 0x7f0e0014

    .line 760
    .line 761
    .line 762
    invoke-direct {v1, v0, v4, v7, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 763
    .line 764
    .line 765
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 766
    .line 767
    .line 768
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 769
    .line 770
    new-instance v5, Lׅ/f30;

    .line 771
    .line 772
    invoke-direct {v5, v0, v4, v7, v3}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 773
    .line 774
    .line 775
    invoke-virtual {v2, v1, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 776
    .line 777
    .line 778
    :cond_1d
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 779
    .line 780
    const-string v2, "EXTRA_TOAST_BUTTON_ICON"

    .line 781
    .line 782
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 783
    .line 784
    .line 785
    move-result v1

    .line 786
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 787
    .line 788
    const-string v3, "EXTRA_TOAST_BUTTON_TEXT"

    .line 789
    .line 790
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 791
    .line 792
    .line 793
    move-result-object v2

    .line 794
    if-nez v1, :cond_1e

    .line 795
    .line 796
    if-eqz v2, :cond_1f

    .line 797
    .line 798
    :cond_1e
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 799
    .line 800
    .line 801
    move-result-object v3

    .line 802
    iget-object v3, v3, Lׅ/zb;->B:Landroid/app/Activity;

    .line 803
    .line 804
    const v4, 0x7f0d03eb

    .line 805
    .line 806
    .line 807
    invoke-virtual {v3, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 808
    .line 809
    .line 810
    move-result-object v3

    .line 811
    check-cast v3, Lcom/maxmpz/widget/base/FastButton;

    .line 812
    .line 813
    invoke-virtual {v3, v1}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 814
    .line 815
    .line 816
    invoke-virtual {v3, v2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 820
    .line 821
    .line 822
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 823
    .line 824
    .line 825
    :cond_1f
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 826
    .line 827
    const-string v2, "EXTRA_PROGRESS_BUTTON_ICON"

    .line 828
    .line 829
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 830
    .line 831
    .line 832
    move-result v1

    .line 833
    iget-object v2, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 834
    .line 835
    const-string v3, "EXTRA_PROGRESS_BUTTON_TEXT"

    .line 836
    .line 837
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    if-nez v1, :cond_20

    .line 842
    .line 843
    if-eqz v2, :cond_21

    .line 844
    .line 845
    :cond_20
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 846
    .line 847
    .line 848
    move-result-object v3

    .line 849
    invoke-virtual {v3, v1, v2, v0}, Lcom/maxmpz/widget/base/DialogBehavior;->О(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 850
    .line 851
    .line 852
    :cond_21
    const v1, 0x7f0d015b

    .line 853
    .line 854
    .line 855
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 856
    .line 857
    .line 858
    move-result-object v1

    .line 859
    iput-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 860
    .line 861
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 862
    .line 863
    .line 864
    iget-object v1, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->O:Landroid/content/Intent;

    .line 865
    .line 866
    const-string v2, "EXTRA_AUTODISMISS_DELAY"

    .line 867
    .line 868
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 869
    .line 870
    .line 871
    move-result v1

    .line 872
    if-lez v1, :cond_22

    .line 873
    .line 874
    sget-object v2, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 875
    .line 876
    iget-object v3, v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->d:Lׅ/Н;

    .line 877
    .line 878
    int-to-long v4, v1

    .line 879
    invoke-virtual {v2, v3, v4, v5}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 880
    .line 881
    .line 882
    :cond_22
    :goto_a
    return-void
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->d:Lׅ/Н;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/u90;->А(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onDestroy()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onDialogCollapsed(Z)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->о:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    :cond_0
    iget p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->c:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p1, v0, :cond_2

    .line 11
    .line 12
    :cond_1
    iget-object v1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iget v5, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0d0181

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    move-object v2, p0

    .line 27
    iget-object v7, v2, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    iget v11, v2, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 30
    .line 31
    const/4 v12, 0x0

    .line 32
    const v9, 0x7f0d0181

    .line 33
    .line 34
    .line 35
    const/4 v10, 0x2

    .line 36
    move-object v8, v2

    .line 37
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onDialogGotLayout()V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemClick(Lׅ/s51;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    new-instance v6, Lׅ/o81;

    .line 6
    .line 7
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iget p1, p1, Lׅ/s51;->В:I

    .line 11
    .line 12
    iput p1, v6, Lׅ/o81;->В:I

    .line 13
    .line 14
    iget-object v1, v0, Lׅ/d4;->s:[Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    if-ltz p1, :cond_1

    .line 21
    .line 22
    array-length v0, v1

    .line 23
    if-ge p1, v0, :cond_1

    .line 24
    .line 25
    aget-boolean p1, v1, p1

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    :goto_0
    const/4 v2, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    iget v0, v0, Lׅ/d4;->t:I

    .line 32
    .line 33
    if-ne p1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    iput-boolean v2, v6, Lׅ/o81;->B:Z

    .line 37
    .line 38
    iget-object v1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    const/4 v4, 0x4

    .line 41
    iget v5, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 42
    .line 43
    const v3, 0x7f0d0181

    .line 44
    .line 45
    .line 46
    move-object v2, p0

    .line 47
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->C:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    iget v4, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->С:I

    .line 4
    .line 5
    new-instance v5, Lׅ/k81;

    .line 6
    .line 7
    invoke-direct {v5, p2, p3}, Lׅ/k81;-><init>([Ljava/lang/String;[I)V

    .line 8
    .line 9
    .line 10
    const v2, 0x7f0d0181

    .line 11
    .line 12
    .line 13
    const/16 v3, 0xd

    .line 14
    .line 15
    move-object v1, p0

    .line 16
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/maxmpz/widget/app/AlertDialogActivity;->e:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    const v0, 0x7f0d001d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of v1, v0, Landroid/widget/TextView;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final x(I[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I[Z)V
    .locals 1

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    const v0, 0x7f040025

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/app/AlertDialogActivity;->Х(II)Lׅ/d4;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p2, p3, p4, p5}, Lׅ/d4;->k0([Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[I[I)V

    .line 24
    .line 25
    .line 26
    if-eqz p6, :cond_2

    .line 27
    .line 28
    array-length p3, p6

    .line 29
    array-length p4, p2

    .line 30
    if-ne p3, p4, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    array-length p2, p2

    .line 34
    new-array p6, p2, [Z

    .line 35
    .line 36
    :goto_0
    iget-object p2, p1, Lׅ/d4;->r:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    array-length p3, p6

    .line 43
    if-lt p3, p2, :cond_3

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_3
    invoke-static {p6, p2}, Ljava/util/Arrays;->copyOf([ZI)[Z

    .line 47
    .line 48
    .line 49
    move-result-object p6

    .line 50
    :goto_1
    iput-object p6, p1, Lׅ/d4;->s:[Z

    .line 51
    .line 52
    const/4 p2, -0x1

    .line 53
    iput p2, p1, Lׅ/d4;->t:I

    .line 54
    .line 55
    return-void
.end method

.method public final y(Lcom/maxmpz/widget/base/FastLayout;IILjava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Lcom/maxmpz/widget/base/FastButton;

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    const/4 p3, 0x0

    .line 16
    if-eqz p4, :cond_1

    .line 17
    .line 18
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-lez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p2, p4}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_1
    const/16 p4, 0x8

    .line 36
    .line 37
    invoke-virtual {p2, p4}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1, p4}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return p3
.end method

.method public final Х(II)Lׅ/d4;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 12
    .line 13
    :cond_0
    new-instance v0, Lׅ/d4;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lׅ/d4;-><init>(Lcom/maxmpz/widget/app/AlertDialogActivity;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->b:Lׅ/d4;

    .line 19
    .line 20
    new-instance p1, Lׅ/f30;

    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    invoke-direct {p1, v1, p2}, Lׅ/f30;-><init>(II)V

    .line 24
    .line 25
    .line 26
    iget p2, p1, Lׅ/f30;->C:I

    .line 27
    .line 28
    const/high16 v1, 0x6000000

    .line 29
    .line 30
    or-int/2addr p2, v1

    .line 31
    iput p2, p1, Lׅ/f30;->C:I

    .line 32
    .line 33
    iget-object p2, p0, Lcom/maxmpz/widget/app/AlertDialogActivity;->О:Lcom/maxmpz/widget/base/FastLayout;

    .line 34
    .line 35
    invoke-virtual {p2, v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 36
    .line 37
    .line 38
    iput-object p0, v0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 39
    .line 40
    return-object v0
.end method
