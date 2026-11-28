.class public LP6/V1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/V1$g;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Lcom/kyleduo/switchbutton/SwitchButton;

.field public j:Landroid/widget/SeekBar;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/TextView;

.field public final m:I

.field public final n:I

.field public o:Landroid/widget/EditText;

.field public p:Z

.field public q:LE5/r$c;

.field public r:D

.field public s:I

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:Z

.field public y:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x78

    .line 5
    .line 6
    iput v0, p0, LP6/V1;->m:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, LP6/V1;->n:I

    .line 10
    .line 11
    iput-boolean v0, p0, LP6/V1;->p:Z

    .line 12
    .line 13
    iput v0, p0, LP6/V1;->s:I

    .line 14
    .line 15
    iput v0, p0, LP6/V1;->t:I

    .line 16
    .line 17
    const/4 v1, -0x1

    .line 18
    iput v1, p0, LP6/V1;->u:I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput v1, p0, LP6/V1;->v:I

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    iput v1, p0, LP6/V1;->w:I

    .line 25
    .line 26
    iput-boolean v0, p0, LP6/V1;->x:Z

    .line 27
    .line 28
    new-instance v0, Landroid/os/Handler;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LP6/V1;->y:Landroid/os/Handler;

    .line 34
    .line 35
    iput-object p1, p0, LP6/V1;->a:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p0}, LP6/V1;->o()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static synthetic a(LP6/V1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V1;->s()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/V1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V1;->t()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/V1;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V1;->u(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/V1;)Lcom/kyleduo/switchbutton/SwitchButton;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LP6/V1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/V1;->p:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LP6/V1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LP6/V1;->p:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic h(LP6/V1;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V1;->y(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LP6/V1;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V1;->v(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LP6/V1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V1;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, LP6/V1$f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/V1$f;-><init>(LP6/V1;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final k()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/V1;->y:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LP6/U1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/U1;-><init>(LP6/V1;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v2, 0x3c

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final l()I
    .locals 2

    .line 1
    iget-object v0, p0, LP6/V1;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "green"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const v0, 0x7f0600d3

    .line 16
    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    const-string v1, "custom"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    return v0

    .line 36
    :cond_1
    const v0, 0x7f060393

    .line 37
    .line 38
    .line 39
    return v0
.end method

.method public m()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V1;->b:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a0899

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LP6/V1;->f:Landroid/widget/TextView;

    .line 11
    .line 12
    iget-object v1, p0, LP6/V1;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const v2, 0x7f1306d8

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a0788

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/SeekBar;

    .line 36
    .line 37
    iput-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 38
    .line 39
    new-instance v1, LP6/V1$g;

    .line 40
    .line 41
    invoke-direct {v1, p0}, LP6/V1$g;-><init>(LP6/V1;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 55
    .line 56
    .line 57
    const v0, 0x7f0a096c

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v0, p0, LP6/V1;->g:Landroid/widget/TextView;

    .line 67
    .line 68
    const v0, 0x7f0a041d

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v0, p0, LP6/V1;->h:Landroid/widget/TextView;

    .line 78
    .line 79
    const v0, 0x7f0a0893

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 87
    .line 88
    iput-object v0, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 95
    .line 96
    const v3, 0x7f0804dc

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->o0(Lcom/kyleduo/switchbutton/SwitchButton;I)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget-object v1, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 107
    .line 108
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 112
    .line 113
    invoke-static {}, LE5/r;->o()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 118
    .line 119
    .line 120
    const v0, 0x7f0a01d2

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iput-object v0, p0, LP6/V1;->d:Landroid/view/View;

    .line 128
    .line 129
    const v0, 0x7f0a0406

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Landroid/widget/ImageView;

    .line 137
    .line 138
    iput-object v0, p0, LP6/V1;->e:Landroid/widget/ImageView;

    .line 139
    .line 140
    const v0, 0x7f0a0118

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Landroid/widget/TextView;

    .line 148
    .line 149
    iput-object v0, p0, LP6/V1;->k:Landroid/widget/TextView;

    .line 150
    .line 151
    const v0, 0x7f0a011d

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Landroid/widget/TextView;

    .line 159
    .line 160
    iput-object v0, p0, LP6/V1;->l:Landroid/widget/TextView;

    .line 161
    .line 162
    const v0, 0x7f0a0316

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Landroid/widget/EditText;

    .line 170
    .line 171
    iput-object v0, p0, LP6/V1;->o:Landroid/widget/EditText;

    .line 172
    .line 173
    invoke-virtual {p0}, LP6/V1;->q()V

    .line 174
    .line 175
    .line 176
    const v0, 0x7f0a016d

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Landroid/widget/CheckBox;

    .line 184
    .line 185
    const v1, 0x7f0a0173

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Landroid/widget/LinearLayout;

    .line 193
    .line 194
    invoke-static {}, LE5/r;->n()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    iput-boolean v1, p0, LP6/V1;->p:Z

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 201
    .line 202
    .line 203
    iget-boolean v1, p0, LP6/V1;->p:Z

    .line 204
    .line 205
    if-eqz v1, :cond_0

    .line 206
    .line 207
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const v2, 0x7f0802f7

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 215
    .line 216
    .line 217
    goto :goto_0

    .line 218
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    const v2, 0x7f0802f6

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 226
    .line 227
    .line 228
    :goto_0
    iget-object v1, p0, LP6/V1;->q:LE5/r$c;

    .line 229
    .line 230
    if-nez v1, :cond_1

    .line 231
    .line 232
    new-instance v1, LP6/V1$b;

    .line 233
    .line 234
    invoke-direct {v1, p0}, LP6/V1$b;-><init>(LP6/V1;)V

    .line 235
    .line 236
    .line 237
    iput-object v1, p0, LP6/V1;->q:LE5/r$c;

    .line 238
    .line 239
    :cond_1
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    iget-object v2, p0, LP6/V1;->q:LE5/r$c;

    .line 244
    .line 245
    invoke-virtual {v1, v2}, LE5/r;->f(LE5/r$c;)V

    .line 246
    .line 247
    .line 248
    new-instance v1, LP6/V1$c;

    .line 249
    .line 250
    invoke-direct {v1, p0, v0}, LP6/V1$c;-><init>(LP6/V1;Landroid/widget/CheckBox;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 254
    .line 255
    .line 256
    new-instance p1, LP6/V1$d;

    .line 257
    .line 258
    invoke-direct {p1, p0, v0}, LP6/V1$d;-><init>(LP6/V1;Landroid/widget/CheckBox;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 262
    .line 263
    .line 264
    iget-object p1, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 265
    .line 266
    new-instance v0, LP6/V1$e;

    .line 267
    .line 268
    invoke-direct {v0, p0}, LP6/V1$e;-><init>(LP6/V1;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 272
    .line 273
    .line 274
    return-void
.end method

.method public final o()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/V1;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LP6/V1;->b:LP6/A;

    .line 14
    .line 15
    new-instance v1, LP6/S1;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LP6/S1;-><init>(LP6/V1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/V1;->b:LP6/A;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LP6/V1;->b:LP6/A;

    .line 30
    .line 31
    const v1, 0x7f0d00f7

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LP6/V1;->b:LP6/A;

    .line 38
    .line 39
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LP6/V1;->c:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, LP6/V1;->n(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LP6/V1;->w()V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LP6/V1;->a:Landroid/content/Context;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    iget-object v0, p0, LP6/V1;->a:Landroid/content/Context;

    .line 60
    .line 61
    iget-object v1, p0, LP6/V1;->b:LP6/A;

    .line 62
    .line 63
    iget-object v2, p0, LP6/V1;->c:Landroid/view/View;

    .line 64
    .line 65
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/Util;->initDialogShowSize(Landroid/content/Context;Landroid/app/Dialog;Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object v0, p0, LP6/V1;->b:LP6/A;

    .line 69
    .line 70
    new-instance v1, LP6/V1$a;

    .line 71
    .line 72
    invoke-direct {v1, p0}, LP6/V1$a;-><init>(LP6/V1;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final p()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LP6/V1;->d(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP6/V1;->k:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LP6/V1;->d(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/V1;->l:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LP6/V1;->d(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final q()V
    .locals 5

    .line 1
    iget-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 2
    .line 3
    const/16 v1, 0x78

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LE5/r;->m()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, LP6/V1;->y:Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v2, LP6/T1;

    .line 15
    .line 16
    invoke-direct {v2, p0, v0}, LP6/T1;-><init>(LP6/V1;I)V

    .line 17
    .line 18
    .line 19
    const-wide/16 v3, 0x64

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LP6/V1;->i:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    invoke-virtual {v1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final r(Ljava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1

    .line 6
    :catch_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public final synthetic s()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, LP6/V1;->x(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic t()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/V1;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic u(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/V1;->x(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final v(I)V
    .locals 5

    .line 1
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    const/16 v1, 0x5a

    .line 8
    .line 9
    if-ge p1, v1, :cond_0

    .line 10
    .line 11
    iget-wide v1, p0, LP6/V1;->r:D

    .line 12
    .line 13
    int-to-double v3, p1

    .line 14
    mul-double v1, v1, v3

    .line 15
    .line 16
    double-to-int p1, v1

    .line 17
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 18
    .line 19
    iget p1, p0, LP6/V1;->u:I

    .line 20
    .line 21
    iget v1, p0, LP6/V1;->v:I

    .line 22
    .line 23
    if-eq p1, v1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v1, p0, LP6/V1;->e:Landroid/widget/ImageView;

    .line 30
    .line 31
    const v2, 0x7f080496

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    iget p1, p0, LP6/V1;->v:I

    .line 38
    .line 39
    iput p1, p0, LP6/V1;->u:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-wide v1, p0, LP6/V1;->r:D

    .line 43
    .line 44
    int-to-double v3, p1

    .line 45
    mul-double v1, v1, v3

    .line 46
    .line 47
    double-to-int p1, v1

    .line 48
    iget v1, p0, LP6/V1;->t:I

    .line 49
    .line 50
    sub-int/2addr p1, v1

    .line 51
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 52
    .line 53
    iget p1, p0, LP6/V1;->u:I

    .line 54
    .line 55
    iget v1, p0, LP6/V1;->w:I

    .line 56
    .line 57
    if-eq p1, v1, :cond_1

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object v1, p0, LP6/V1;->e:Landroid/widget/ImageView;

    .line 64
    .line 65
    const v2, 0x7f080497

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    iget p1, p0, LP6/V1;->w:I

    .line 72
    .line 73
    iput p1, p0, LP6/V1;->u:I

    .line 74
    .line 75
    :cond_1
    :goto_0
    iget-object p1, p0, LP6/V1;->d:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final w()V
    .locals 4

    .line 1
    iget v0, p0, LP6/V1;->s:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, LP6/V1;->s:I

    .line 13
    .line 14
    iget-object v0, p0, LP6/V1;->d:Landroid/view/View;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, LP6/V1;->t:I

    .line 21
    .line 22
    iget v0, p0, LP6/V1;->s:I

    .line 23
    .line 24
    iget-object v1, p0, LP6/V1;->a:Landroid/content/Context;

    .line 25
    .line 26
    const/high16 v2, 0x41f00000    # 30.0f

    .line 27
    .line 28
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    sub-int/2addr v0, v1

    .line 33
    int-to-double v0, v0

    .line 34
    const-wide/high16 v2, 0x405e000000000000L    # 120.0

    .line 35
    .line 36
    div-double/2addr v0, v2

    .line 37
    iput-wide v0, p0, LP6/V1;->r:D

    .line 38
    .line 39
    return-void
.end method

.method public final x(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/V1;->w()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LP6/V1;->j:Landroid/widget/SeekBar;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, LP6/V1;->y(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LP6/V1;->v(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final y(I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, ""

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, LP6/V1;->g:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/V1;->g:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
