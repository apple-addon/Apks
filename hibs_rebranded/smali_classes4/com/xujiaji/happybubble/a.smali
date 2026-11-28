.class public Lcom/xujiaji/happybubble/a;
.super Landroid/app/Dialog;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/xujiaji/happybubble/a$e;
    }
.end annotation


# instance fields
.field public a:Lcom/xujiaji/happybubble/BubbleLayout;

.field public b:I

.field public c:I

.field public d:I

.field public e:Landroid/view/View;

.field public f:Landroid/view/View;

.field public g:Z

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:Lcom/xujiaji/happybubble/a$e;

.field public m:Z

.field public n:Lt9/a;

.field public o:Z

.field public p:Z

.field public q:[I

.field public r:Landroid/app/Activity;

.field public s:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    sget v0, Lcom/xujiaji/happybubble/R$style;->bubble_dialog:I

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->b:Lcom/xujiaji/happybubble/a$e;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/xujiaji/happybubble/a;->m:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/xujiaji/happybubble/a;->o:Z

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    new-array v1, v1, [I

    .line 17
    .line 18
    iput-object v1, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {p0, v1}, Lcom/xujiaji/happybubble/a;->setCancelable(Z)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Landroid/app/Activity;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->r:Landroid/app/Activity;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    aget v0, v1, v0

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Lt9/c;->c(Landroid/content/Context;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    new-instance v3, Lcom/xujiaji/happybubble/a$a;

    .line 66
    .line 67
    invoke-direct {v3, p0, p1, v0, v1}, Lcom/xujiaji/happybubble/a$a;-><init>(Lcom/xujiaji/happybubble/a;Landroid/view/WindowManager$LayoutParams;II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public static synthetic a(Lcom/xujiaji/happybubble/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/xujiaji/happybubble/a;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/xujiaji/happybubble/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lcom/xujiaji/happybubble/a;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/xujiaji/happybubble/a;->r:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/xujiaji/happybubble/a;)Lcom/xujiaji/happybubble/BubbleLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/xujiaji/happybubble/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/xujiaji/happybubble/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/xujiaji/happybubble/a;->p:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public dismiss()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/xujiaji/happybubble/a;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lt9/c;->d(Landroid/app/Dialog;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/xujiaji/happybubble/a;->s:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-super {p0}, Landroid/app/Dialog;->dismiss()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public g(Landroid/view/View;)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(",
            "Landroid/view/View;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->e:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lt9/a;)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(",
            "Lt9/a;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->n:Lt9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Z)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(Z)TT;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/xujiaji/happybubble/a;->m:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public j(Z)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(Z)TT;"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    const/16 v1, 0x33

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget v2, p0, Lcom/xujiaji/happybubble/a;->b:I

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 27
    .line 28
    :cond_2
    iget v2, p0, Lcom/xujiaji/happybubble/a;->c:I

    .line 29
    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 33
    .line 34
    :cond_3
    iget v2, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 35
    .line 36
    if-eqz v2, :cond_6

    .line 37
    .line 38
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 47
    .line 48
    sget-object v4, Lcom/xujiaji/happybubble/a$e;->b:Lcom/xujiaji/happybubble/a$e;

    .line 49
    .line 50
    if-eq v3, v4, :cond_5

    .line 51
    .line 52
    sget-object v4, Lcom/xujiaji/happybubble/a$e;->d:Lcom/xujiaji/happybubble/a$e;

    .line 53
    .line 54
    if-ne v3, v4, :cond_4

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_4
    iget v3, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 58
    .line 59
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 60
    .line 61
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_5
    :goto_0
    iget v3, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 65
    .line 66
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 67
    .line 68
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 69
    .line 70
    :goto_1
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 71
    .line 72
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    .line 74
    .line 75
    :cond_6
    sget-object v2, Lcom/xujiaji/happybubble/a$d;->b:[I

    .line 76
    .line 77
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    aget v2, v2, v3

    .line 84
    .line 85
    const/4 v3, -0x1

    .line 86
    const/4 v4, 0x1

    .line 87
    const/4 v5, 0x0

    .line 88
    const/4 v6, 0x2

    .line 89
    if-eq v2, v4, :cond_10

    .line 90
    .line 91
    if-eq v2, v6, :cond_7

    .line 92
    .line 93
    const/4 v7, 0x3

    .line 94
    if-eq v2, v7, :cond_10

    .line 95
    .line 96
    const/4 v7, 0x4

    .line 97
    if-eq v2, v7, :cond_7

    .line 98
    .line 99
    goto/16 :goto_8

    .line 100
    .line 101
    :cond_7
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 102
    .line 103
    aget v2, v2, v5

    .line 104
    .line 105
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 106
    .line 107
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    div-int/2addr v7, v6

    .line 112
    add-int/2addr v2, v7

    .line 113
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 114
    .line 115
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    div-int/2addr v7, v6

    .line 120
    sub-int/2addr v2, v7

    .line 121
    iget v7, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 122
    .line 123
    add-int/2addr v2, v7

    .line 124
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 125
    .line 126
    iget v7, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 127
    .line 128
    if-eqz v7, :cond_8

    .line 129
    .line 130
    iget v8, p0, Lcom/xujiaji/happybubble/a;->b:I

    .line 131
    .line 132
    if-ne v8, v3, :cond_8

    .line 133
    .line 134
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 135
    .line 136
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 137
    .line 138
    aget v3, v3, v5

    .line 139
    .line 140
    sub-int/2addr v3, v7

    .line 141
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 142
    .line 143
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    div-int/2addr v7, v6

    .line 148
    add-int/2addr v3, v7

    .line 149
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 150
    .line 151
    invoke-virtual {v7}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    div-int/2addr v7, v6

    .line 156
    sub-int/2addr v3, v7

    .line 157
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_2

    .line 161
    .line 162
    :cond_8
    if-gtz v2, :cond_9

    .line 163
    .line 164
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 165
    .line 166
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 167
    .line 168
    aget v3, v3, v5

    .line 169
    .line 170
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 171
    .line 172
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    div-int/2addr v7, v6

    .line 177
    add-int/2addr v3, v7

    .line 178
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 179
    .line 180
    invoke-virtual {v7}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    div-int/2addr v7, v6

    .line 185
    sub-int/2addr v3, v7

    .line 186
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_9
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 191
    .line 192
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    add-int/2addr v2, v3

    .line 197
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-static {v3}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    aget v3, v3, v5

    .line 206
    .line 207
    if-le v2, v3, :cond_a

    .line 208
    .line 209
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 210
    .line 211
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 212
    .line 213
    aget v3, v3, v5

    .line 214
    .line 215
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    invoke-static {v7}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    aget v7, v7, v5

    .line 224
    .line 225
    iget-object v8, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 226
    .line 227
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    sub-int/2addr v7, v8

    .line 232
    sub-int/2addr v3, v7

    .line 233
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 234
    .line 235
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 236
    .line 237
    .line 238
    move-result v7

    .line 239
    div-int/2addr v7, v6

    .line 240
    add-int/2addr v3, v7

    .line 241
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 242
    .line 243
    invoke-virtual {v7}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 244
    .line 245
    .line 246
    move-result v7

    .line 247
    div-int/2addr v7, v6

    .line 248
    sub-int/2addr v3, v7

    .line 249
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_a
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 254
    .line 255
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 256
    .line 257
    aget v3, v3, v5

    .line 258
    .line 259
    iget v7, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 260
    .line 261
    sub-int/2addr v3, v7

    .line 262
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 263
    .line 264
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 265
    .line 266
    .line 267
    move-result v7

    .line 268
    div-int/2addr v7, v6

    .line 269
    add-int/2addr v3, v7

    .line 270
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 271
    .line 272
    invoke-virtual {v7}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 273
    .line 274
    .line 275
    move-result v7

    .line 276
    div-int/2addr v7, v6

    .line 277
    sub-int/2addr v3, v7

    .line 278
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 279
    .line 280
    .line 281
    :goto_2
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 282
    .line 283
    sget-object v3, Lcom/xujiaji/happybubble/a$e;->d:Lcom/xujiaji/happybubble/a$e;

    .line 284
    .line 285
    if-ne v2, v3, :cond_d

    .line 286
    .line 287
    iget v2, p0, Lcom/xujiaji/happybubble/a;->j:I

    .line 288
    .line 289
    if-eqz v2, :cond_b

    .line 290
    .line 291
    iput v2, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 292
    .line 293
    :cond_b
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 294
    .line 295
    aget v2, v2, v4

    .line 296
    .line 297
    iget-boolean v3, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 298
    .line 299
    if-eqz v3, :cond_c

    .line 300
    .line 301
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 302
    .line 303
    .line 304
    move-result-object v3

    .line 305
    invoke-static {v3}, Lt9/c;->c(Landroid/content/Context;)I

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    :cond_c
    sub-int/2addr v2, v5

    .line 310
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 311
    .line 312
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    add-int/2addr v2, v3

    .line 317
    iget v3, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 318
    .line 319
    add-int/2addr v2, v3

    .line 320
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 321
    .line 322
    goto/16 :goto_8

    .line 323
    .line 324
    :cond_d
    iget v2, p0, Lcom/xujiaji/happybubble/a;->j:I

    .line 325
    .line 326
    if-eqz v2, :cond_e

    .line 327
    .line 328
    neg-int v2, v2

    .line 329
    iput v2, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 330
    .line 331
    :cond_e
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 332
    .line 333
    aget v2, v2, v4

    .line 334
    .line 335
    iget-boolean v3, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 336
    .line 337
    if-eqz v3, :cond_f

    .line 338
    .line 339
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-static {v3}, Lt9/c;->c(Landroid/content/Context;)I

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    :cond_f
    sub-int/2addr v2, v5

    .line 348
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 349
    .line 350
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 351
    .line 352
    .line 353
    move-result v3

    .line 354
    sub-int/2addr v2, v3

    .line 355
    iget v3, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 356
    .line 357
    add-int/2addr v2, v3

    .line 358
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 359
    .line 360
    goto/16 :goto_8

    .line 361
    .line 362
    :cond_10
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 363
    .line 364
    aget v2, v2, v4

    .line 365
    .line 366
    iget-boolean v7, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 367
    .line 368
    if-eqz v7, :cond_11

    .line 369
    .line 370
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 371
    .line 372
    .line 373
    move-result-object v7

    .line 374
    invoke-static {v7}, Lt9/c;->c(Landroid/content/Context;)I

    .line 375
    .line 376
    .line 377
    move-result v7

    .line 378
    goto :goto_3

    .line 379
    :cond_11
    const/4 v7, 0x0

    .line 380
    :goto_3
    sub-int/2addr v2, v7

    .line 381
    iget v7, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 382
    .line 383
    add-int/2addr v2, v7

    .line 384
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 385
    .line 386
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 387
    .line 388
    .line 389
    move-result v7

    .line 390
    div-int/2addr v7, v6

    .line 391
    add-int/2addr v2, v7

    .line 392
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 393
    .line 394
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 395
    .line 396
    .line 397
    move-result v7

    .line 398
    div-int/2addr v7, v6

    .line 399
    sub-int/2addr v2, v7

    .line 400
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 401
    .line 402
    iget v7, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 403
    .line 404
    if-eqz v7, :cond_13

    .line 405
    .line 406
    iget v8, p0, Lcom/xujiaji/happybubble/a;->c:I

    .line 407
    .line 408
    if-ne v8, v3, :cond_13

    .line 409
    .line 410
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 411
    .line 412
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 413
    .line 414
    aget v3, v3, v4

    .line 415
    .line 416
    sub-int/2addr v3, v7

    .line 417
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 418
    .line 419
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    div-int/2addr v4, v6

    .line 424
    add-int/2addr v3, v4

    .line 425
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 426
    .line 427
    invoke-virtual {v4}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    div-int/2addr v4, v6

    .line 432
    sub-int/2addr v3, v4

    .line 433
    iget-boolean v4, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 434
    .line 435
    if-eqz v4, :cond_12

    .line 436
    .line 437
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    invoke-static {v4}, Lt9/c;->c(Landroid/content/Context;)I

    .line 442
    .line 443
    .line 444
    move-result v4

    .line 445
    goto :goto_4

    .line 446
    :cond_12
    const/4 v4, 0x0

    .line 447
    :goto_4
    sub-int/2addr v3, v4

    .line 448
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 449
    .line 450
    .line 451
    goto/16 :goto_7

    .line 452
    .line 453
    :cond_13
    if-gtz v2, :cond_15

    .line 454
    .line 455
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 456
    .line 457
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 458
    .line 459
    aget v3, v3, v4

    .line 460
    .line 461
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 462
    .line 463
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 464
    .line 465
    .line 466
    move-result v4

    .line 467
    div-int/2addr v4, v6

    .line 468
    add-int/2addr v3, v4

    .line 469
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 470
    .line 471
    invoke-virtual {v4}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 472
    .line 473
    .line 474
    move-result v4

    .line 475
    div-int/2addr v4, v6

    .line 476
    sub-int/2addr v3, v4

    .line 477
    iget-boolean v4, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 478
    .line 479
    if-eqz v4, :cond_14

    .line 480
    .line 481
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    invoke-static {v4}, Lt9/c;->c(Landroid/content/Context;)I

    .line 486
    .line 487
    .line 488
    move-result v4

    .line 489
    goto :goto_5

    .line 490
    :cond_14
    const/4 v4, 0x0

    .line 491
    :goto_5
    sub-int/2addr v3, v4

    .line 492
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 493
    .line 494
    .line 495
    goto :goto_7

    .line 496
    :cond_15
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 497
    .line 498
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 499
    .line 500
    .line 501
    move-result v3

    .line 502
    add-int/2addr v2, v3

    .line 503
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    invoke-static {v3}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    aget v3, v3, v4

    .line 512
    .line 513
    if-le v2, v3, :cond_16

    .line 514
    .line 515
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 516
    .line 517
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 518
    .line 519
    aget v3, v3, v4

    .line 520
    .line 521
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 522
    .line 523
    .line 524
    move-result-object v7

    .line 525
    invoke-static {v7}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 526
    .line 527
    .line 528
    move-result-object v7

    .line 529
    aget v4, v7, v4

    .line 530
    .line 531
    iget-object v7, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 532
    .line 533
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 534
    .line 535
    .line 536
    move-result v7

    .line 537
    sub-int/2addr v4, v7

    .line 538
    sub-int/2addr v3, v4

    .line 539
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 540
    .line 541
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 542
    .line 543
    .line 544
    move-result v4

    .line 545
    div-int/2addr v4, v6

    .line 546
    add-int/2addr v3, v4

    .line 547
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 548
    .line 549
    invoke-virtual {v4}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 550
    .line 551
    .line 552
    move-result v4

    .line 553
    div-int/2addr v4, v6

    .line 554
    sub-int/2addr v3, v4

    .line 555
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 556
    .line 557
    .line 558
    goto :goto_7

    .line 559
    :cond_16
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 560
    .line 561
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 562
    .line 563
    aget v3, v3, v4

    .line 564
    .line 565
    iget v4, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 566
    .line 567
    sub-int/2addr v3, v4

    .line 568
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 569
    .line 570
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 571
    .line 572
    .line 573
    move-result v4

    .line 574
    div-int/2addr v4, v6

    .line 575
    add-int/2addr v3, v4

    .line 576
    iget-object v4, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 577
    .line 578
    invoke-virtual {v4}, Lcom/xujiaji/happybubble/BubbleLayout;->getLookWidth()I

    .line 579
    .line 580
    .line 581
    move-result v4

    .line 582
    div-int/2addr v4, v6

    .line 583
    sub-int/2addr v3, v4

    .line 584
    iget-boolean v4, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 585
    .line 586
    if-eqz v4, :cond_17

    .line 587
    .line 588
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 589
    .line 590
    .line 591
    move-result-object v4

    .line 592
    invoke-static {v4}, Lt9/c;->c(Landroid/content/Context;)I

    .line 593
    .line 594
    .line 595
    move-result v4

    .line 596
    goto :goto_6

    .line 597
    :cond_17
    const/4 v4, 0x0

    .line 598
    :goto_6
    sub-int/2addr v3, v4

    .line 599
    invoke-virtual {v2, v3}, Lcom/xujiaji/happybubble/BubbleLayout;->setLookPosition(I)V

    .line 600
    .line 601
    .line 602
    :goto_7
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 603
    .line 604
    sget-object v3, Lcom/xujiaji/happybubble/a$e;->c:Lcom/xujiaji/happybubble/a$e;

    .line 605
    .line 606
    if-ne v2, v3, :cond_19

    .line 607
    .line 608
    iget v2, p0, Lcom/xujiaji/happybubble/a;->j:I

    .line 609
    .line 610
    if-eqz v2, :cond_18

    .line 611
    .line 612
    iput v2, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 613
    .line 614
    :cond_18
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 615
    .line 616
    aget v2, v2, v5

    .line 617
    .line 618
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 619
    .line 620
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 621
    .line 622
    .line 623
    move-result v3

    .line 624
    add-int/2addr v2, v3

    .line 625
    iget v3, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 626
    .line 627
    add-int/2addr v2, v3

    .line 628
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 629
    .line 630
    goto :goto_8

    .line 631
    :cond_19
    iget v2, p0, Lcom/xujiaji/happybubble/a;->j:I

    .line 632
    .line 633
    if-eqz v2, :cond_1a

    .line 634
    .line 635
    neg-int v2, v2

    .line 636
    iput v2, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 637
    .line 638
    :cond_1a
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 639
    .line 640
    aget v2, v2, v5

    .line 641
    .line 642
    iget-object v3, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 643
    .line 644
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 645
    .line 646
    .line 647
    move-result v3

    .line 648
    sub-int/2addr v2, v3

    .line 649
    iget v3, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 650
    .line 651
    add-int/2addr v2, v3

    .line 652
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 653
    .line 654
    :goto_8
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 655
    .line 656
    invoke-virtual {v2}, Lcom/xujiaji/happybubble/BubbleLayout;->invalidate()V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 660
    .line 661
    .line 662
    return-void
.end method

.method public final l()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/xujiaji/happybubble/a;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->n:Lt9/a;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    :cond_1
    return-void

    .line 14
    :cond_2
    const/4 v0, 0x4

    .line 15
    new-array v1, v0, [I

    .line 16
    .line 17
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aget v4, v2, v3

    .line 21
    .line 22
    aput v4, v1, v3

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    aget v2, v2, v4

    .line 26
    .line 27
    aput v2, v1, v4

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    aget v2, v2, v3

    .line 38
    .line 39
    iget-object v5, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 40
    .line 41
    aget v5, v5, v3

    .line 42
    .line 43
    sub-int/2addr v2, v5

    .line 44
    iget-object v5, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    sub-int/2addr v2, v5

    .line 51
    const/4 v5, 0x2

    .line 52
    aput v2, v1, v5

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2}, Lt9/c;->b(Landroid/content/Context;)[I

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    aget v2, v2, v4

    .line 63
    .line 64
    iget-object v6, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 65
    .line 66
    aget v6, v6, v4

    .line 67
    .line 68
    sub-int/2addr v2, v6

    .line 69
    iget-object v6, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 70
    .line 71
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    sub-int/2addr v2, v6

    .line 76
    iget-boolean v6, p0, Lcom/xujiaji/happybubble/a;->g:Z

    .line 77
    .line 78
    if-eqz v6, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-static {v6}, Lt9/c;->c(Landroid/content/Context;)I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    const/4 v6, 0x0

    .line 90
    :goto_0
    sub-int/2addr v2, v6

    .line 91
    const/4 v6, 0x3

    .line 92
    aput v2, v1, v6

    .line 93
    .line 94
    iget-object v2, p0, Lcom/xujiaji/happybubble/a;->n:Lt9/a;

    .line 95
    .line 96
    if-eqz v2, :cond_8

    .line 97
    .line 98
    sget-object v7, Lcom/xujiaji/happybubble/a$d;->a:[I

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    aget v2, v7, v2

    .line 105
    .line 106
    if-eq v2, v5, :cond_6

    .line 107
    .line 108
    if-eq v2, v6, :cond_4

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    aget v0, v1, v3

    .line 112
    .line 113
    aget v1, v1, v5

    .line 114
    .line 115
    if-le v0, v1, :cond_5

    .line 116
    .line 117
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->a:Lcom/xujiaji/happybubble/a$e;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->c:Lcom/xujiaji/happybubble/a$e;

    .line 121
    .line 122
    :goto_1
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 123
    .line 124
    return-void

    .line 125
    :cond_6
    aget v0, v1, v4

    .line 126
    .line 127
    aget v1, v1, v6

    .line 128
    .line 129
    if-le v0, v1, :cond_7

    .line 130
    .line 131
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->b:Lcom/xujiaji/happybubble/a$e;

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_7
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->d:Lcom/xujiaji/happybubble/a$e;

    .line 135
    .line 136
    :goto_2
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 137
    .line 138
    return-void

    .line 139
    :cond_8
    :goto_3
    const/4 v2, 0x0

    .line 140
    const/4 v7, 0x0

    .line 141
    :goto_4
    if-ge v2, v0, :cond_a

    .line 142
    .line 143
    aget v8, v1, v2

    .line 144
    .line 145
    if-le v8, v7, :cond_9

    .line 146
    .line 147
    move v7, v8

    .line 148
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_a
    aget v0, v1, v3

    .line 152
    .line 153
    if-ne v7, v0, :cond_b

    .line 154
    .line 155
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->a:Lcom/xujiaji/happybubble/a$e;

    .line 156
    .line 157
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_b
    aget v0, v1, v4

    .line 161
    .line 162
    if-ne v7, v0, :cond_c

    .line 163
    .line 164
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->b:Lcom/xujiaji/happybubble/a$e;

    .line 165
    .line 166
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_c
    aget v0, v1, v5

    .line 170
    .line 171
    if-ne v7, v0, :cond_d

    .line 172
    .line 173
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->c:Lcom/xujiaji/happybubble/a$e;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_d
    aget v0, v1, v6

    .line 179
    .line 180
    if-ne v7, v0, :cond_e

    .line 181
    .line 182
    sget-object v0, Lcom/xujiaji/happybubble/a$e;->d:Lcom/xujiaji/happybubble/a$e;

    .line 183
    .line 184
    iput-object v0, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 185
    .line 186
    :cond_e
    :goto_5
    return-void
.end method

.method public m(Lcom/xujiaji/happybubble/BubbleLayout;)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(",
            "Lcom/xujiaji/happybubble/BubbleLayout;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public n(Landroid/view/View;)Lcom/xujiaji/happybubble/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(",
            "Landroid/view/View;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->f:Landroid/view/View;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->q:[I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->s:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->l()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->p()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->k()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object p0
.end method

.method public o(III)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(III)TT;"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/xujiaji/happybubble/a;->b:I

    .line 2
    .line 3
    iput p2, p0, Lcom/xujiaji/happybubble/a;->c:I

    .line 4
    .line 5
    iput p3, p0, Lcom/xujiaji/happybubble/a;->d:I

    .line 6
    .line 7
    return-object p0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lcom/xujiaji/happybubble/BubbleLayout;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p1, v0}, Lcom/xujiaji/happybubble/BubbleLayout;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->e:Landroid/view/View;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    iget-boolean v0, p0, Lcom/xujiaji/happybubble/a;->k:Z

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    const/16 v0, 0x12

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    const/4 v0, -0x2

    .line 50
    invoke-virtual {p1, v0, v0}, Landroid/view/Window;->setLayout(II)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->l()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->p()V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lcom/xujiaji/happybubble/a$b;

    .line 60
    .line 61
    invoke-direct {p1, p0}, Lcom/xujiaji/happybubble/a$b;-><init>(Lcom/xujiaji/happybubble/a;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->s:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 65
    .line 66
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->s:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 78
    .line 79
    new-instance v0, Lcom/xujiaji/happybubble/a$c;

    .line 80
    .line 81
    invoke-direct {v0, p0}, Lcom/xujiaji/happybubble/a$c;-><init>(Lcom/xujiaji/happybubble/a;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Lcom/xujiaji/happybubble/BubbleLayout;->setOnClickEdgeListener(Lcom/xujiaji/happybubble/BubbleLayout$c;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/xujiaji/happybubble/a;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/xujiaji/happybubble/a;->dismiss()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/xujiaji/happybubble/a;->r:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/app/Activity;->onBackPressed()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->r:Landroid/app/Activity;

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-boolean v2, p0, Lcom/xujiaji/happybubble/a;->p:Z

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Lcom/xujiaji/happybubble/a;->w(Landroid/view/MotionEvent;Landroid/view/View;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/app/Dialog;->cancel()V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_1
    return v1
.end method

.method public final p()V
    .locals 2

    .line 1
    sget-object v0, Lcom/xujiaji/happybubble/a$d;->b:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 25
    .line 26
    sget-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->c:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/xujiaji/happybubble/BubbleLayout;->setLook(Lcom/xujiaji/happybubble/BubbleLayout$b;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 33
    .line 34
    sget-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->b:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/xujiaji/happybubble/BubbleLayout;->setLook(Lcom/xujiaji/happybubble/BubbleLayout$b;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 41
    .line 42
    sget-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->e:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/xujiaji/happybubble/BubbleLayout;->setLook(Lcom/xujiaji/happybubble/BubbleLayout$b;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 49
    .line 50
    sget-object v1, Lcom/xujiaji/happybubble/BubbleLayout$b;->d:Lcom/xujiaji/happybubble/BubbleLayout$b;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/xujiaji/happybubble/BubbleLayout;->setLook(Lcom/xujiaji/happybubble/BubbleLayout$b;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    iget-object v0, p0, Lcom/xujiaji/happybubble/a;->a:Lcom/xujiaji/happybubble/BubbleLayout;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/xujiaji/happybubble/BubbleLayout;->c()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public q(I)Lcom/xujiaji/happybubble/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(I)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-static {v0, p1}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/xujiaji/happybubble/a;->h:I

    .line 11
    .line 12
    return-object p0
.end method

.method public r(I)Lcom/xujiaji/happybubble/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(I)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-static {v0, p1}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/xujiaji/happybubble/a;->i:I

    .line 11
    .line 12
    return-object p0
.end method

.method public s(Lcom/xujiaji/happybubble/a$e;)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(",
            "Lcom/xujiaji/happybubble/a$e;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/xujiaji/happybubble/a;->l:Lcom/xujiaji/happybubble/a$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public setCancelable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/xujiaji/happybubble/a;->p:Z

    .line 5
    .line 6
    return-void
.end method

.method public t(I)Lcom/xujiaji/happybubble/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(I)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    int-to-float p1, p1

    .line 6
    invoke-static {v0, p1}, Lt9/c;->a(Landroid/content/Context;F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/xujiaji/happybubble/a;->j:I

    .line 11
    .line 12
    return-object p0
.end method

.method public u(ZZ)Lcom/xujiaji/happybubble/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">(ZZ)TT;"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/xujiaji/happybubble/a;->o:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Lcom/xujiaji/happybubble/a;->setCancelable(Z)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p2}, Lcom/xujiaji/happybubble/a;->setCancelable(Z)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-object p0
.end method

.method public v()Lcom/xujiaji/happybubble/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/Window;->setDimAmount(F)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public w(Landroid/view/MotionEvent;Landroid/view/View;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    float-to-int p1, p1

    .line 11
    if-lez v0, :cond_1

    .line 12
    .line 13
    if-lez p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-gt v0, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-le p1, p2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    :goto_1
    return p1
.end method

.method public x()Lcom/xujiaji/happybubble/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/xujiaji/happybubble/a;",
            ">()TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/xujiaji/happybubble/a;->k:Z

    .line 3
    .line 4
    return-object p0
.end method
