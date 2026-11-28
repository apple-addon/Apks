.class public final Lp1/u;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/W0;

.field public final synthetic b:Landroidx/compose/ui/platform/b;


# direct methods
.method public constructor <init>(Lp1/W0;Landroidx/compose/ui/platform/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/u;->a:Lp1/W0;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/u;->b:Landroidx/compose/ui/platform/b;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lp1/u;->a:Lp1/W0;

    .line 2
    .line 3
    iget-object v1, v0, Lp1/W0;->e:Lw1/n;

    .line 4
    .line 5
    iget-object v2, v0, Lp1/W0;->f:Lw1/n;

    .line 6
    .line 7
    iget-object v3, v0, Lp1/W0;->c:Ljava/lang/Float;

    .line 8
    .line 9
    iget-object v4, v0, Lp1/W0;->d:Ljava/lang/Float;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v6, v1, Lw1/n;->a:Loi/a;

    .line 17
    .line 18
    invoke-interface {v6}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    check-cast v6, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    sub-float/2addr v6, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v6, v5

    .line 35
    :goto_0
    if-eqz v2, :cond_1

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    iget-object v3, v2, Lw1/n;->a:Loi/a;

    .line 40
    .line 41
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Number;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    sub-float/2addr v3, v4

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move v3, v5

    .line 58
    :goto_1
    cmpg-float v4, v6, v5

    .line 59
    .line 60
    if-nez v4, :cond_2

    .line 61
    .line 62
    cmpg-float v3, v3, v5

    .line 63
    .line 64
    if-nez v3, :cond_2

    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_2
    iget v3, v0, Lp1/W0;->a:I

    .line 69
    .line 70
    iget-object p0, p0, Lp1/u;->b:Landroidx/compose/ui/platform/b;

    .line 71
    .line 72
    invoke-virtual {p0, v3}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget v5, p0, Landroidx/compose/ui/platform/b;->x:I

    .line 81
    .line 82
    invoke-virtual {v4, v5}, LF/k;->b(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    check-cast v4, Lw1/A;

    .line 87
    .line 88
    if-eqz v4, :cond_3

    .line 89
    .line 90
    :try_start_0
    iget-object v5, p0, Landroidx/compose/ui/platform/b;->H:Ly2/j;

    .line 91
    .line 92
    if-eqz v5, :cond_3

    .line 93
    .line 94
    invoke-virtual {p0, v4}, Landroidx/compose/ui/platform/b;->k(Lw1/A;)Landroid/graphics/Rect;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget-object v5, v5, Ly2/j;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 99
    .line 100
    invoke-virtual {v5, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 101
    .line 102
    .line 103
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catch_0
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    :cond_3
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    iget v5, p0, Landroidx/compose/ui/platform/b;->y:I

    .line 113
    .line 114
    invoke-virtual {v4, v5}, LF/k;->b(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    check-cast v4, Lw1/A;

    .line 119
    .line 120
    if-eqz v4, :cond_4

    .line 121
    .line 122
    :try_start_1
    iget-object v5, p0, Landroidx/compose/ui/platform/b;->L:Ly2/j;

    .line 123
    .line 124
    if-eqz v5, :cond_4

    .line 125
    .line 126
    invoke-virtual {p0, v4}, Landroidx/compose/ui/platform/b;->k(Lw1/A;)Landroid/graphics/Rect;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    iget-object v5, v5, Ly2/j;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 131
    .line 132
    invoke-virtual {v5, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 133
    .line 134
    .line 135
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :catch_1
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    :cond_4
    :goto_3
    iget-object v4, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 141
    .line 142
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v4, v3}, LF/k;->b(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    check-cast v4, Lw1/A;

    .line 154
    .line 155
    if-eqz v4, :cond_7

    .line 156
    .line 157
    iget-object v4, v4, Lw1/A;->a:Lw1/y;

    .line 158
    .line 159
    if-eqz v4, :cond_7

    .line 160
    .line 161
    iget-object v4, v4, Lw1/y;->c:Lo1/E;

    .line 162
    .line 163
    if-eqz v4, :cond_7

    .line 164
    .line 165
    if-eqz v1, :cond_5

    .line 166
    .line 167
    iget-object v5, p0, Landroidx/compose/ui/platform/b;->Q:LF/B;

    .line 168
    .line 169
    invoke-virtual {v5, v3, v1}, LF/B;->i(ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    :cond_5
    if-eqz v2, :cond_6

    .line 173
    .line 174
    iget-object v5, p0, Landroidx/compose/ui/platform/b;->T:LF/B;

    .line 175
    .line 176
    invoke-virtual {v5, v3, v2}, LF/B;->i(ILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_6
    invoke-virtual {p0, v4}, Landroidx/compose/ui/platform/b;->w(Lo1/E;)V

    .line 180
    .line 181
    .line 182
    :cond_7
    :goto_4
    if-eqz v1, :cond_8

    .line 183
    .line 184
    iget-object p0, v1, Lw1/n;->a:Loi/a;

    .line 185
    .line 186
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    check-cast p0, Ljava/lang/Float;

    .line 191
    .line 192
    iput-object p0, v0, Lp1/W0;->c:Ljava/lang/Float;

    .line 193
    .line 194
    :cond_8
    if-eqz v2, :cond_9

    .line 195
    .line 196
    iget-object p0, v2, Lw1/n;->a:Loi/a;

    .line 197
    .line 198
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    check-cast p0, Ljava/lang/Float;

    .line 203
    .line 204
    iput-object p0, v0, Lp1/W0;->d:Ljava/lang/Float;

    .line 205
    .line 206
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    .line 208
    return-object p0
.end method
