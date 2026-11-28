.class public final synthetic LE1/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LE1/P;


# direct methods
.method public synthetic constructor <init>(LE1/P;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE1/O;->a:LE1/P;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget-object p0, p0, LE1/O;->a:LE1/P;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LE1/P;->n:LE1/O;

    .line 5
    .line 6
    iget-object v0, p0, LE1/P;->a:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    iget-object v3, p0, LE1/P;->m:LB0/c;

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->onCheckIsTextEditor()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ne v0, v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v3}, LB0/c;->o()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 38
    .line 39
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v4, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 48
    .line 49
    iget v5, v3, LB0/c;->c:I

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    move v7, v6

    .line 53
    :goto_0
    if-ge v7, v5, :cond_7

    .line 54
    .line 55
    aget-object v8, v4, v7

    .line 56
    .line 57
    check-cast v8, LE1/P$a;

    .line 58
    .line 59
    sget-object v9, LE1/P$b;->a:[I

    .line 60
    .line 61
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    aget v9, v9, v10

    .line 66
    .line 67
    if-eq v9, v2, :cond_5

    .line 68
    .line 69
    const/4 v10, 0x2

    .line 70
    if-eq v9, v10, :cond_4

    .line 71
    .line 72
    const/4 v10, 0x3

    .line 73
    if-eq v9, v10, :cond_2

    .line 74
    .line 75
    const/4 v10, 0x4

    .line 76
    if-ne v9, v10, :cond_1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    new-instance p0, Lai/n;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_2
    :goto_1
    iget-object v9, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 86
    .line 87
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    if-nez v9, :cond_6

    .line 94
    .line 95
    sget-object v9, LE1/P$a;->ShowKeyboard:LE1/P$a;

    .line 96
    .line 97
    if-ne v8, v9, :cond_3

    .line 98
    .line 99
    move v8, v2

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    move v8, v6

    .line 102
    :goto_2
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    iput-object v8, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_4
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 110
    .line 111
    iput-object v8, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v8, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_5
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 117
    .line 118
    iput-object v8, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v8, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 121
    .line 122
    :cond_6
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_7
    invoke-virtual {v3}, LB0/c;->o()V

    .line 126
    .line 127
    .line 128
    iget-object v2, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 129
    .line 130
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    iget-object p0, p0, LE1/P;->b:LE1/r;

    .line 137
    .line 138
    if-eqz v2, :cond_8

    .line 139
    .line 140
    iget-object v2, p0, LE1/r;->b:Ljava/lang/Object;

    .line 141
    .line 142
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    .line 147
    .line 148
    iget-object v3, p0, LE1/r;->a:Landroid/view/View;

    .line 149
    .line 150
    invoke-virtual {v2, v3}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 151
    .line 152
    .line 153
    :cond_8
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v1, Ljava/lang/Boolean;

    .line 156
    .line 157
    if-eqz v1, :cond_a

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_9

    .line 164
    .line 165
    iget-object v1, p0, LE1/r;->c:Lx2/v;

    .line 166
    .line 167
    iget-object v1, v1, Lx2/v;->a:Lx2/v$b;

    .line 168
    .line 169
    invoke-virtual {v1}, Lx2/v$b;->b()V

    .line 170
    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_9
    iget-object v1, p0, LE1/r;->c:Lx2/v;

    .line 174
    .line 175
    iget-object v1, v1, Lx2/v;->a:Lx2/v$b;

    .line 176
    .line 177
    invoke-virtual {v1}, Lx2/v$b;->a()V

    .line 178
    .line 179
    .line 180
    :cond_a
    :goto_4
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 181
    .line 182
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_b

    .line 189
    .line 190
    iget-object v0, p0, LE1/r;->b:Ljava/lang/Object;

    .line 191
    .line 192
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 197
    .line 198
    iget-object p0, p0, LE1/r;->a:Landroid/view/View;

    .line 199
    .line 200
    invoke-virtual {v0, p0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 201
    .line 202
    .line 203
    :cond_b
    return-void
.end method
