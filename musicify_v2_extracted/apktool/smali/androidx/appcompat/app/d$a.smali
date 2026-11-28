.class public Landroidx/appcompat/app/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/appcompat/app/AlertController$b;

.field public final b:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, v0}, Landroidx/appcompat/app/d;->e(Landroid/content/Context;I)I

    move-result v0

    invoke-direct {p0, p1, v0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/appcompat/app/AlertController$b;

    new-instance v1, Landroid/view/ContextThemeWrapper;

    .line 4
    invoke-static {p1, p2}, Landroidx/appcompat/app/d;->e(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, p1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-direct {v0, v1}, Landroidx/appcompat/app/AlertController$b;-><init>(Landroid/view/ContextThemeWrapper;)V

    iput-object v0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 5
    iput p2, p0, Landroidx/appcompat/app/d$a;->b:I

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 10
    .line 11
    return-void
.end method

.method public final b(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 6
    .line 7
    return-void
.end method

.method public final c(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 6
    .line 7
    return-void
.end method

.method public create()Landroidx/appcompat/app/d;
    .locals 11

    .line 1
    new-instance v0, Landroidx/appcompat/app/d;

    .line 2
    .line 3
    iget-object v2, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 4
    .line 5
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 6
    .line 7
    iget p0, p0, Landroidx/appcompat/app/d$a;->b:I

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Landroidx/appcompat/app/d;-><init>(Landroid/view/ContextThemeWrapper;I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->e:Landroid/view/View;

    .line 13
    .line 14
    iget-object v7, v0, Landroidx/appcompat/app/d;->f:Landroidx/appcompat/app/AlertController;

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iput-object p0, v7, Landroidx/appcompat/app/AlertController;->w:Landroid/view/View;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    iput-object p0, v7, Landroidx/appcompat/app/AlertController;->d:Ljava/lang/CharSequence;

    .line 27
    .line 28
    iget-object v1, v7, Landroidx/appcompat/app/AlertController;->u:Landroid/widget/TextView;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->c:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    iput-object p0, v7, Landroidx/appcompat/app/AlertController;->s:Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    iget-object v1, v7, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {v1, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    iget-object v1, v7, Landroidx/appcompat/app/AlertController;->t:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 54
    .line 55
    if-eqz p0, :cond_3

    .line 56
    .line 57
    iput-object p0, v7, Landroidx/appcompat/app/AlertController;->e:Ljava/lang/CharSequence;

    .line 58
    .line 59
    iget-object v1, v7, Landroidx/appcompat/app/AlertController;->v:Landroid/widget/TextView;

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 67
    .line 68
    if-nez p0, :cond_4

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 72
    .line 73
    const/4 v3, -0x1

    .line 74
    invoke-virtual {v7, v3, p0, v1}, Landroidx/appcompat/app/AlertController;->c(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    :goto_1
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    .line 78
    .line 79
    if-nez p0, :cond_5

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 83
    .line 84
    const/4 v3, -0x2

    .line 85
    invoke-virtual {v7, v3, p0, v1}, Landroidx/appcompat/app/AlertController;->c(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->l:[Ljava/lang/CharSequence;

    .line 89
    .line 90
    const/4 v9, 0x1

    .line 91
    const/4 v10, 0x0

    .line 92
    if-nez p0, :cond_6

    .line 93
    .line 94
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->m:Ljava/lang/Object;

    .line 95
    .line 96
    if-eqz p0, :cond_e

    .line 97
    .line 98
    :cond_6
    iget p0, v7, Landroidx/appcompat/app/AlertController;->A:I

    .line 99
    .line 100
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$b;->b:Landroid/view/LayoutInflater;

    .line 101
    .line 102
    invoke-virtual {v1, p0, v10}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    move-object v6, p0

    .line 107
    check-cast v6, Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 108
    .line 109
    iget-boolean p0, v2, Landroidx/appcompat/app/AlertController$b;->q:Z

    .line 110
    .line 111
    iget-object v3, v2, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 112
    .line 113
    if-eqz p0, :cond_7

    .line 114
    .line 115
    new-instance v1, Landroidx/appcompat/app/a;

    .line 116
    .line 117
    iget-object v5, v2, Landroidx/appcompat/app/AlertController$b;->l:[Ljava/lang/CharSequence;

    .line 118
    .line 119
    iget v4, v7, Landroidx/appcompat/app/AlertController;->B:I

    .line 120
    .line 121
    invoke-direct/range {v1 .. v6}, Landroidx/appcompat/app/a;-><init>(Landroidx/appcompat/app/AlertController$b;Landroid/view/ContextThemeWrapper;I[Ljava/lang/CharSequence;Landroidx/appcompat/app/AlertController$RecycleListView;)V

    .line 122
    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_7
    iget-boolean p0, v2, Landroidx/appcompat/app/AlertController$b;->r:Z

    .line 126
    .line 127
    if-eqz p0, :cond_8

    .line 128
    .line 129
    iget p0, v7, Landroidx/appcompat/app/AlertController;->C:I

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_8
    iget p0, v7, Landroidx/appcompat/app/AlertController;->D:I

    .line 133
    .line 134
    :goto_3
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$b;->m:Ljava/lang/Object;

    .line 135
    .line 136
    if-eqz v1, :cond_9

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_9
    new-instance v1, Landroidx/appcompat/app/AlertController$d;

    .line 140
    .line 141
    iget-object v4, v2, Landroidx/appcompat/app/AlertController$b;->l:[Ljava/lang/CharSequence;

    .line 142
    .line 143
    const v5, 0x1020014

    .line 144
    .line 145
    .line 146
    invoke-direct {v1, v3, p0, v5, v4}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :goto_4
    iput-object v1, v7, Landroidx/appcompat/app/AlertController;->x:Landroid/widget/ListAdapter;

    .line 150
    .line 151
    iget p0, v2, Landroidx/appcompat/app/AlertController$b;->s:I

    .line 152
    .line 153
    iput p0, v7, Landroidx/appcompat/app/AlertController;->y:I

    .line 154
    .line 155
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnClickListener;

    .line 156
    .line 157
    if-eqz p0, :cond_a

    .line 158
    .line 159
    new-instance p0, Landroidx/appcompat/app/b;

    .line 160
    .line 161
    invoke-direct {p0, v2, v7}, Landroidx/appcompat/app/b;-><init>(Landroidx/appcompat/app/AlertController$b;Landroidx/appcompat/app/AlertController;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v6, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 165
    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_a
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->t:LW4/d$a;

    .line 169
    .line 170
    if-eqz p0, :cond_b

    .line 171
    .line 172
    new-instance p0, Landroidx/appcompat/app/c;

    .line 173
    .line 174
    invoke-direct {p0, v2, v6, v7}, Landroidx/appcompat/app/c;-><init>(Landroidx/appcompat/app/AlertController$b;Landroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 178
    .line 179
    .line 180
    :cond_b
    :goto_5
    iget-boolean p0, v2, Landroidx/appcompat/app/AlertController$b;->r:Z

    .line 181
    .line 182
    if-eqz p0, :cond_c

    .line 183
    .line 184
    invoke-virtual {v6, v9}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    .line 185
    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_c
    iget-boolean p0, v2, Landroidx/appcompat/app/AlertController$b;->q:Z

    .line 189
    .line 190
    if-eqz p0, :cond_d

    .line 191
    .line 192
    const/4 p0, 0x2

    .line 193
    invoke-virtual {v6, p0}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    .line 194
    .line 195
    .line 196
    :cond_d
    :goto_6
    iput-object v6, v7, Landroidx/appcompat/app/AlertController;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 197
    .line 198
    :cond_e
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->o:Landroid/view/View;

    .line 199
    .line 200
    if-eqz p0, :cond_f

    .line 201
    .line 202
    iput-object p0, v7, Landroidx/appcompat/app/AlertController;->g:Landroid/view/View;

    .line 203
    .line 204
    iput-boolean v8, v7, Landroidx/appcompat/app/AlertController;->h:Z

    .line 205
    .line 206
    :cond_f
    invoke-virtual {v0, v9}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v9}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v10}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v10}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 216
    .line 217
    .line 218
    iget-object p0, v2, Landroidx/appcompat/app/AlertController$b;->k:Landroidx/appcompat/view/menu/g;

    .line 219
    .line 220
    if-eqz p0, :cond_10

    .line 221
    .line 222
    invoke-virtual {v0, p0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 223
    .line 224
    .line 225
    :cond_10
    return-object v0
.end method

.method public final d()Landroidx/appcompat/app/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->create()Landroidx/appcompat/app/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 4
    .line 5
    return-object p0
.end method

.method public setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, Landroidx/appcompat/app/AlertController$b;->i:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iput-object p2, v0, Landroidx/appcompat/app/AlertController$b;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 12
    .line 13
    return-object p0
.end method

.method public setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iput-object p2, v0, Landroidx/appcompat/app/AlertController$b;->h:Landroid/content/DialogInterface$OnClickListener;

    .line 12
    .line 13
    return-object p0
.end method

.method public setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/d$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iput-object p1, v0, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object p0
.end method

.method public setView(Landroid/view/View;)Landroidx/appcompat/app/d$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 2
    .line 3
    iput-object p1, v0, Landroidx/appcompat/app/AlertController$b;->o:Landroid/view/View;

    .line 4
    .line 5
    return-object p0
.end method
