.class public LP6/h0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/h0$a;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Landroid/widget/EditText;

.field public c:Landroid/widget/EditText;

.field public d:Landroid/widget/EditText;

.field public e:Landroid/widget/EditText;

.field public f:Landroid/widget/LinearLayout;

.field public g:Landroid/widget/CheckBox;

.field public h:Landroid/widget/ImageButton;

.field public i:Landroid/content/Context;

.field public j:Ljava/lang/String;

.field public k:LP6/h0$a;

.field public l:Landroid/view/View$OnClickListener;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LP6/h0;->m:Z

    .line 3
    iput-object p1, p0, LP6/h0;->i:Landroid/content/Context;

    .line 4
    invoke-virtual {p0}, LP6/h0;->g()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LP6/h0;->m:Z

    .line 7
    iput-object p1, p0, LP6/h0;->i:Landroid/content/Context;

    .line 8
    iput-object p2, p0, LP6/h0;->j:Ljava/lang/String;

    .line 9
    invoke-virtual {p0}, LP6/h0;->g()V

    return-void
.end method

.method public static synthetic a(LP6/h0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/h0;->k(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP6/h0;->l(Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/h0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/h0;->m(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/h0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/h0;->j(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/h0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/h0;->i(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static h(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "^((https|http|ftp|rtsp|mms)?://)?(([0-9a-z_!~*\u2018().&=+$%-]+: )?[0-9a-z_!~*\u2018().&=+$%-]+@)?(([0-9]{1,3}\\.){3}[0-9]{1,3}|([0-9a-z_!~*\u2018()-]+\\.)*([0-9a-z][0-9a-z-]{0,61})?[0-9a-z]\\.[a-z]{2,6})(:[0-9]{1,5})?((/?)|(/[0-9a-z_!~*\u2018().;?:@&=+$,%#-]+)+/?)$"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static synthetic l(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public f()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, LP6/A;

    .line 6
    .line 7
    iget-object v1, p0, LP6/h0;->i:Landroid/content/Context;

    .line 8
    .line 9
    const v2, 0x7f140154

    .line 10
    .line 11
    .line 12
    const/16 v3, 0x60

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LP6/h0;->a:LP6/A;

    .line 18
    .line 19
    const v1, 0x7f0d00d0

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 26
    .line 27
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x7f0a030f

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/EditText;

    .line 39
    .line 40
    iput-object v1, p0, LP6/h0;->b:Landroid/widget/EditText;

    .line 41
    .line 42
    const v1, 0x7f0a0315

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Landroid/widget/EditText;

    .line 50
    .line 51
    iput-object v1, p0, LP6/h0;->c:Landroid/widget/EditText;

    .line 52
    .line 53
    const v1, 0x7f0a06a3

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/widget/EditText;

    .line 61
    .line 62
    iput-object v1, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 63
    .line 64
    const v1, 0x7f0a06a7

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/widget/EditText;

    .line 72
    .line 73
    iput-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 74
    .line 75
    const v1, 0x7f0a01cd

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Landroid/widget/LinearLayout;

    .line 83
    .line 84
    iput-object v1, p0, LP6/h0;->f:Landroid/widget/LinearLayout;

    .line 85
    .line 86
    const v1, 0x7f0a0146

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Landroid/widget/CheckBox;

    .line 94
    .line 95
    iput-object v1, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 96
    .line 97
    const v1, 0x7f0a03f5

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Landroid/widget/ImageButton;

    .line 105
    .line 106
    iput-object v0, p0, LP6/h0;->h:Landroid/widget/ImageButton;

    .line 107
    .line 108
    iget-object v0, p0, LP6/h0;->j:Ljava/lang/String;

    .line 109
    .line 110
    if-eqz v0, :cond_0

    .line 111
    .line 112
    iget-object v1, p0, LP6/h0;->a:LP6/A;

    .line 113
    .line 114
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    :cond_0
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 120
    .line 121
    const/4 v1, 0x1

    .line 122
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 126
    .line 127
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 128
    .line 129
    new-instance v1, LP6/c0;

    .line 130
    .line 131
    invoke-direct {v1, p0}, LP6/c0;-><init>(LP6/h0;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 138
    .line 139
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 140
    .line 141
    new-instance v1, LP6/d0;

    .line 142
    .line 143
    invoke-direct {v1, p0}, LP6/d0;-><init>(LP6/h0;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, LP6/h0;->f:Landroid/widget/LinearLayout;

    .line 150
    .line 151
    new-instance v1, LP6/e0;

    .line 152
    .line 153
    invoke-direct {v1, p0}, LP6/e0;-><init>(LP6/h0;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 160
    .line 161
    new-instance v1, LP6/f0;

    .line 162
    .line 163
    invoke-direct {v1}, LP6/f0;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    iget-object v1, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 174
    .line 175
    const v2, 0x7f0804c4

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, LP6/h0;->h:Landroid/widget/ImageButton;

    .line 182
    .line 183
    new-instance v1, LP6/g0;

    .line 184
    .line 185
    invoke-direct {v1, p0}, LP6/g0;-><init>(LP6/h0;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 189
    .line 190
    .line 191
    :cond_1
    iget-object v0, p0, LP6/h0;->b:Landroid/widget/EditText;

    .line 192
    .line 193
    const-string v1, ""

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 209
    .line 210
    const/4 v1, 0x0

    .line 211
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 212
    .line 213
    .line 214
    iget-boolean v0, p0, LP6/h0;->m:Z

    .line 215
    .line 216
    invoke-virtual {p0, v0}, LP6/h0;->u(Z)V

    .line 217
    .line 218
    .line 219
    return-void
.end method

.method public final synthetic i(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/h0;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic j(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/h0;->n()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic k(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/h0;->o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic m(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, LP6/h0;->m:Z

    .line 2
    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput-boolean p1, p0, LP6/h0;->m:Z

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LP6/h0;->t(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final n()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/h0;->k:LP6/h0$a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, LP6/h0$a;->onCancel()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 24
    .line 25
    const-string v1, ""

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 8
    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final p()V
    .locals 7

    .line 1
    iget-object v0, p0, LP6/h0;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v0, p0, LP6/h0;->c:Landroid/widget/EditText;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    iget-object v0, p0, LP6/h0;->i:Landroid/content/Context;

    .line 64
    .line 65
    const v1, 0x7f1305f6

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    iget-object v0, p0, LP6/h0;->i:Landroid/content/Context;

    .line 83
    .line 84
    const v1, 0x7f1305f8

    .line 85
    .line 86
    .line 87
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const-string v3, "http://"

    .line 100
    .line 101
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_2

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v6, "https://"

    .line 112
    .line 113
    invoke-virtual {v1, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_2

    .line 118
    .line 119
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    :cond_2
    move-object v3, v0

    .line 135
    iget-object v1, p0, LP6/h0;->k:LP6/h0$a;

    .line 136
    .line 137
    if-eqz v1, :cond_3

    .line 138
    .line 139
    iget-object v0, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    invoke-interface/range {v1 .. v6}, LP6/h0$a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 146
    .line 147
    .line 148
    :cond_3
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 149
    .line 150
    if-eqz v0, :cond_4

    .line 151
    .line 152
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_4

    .line 157
    .line 158
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 159
    .line 160
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 161
    .line 162
    .line 163
    :cond_4
    return-void
.end method

.method public q(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 24
    .line 25
    invoke-virtual {p1}, LP6/A;->show()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLP6/h0$a;)V
    .locals 0

    .line 1
    iput-object p6, p0, LP6/h0;->k:LP6/h0$a;

    .line 2
    .line 3
    iget-object p6, p0, LP6/h0;->a:LP6/A;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    iget-object p6, p0, LP6/h0;->b:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {p6, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LP6/h0;->c:Landroid/widget/EditText;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 18
    .line 19
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 23
    .line 24
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 28
    .line 29
    invoke-virtual {p1, p5}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 41
    .line 42
    invoke-virtual {p1}, LP6/A;->show()V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/h0;->a:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP6/h0;->d:Landroid/widget/EditText;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LP6/h0;->g:Landroid/widget/CheckBox;

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, LP6/h0;->a:LP6/A;

    .line 29
    .line 30
    invoke-virtual {p1}, LP6/A;->show()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public t(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 10
    .line 11
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 20
    .line 21
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/widget/TextView;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-le v0, v1, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/widget/TextView;->length()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :cond_1
    iget-object v1, p0, LP6/h0;->e:Landroid/widget/EditText;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setSelection(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, LP6/h0;->u(Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final u(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LP6/h0;->h:Landroid/widget/ImageButton;

    .line 8
    .line 9
    const v1, 0x7f080307

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, LP6/h0;->h:Landroid/widget/ImageButton;

    .line 21
    .line 22
    const v1, 0x7f080306

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method
