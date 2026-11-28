.class public final LP0/b;
.super LP0/j;
.source "MusicApp"

# interfaces
.implements Lw1/t;
.implements LT0/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP0/b$a;
    }
.end annotation


# instance fields
.field public final a:LP0/q;

.field public final b:Lw1/B;

.field public final c:Landroidx/compose/ui/platform/a;

.field public final d:Lx1/d;

.field public final e:Ljava/lang/String;

.field public final f:Landroid/graphics/Rect;

.field public final g:Landroid/view/autofill/AutofillId;

.field public final h:LF/C;

.field public j:Z


# direct methods
.method public constructor <init>(LP0/q;Lw1/B;Landroidx/compose/ui/platform/a;Lx1/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP0/b;->a:LP0/q;

    .line 5
    .line 6
    iput-object p2, p0, LP0/b;->b:Lw1/B;

    .line 7
    .line 8
    iput-object p3, p0, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    iput-object p4, p0, LP0/b;->d:Lx1/d;

    .line 11
    .line 12
    iput-object p5, p0, LP0/b;->e:Ljava/lang/String;

    .line 13
    .line 14
    new-instance p1, Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LP0/b;->f:Landroid/graphics/Rect;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-virtual {p3, p1}, Landroid/view/View;->setImportantForAutofill(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iput-object p1, p0, LP0/b;->g:Landroid/view/autofill/AutofillId;

    .line 32
    .line 33
    new-instance p1, LF/C;

    .line 34
    .line 35
    const/4 p2, 0x0

    .line 36
    invoke-direct {p1, p2}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LP0/b;->h:LF/C;

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    const-string p0, "Required value was null."

    .line 43
    .line 44
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    throw p0
.end method


# virtual methods
.method public final a(LT0/I;LT0/J;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lo1/E;->u()Lw1/q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    sget-object v1, Lw1/p;->g:Lw1/K;

    .line 16
    .line 17
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    sget-object v1, Lw1/p;->h:Lw1/K;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    :cond_0
    iget p1, p1, Lo1/E;->b:I

    .line 34
    .line 35
    iget-object v0, p0, LP0/b;->a:LP0/q;

    .line 36
    .line 37
    iget-object v0, v0, LP0/q;->a:Landroid/view/autofill/AutofillManager;

    .line 38
    .line 39
    iget-object v1, p0, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 40
    .line 41
    invoke-virtual {v0, v1, p1}, Landroid/view/autofill/AutofillManager;->notifyViewExited(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    :cond_1
    if-eqz p2, :cond_4

    .line 45
    .line 46
    invoke-static {p2}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Lo1/E;->u()Lw1/q;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-eqz p2, :cond_4

    .line 57
    .line 58
    sget-object v0, Lw1/p;->g:Lw1/K;

    .line 59
    .line 60
    iget-object p2, p2, Lw1/q;->a:LF/K;

    .line 61
    .line 62
    invoke-virtual {p2, v0}, LF/V;->a(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    sget-object v0, Lw1/p;->h:Lw1/K;

    .line 69
    .line 70
    invoke-virtual {p2, v0}, LF/V;->a(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-eqz p2, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    return-void

    .line 78
    :cond_3
    :goto_0
    iget p1, p1, Lo1/E;->b:I

    .line 79
    .line 80
    iget-object p2, p0, LP0/b;->d:Lx1/d;

    .line 81
    .line 82
    iget-object p2, p2, Lx1/d;->a:Lx1/a;

    .line 83
    .line 84
    new-instance v0, LP0/c;

    .line 85
    .line 86
    invoke-direct {v0, p0, p1}, LP0/c;-><init>(LP0/b;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, p1, v0}, Lx1/a;->e(ILoi/r;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    return-void
.end method

.method public final b(Lo1/E;Lw1/q;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lo1/E;->u()Lw1/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget p1, p1, Lo1/E;->b:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    sget-object v2, Lw1/D;->E:Lw1/K;

    .line 11
    .line 12
    invoke-static {p2, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lz1/c;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v2, v1

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v3, Lw1/D;->E:Lw1/K;

    .line 27
    .line 28
    invoke-static {v0, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lz1/c;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object v3, v1

    .line 40
    :goto_1
    iget-object v4, p0, LP0/b;->a:LP0/q;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x1

    .line 44
    iget-object v7, p0, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 45
    .line 46
    if-eq v2, v3, :cond_4

    .line 47
    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4, v7, p1, v6}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    if-nez v3, :cond_3

    .line 55
    .line 56
    invoke-virtual {v4, v7, p1, v5}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_3
    sget-object v2, Lw1/D;->r:Lw1/K;

    .line 61
    .line 62
    invoke-static {v0, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, LP0/m;

    .line 67
    .line 68
    sget-object v8, LP0/m$a;->a:LP0/e;

    .line 69
    .line 70
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_4

    .line 75
    .line 76
    invoke-static {v3}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v4, v7, p1, v2}, LP0/q;->a(Landroidx/compose/ui/platform/a;ILandroid/view/autofill/AutofillValue;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_2
    if-eqz p2, :cond_5

    .line 84
    .line 85
    sget-object v2, Lw1/D;->J:Lw1/K;

    .line 86
    .line 87
    invoke-static {p2, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Ly1/a;

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_5
    move-object v2, v1

    .line 95
    :goto_3
    if-eqz v0, :cond_6

    .line 96
    .line 97
    sget-object v3, Lw1/D;->J:Lw1/K;

    .line 98
    .line 99
    invoke-static {v0, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Ly1/a;

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_6
    move-object v3, v1

    .line 107
    :goto_4
    if-eq v2, v3, :cond_b

    .line 108
    .line 109
    if-nez v2, :cond_7

    .line 110
    .line 111
    invoke-virtual {v4, v7, p1, v6}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_7
    if-nez v3, :cond_8

    .line 116
    .line 117
    invoke-virtual {v4, v7, p1, v5}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 118
    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_8
    sget-object v2, Lw1/D;->r:Lw1/K;

    .line 122
    .line 123
    invoke-static {v0, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, LP0/m;

    .line 128
    .line 129
    sget-object v8, LP0/m$a;->b:LP0/e;

    .line 130
    .line 131
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_b

    .line 136
    .line 137
    sget-object v2, LP0/b$a;->a:[I

    .line 138
    .line 139
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    aget v2, v2, v3

    .line 144
    .line 145
    if-eq v2, v6, :cond_a

    .line 146
    .line 147
    const/4 v3, 0x2

    .line 148
    if-eq v2, v3, :cond_9

    .line 149
    .line 150
    move-object v2, v1

    .line 151
    goto :goto_5

    .line 152
    :cond_9
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_a
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 156
    .line 157
    :goto_5
    if-eqz v2, :cond_b

    .line 158
    .line 159
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    invoke-static {v2}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v4, v7, p1, v2}, LP0/q;->a(Landroidx/compose/ui/platform/a;ILandroid/view/autofill/AutofillValue;)V

    .line 168
    .line 169
    .line 170
    :cond_b
    :goto_6
    if-eqz p2, :cond_c

    .line 171
    .line 172
    sget-object v2, Lw1/D;->s:Lw1/K;

    .line 173
    .line 174
    invoke-static {p2, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, LP0/p;

    .line 179
    .line 180
    goto :goto_7

    .line 181
    :cond_c
    move-object v2, v1

    .line 182
    :goto_7
    if-eqz v0, :cond_d

    .line 183
    .line 184
    sget-object v1, Lw1/D;->s:Lw1/K;

    .line 185
    .line 186
    invoke-static {v0, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    check-cast v1, LP0/p;

    .line 191
    .line 192
    :cond_d
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_10

    .line 197
    .line 198
    if-nez v2, :cond_e

    .line 199
    .line 200
    invoke-virtual {v4, v7, p1, v6}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 201
    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_e
    if-nez v1, :cond_f

    .line 205
    .line 206
    invoke-virtual {v4, v7, p1, v5}, LP0/q;->b(Landroid/view/View;IZ)V

    .line 207
    .line 208
    .line 209
    goto :goto_8

    .line 210
    :cond_f
    check-cast v1, LP0/g;

    .line 211
    .line 212
    iget-object v1, v1, LP0/g;->a:Landroid/view/autofill/AutofillValue;

    .line 213
    .line 214
    invoke-virtual {v4, v7, p1, v1}, LP0/q;->a(Landroidx/compose/ui/platform/a;ILandroid/view/autofill/AutofillValue;)V

    .line 215
    .line 216
    .line 217
    :cond_10
    :goto_8
    if-eqz p2, :cond_11

    .line 218
    .line 219
    sget-object v1, Lw1/D;->q:Lw1/K;

    .line 220
    .line 221
    iget-object p2, p2, Lw1/q;->a:LF/K;

    .line 222
    .line 223
    invoke-virtual {p2, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result p2

    .line 227
    if-ne p2, v6, :cond_11

    .line 228
    .line 229
    move p2, v6

    .line 230
    goto :goto_9

    .line 231
    :cond_11
    move p2, v5

    .line 232
    :goto_9
    if-eqz v0, :cond_12

    .line 233
    .line 234
    sget-object v1, Lw1/D;->q:Lw1/K;

    .line 235
    .line 236
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 237
    .line 238
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-ne v0, v6, :cond_12

    .line 243
    .line 244
    move v5, v6

    .line 245
    :cond_12
    if-eq p2, v5, :cond_14

    .line 246
    .line 247
    iget-object p0, p0, LP0/b;->h:LF/C;

    .line 248
    .line 249
    if-eqz v5, :cond_13

    .line 250
    .line 251
    invoke-virtual {p0, p1}, LF/C;->b(I)Z

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_13
    invoke-virtual {p0, p1}, LF/C;->e(I)Z

    .line 256
    .line 257
    .line 258
    :cond_14
    return-void
.end method
